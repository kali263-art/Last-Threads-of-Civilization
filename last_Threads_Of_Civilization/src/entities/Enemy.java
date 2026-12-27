package entities;

import Utils.Constants;
import main.Game;
import Utils.Constants.Directions;
import Utils.Constants.EnemyConstants;
import Utils.HelpMethods;
import Utils.Constants.Directions.*;

import static Utils.HelpMethods.*;

import java.awt.geom.Rectangle2D;

/**
 * Enemy
 * Contains all actions,methods, and updates pertaining to the Enemy Entity
 */



public abstract class Enemy extends Entity

{
	protected int aniIndex, enemyState, enemyType;
	protected int aniTick, aniSpeed = 25;
	protected boolean firstUpdate = true;
	protected boolean inAir;
	protected float fallSpeed;
	protected float gravity = .04f*Game.SCALE;
	protected float walkSpeed = .5f * Game.SCALE;
	protected int walkDir = Directions.LEFT;
	private float chaseRange = 200 * Game.SCALE;
	private float attackRange = 40 * Game.SCALE;
	public int damageTick = 0;
	public int damageCooldown = 60;
	protected int maxHealth;
	protected int currentHealth;
	protected boolean active = true;
	protected boolean canBeAttacked = true;
	protected boolean attackChecked = false; 
	
	private boolean knockback = false;
	private int knockbackDir = 0; // -1 = left, 1 = right
	private float knockbackSpeed = 0;
	private int knockbackDuration = 15; // frames
	private int knockbackTick = 0;
	
	private boolean facingRight = true; 
	
	
	/**
	 * Constructor 
	 * Establishes the type of enemy based on the given enemyType parameter
	 * Initializes a hit box with the parameter values width, height, X, and Y position
	 * Sets the enemy's current state to walking, and sets their health equal to max
	 */
	public Enemy(float x, float y, int width, int height, int enemyType)
    {
        super(x, y, width, height);
        this.enemyType=enemyType;
        float hbWidth = width * 1.7f;
        float hbHeight = height * 1.7f;
        float hbX = x + (width - hbWidth)/2;
        float hbY = y + (height - hbHeight)/2;
        
        initHitBox(hbX,hbY,hbWidth,hbHeight);
        enemyState = EnemyConstants.WALKING;
        maxHealth = Constants.EnemyConstants.GetMaxHealth(enemyType);
        currentHealth = maxHealth;
      
    }
	
	
	
	
	//Sets the enemy to a new state
	
	protected void newState(int enemyState)
	{
		this.enemyState = enemyState;
		aniTick = 0;
		aniIndex = 0;
	}
	
	//allows the enemy to be knocked back shortly when hit by the player
	public void takeKnockback(int attackerX, float speed, int duration)
	{
	    knockbackDir = hitbox.x < attackerX ? -1 : 1; 
	    knockbackSpeed = speed;
	    knockbackDuration = duration;
	    knockbackTick = duration;
	    knockback = true;
	}
	
	
	/*
	 * Updates the enemy's animation tick 
	 * Updates stop if the enemy dies
	 * If the enemy is hit, it returns to walking after being knocked back
	 */
	public void updateAnimationTick()
	{
		aniTick++;
	    if(aniTick >= aniSpeed)
	    {
	        aniTick = 0;
	        aniIndex++;
	        int maxFrames = 8; 
	        if(aniIndex >= maxFrames)
	        {
	            if(enemyState == Constants.EnemyConstants.DEAD)
	            {
	            	active = false;
	            }
	                 
	            else
	            {
	            	aniIndex = 0;
	            }
	                
	        }
	    }

	    switch(enemyState)
	    {
	        case Constants.EnemyConstants.HIT:
	        	enemyState = Constants.EnemyConstants.WALKING;
	        	break;
	    }
	}
	
	
	/*
	 * updates the enemy behavior, enemy movement, and animation tick
	 * If enemy is knocked back into a wall, they will not move
	 * If the player intersects with the enemy hit box, the player will receive damage
	 */
	public void update(int[][] lvlData, Player player)
	{
		if (knockback)
		{
		    if (knockbackTick > 0) 
		    {
		        
		        float xSpeed = knockbackDir * knockbackSpeed;

		        
		        if (HelpMethods.CanMoveHere(hitbox.x + xSpeed, hitbox.y, hitbox.width, hitbox.height, lvlData)) 
		        {
		        	if (xSpeed > 0) 
		        	{
		        	    facingRight = true;
		        	} 
		        	else if (xSpeed < 0) 
		        	{
		        	    facingRight = false;
		        	}

		            
		        	hitbox.x += xSpeed;
		        } 
		        else 
		        {
		           
		            knockbackTick = 0;
		        }

		        knockbackTick--;
		    } 
		    else 
		    {
		        knockback = false;
		    }
		}
		
		
		
		
		
		
		if(damageTick > 0)
	    {
	        damageTick--;
	    }

	    if(hitbox.intersects(player.getHitbox()) && damageTick == 0)
	    {
	        player.changeHealth(-1, hitbox.x);
	        damageTick = damageCooldown;
	    }
		
		
		
		updateBehavior(player);
		updateMove(lvlData);
		updateAnimationTick();
		
		
	}
	
	
	
	
	/*Updates the behavior of the enemy depending on how close the player is. 
	 * Enemy will walk towards the player, and otherwise pace
	 */
	private void updateBehavior(Player player) 
	{
		 float distance = Math.abs(player.getHitbox().x - hitbox.x);

		    if(distance < 200 * Game.SCALE)
		    {
		        // Player detected → face player
		    	if(player.getHitbox().x > hitbox.x)
		    	{
		    		walkDir = Directions.RIGHT;
		    	}
		            
		    	else
		    	{
		    		walkDir = Directions.LEFT;
		    	}
		           
		    }
		
	}

   /*Updates the movement of the enemy on the level atlas
    * Creates gravity for the enemy
    * Changes the direction of the enemy depending if the enemy can walk in a certain location
    */
	protected void updateMove(int[][] lvlData)
	{
		if(firstUpdate)
		{
			if(!isEntityOnFloor(hitbox,lvlData))
			{
				inAir = true;
			}
			
			firstUpdate=false;
		}
		
		if(inAir)
		{
			if(CanMoveHere(hitbox.x, hitbox.y+fallSpeed, hitbox.width, hitbox.height, lvlData))
			{
				
				hitbox.y+=fallSpeed;
				fallSpeed+=gravity;
			}
			else
			{
				inAir = false;
				hitbox.y = GetEntityYPosUnderRoofOrAboveFloor(hitbox, fallSpeed);
			}
		}
		
		else
		{
			switch (enemyState)
			{
			    case EnemyConstants.WALKING:
			    	float xSpeed = 0;
			    	if (walkDir==Directions.LEFT)
			    	{
			    		facingRight = false;
			    		xSpeed -=walkSpeed;
			    		

			    	}
			    	else
			    	{
			    		facingRight = true;
			    		xSpeed += walkSpeed;
			    	}
			    	
			    	if(CanMoveHere(hitbox.x+xSpeed,hitbox.y,hitbox.width,hitbox.height,lvlData))
			    	{
			    		if(isFloor(hitbox,xSpeed,lvlData))
			    		{
			    			if (xSpeed > 0) {
			    				
			    			    facingRight = true;
			    			} 
			    			else if (xSpeed < 0) 
			    			{
			    			    facingRight = false;
			    			}

			    			
			    			hitbox.x+=xSpeed;
			    			return;
			    		}
			    	}
			    	changeWalkDir();
			    	break;
			    	
			    	
			    
			}
		}
	}
	
	
	// Allows the enemy to chase the player for as long as they can move on the level atlas
	 
	private void chasePlayer(Player player, int[][] lvlData)
	{
	    float xSpeed = 0;

	    if(player.getHitbox().x > hitbox.x)
	    {
	    	 xSpeed = walkSpeed;
	    }
	       
	    else
	       
	    {
	    	xSpeed = -walkSpeed;
	    }

	    if(CanMoveHere(hitbox.x + xSpeed, hitbox.y, hitbox.width, hitbox.height, lvlData))
	    {
	    	hitbox.x += xSpeed;
	    }
	}
	
	
	//returns whether or not the enemy and player hit boxes are intersecting
	private boolean isTouchingPlayer(Player player)
	{
	    return hitbox.intersects(player.getHitbox());
	}
	
	
	
	// returns the enemy hitbox's distance from the player's hit box
	private float getDistanceToPlayer(Player player)
	{
	    return Math.abs(player.getHitbox().x - hitbox.x);
	}
	
	
	//Changes the walk direction of the enemy
	private void changeWalkDir() 
	{
		if(walkDir==Directions.LEFT)
		{
			walkDir = Directions.RIGHT;
		}
		
		else
		{
			walkDir = Directions.LEFT;
		}
		
	}

/*Hurts the enemy by deducing a parameter amount from their health
 * Checks to see if the enemy hits the player, which reduces the player's health
 */
	public void hurt(int amount)
	{
		if (!canBeAttacked || enemyState == Constants.EnemyConstants.DEAD) 
		{
			return;
		}

	    currentHealth -= amount;

	    if (currentHealth <= 0) 
	    {
	        newState(Constants.EnemyConstants.DEAD);
	    } 
	    else 
	    {
	        newState(Constants.EnemyConstants.HIT);
	        canBeAttacked = false;  
	    }
	}
	
	public void checkEnemyHit(Rectangle2D.Float attackBox, Player player) 
	{
	   if(attackBox.intersects(player.hitbox))
	   {
		   player.changeHealth(-8, player.getHitbox().x);
	   }
	   
	   attackChecked = true;
	}
	
	
	//returns if the enemy is active
	public boolean isActive()
	{
		return active;
	}
	
	
    //returns the animation index
	public int getAniIndex()
	{
		return aniIndex;
	}
	
	//returns the state of the enemy
	public int getEnemyState()
	{
		return enemyState;
	}

	//returns if the enemy is attackable
	public boolean canBeAttacked() 
	{
	    return canBeAttacked;
	}
	
}
