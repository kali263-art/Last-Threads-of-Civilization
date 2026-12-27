package entities;


import static Utils.Constants.Directions.DOWN;
import static Utils.Constants.Directions.LEFT;
import static Utils.Constants.Directions.RIGHT;
import static Utils.Constants.Directions.UP;
import static Utils.Constants.PlayerConstants.IDLE;
import static Utils.Constants.PlayerConstants.RUNNING;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;

import Utils.Constants;
import Utils.HelpMethods;
import Utils.HelpMethods.*;
import Utils.LoadSave;
import main.Game;
import entities.Entity;
import gameStates.GameState;
import levels.Level;
import static Utils.HelpMethods.*;

import java.awt.image.RescaleOp;


/**
 * Player
 * Controls anything pertaining to the Player entity
 * Creates animations using the Player Sprite atlas
 * Implements gravity and airSpeed
 * Sets and updates health
 * Creates an attack box
 */




public class Player extends Entity
{
	

	private BufferedImage[][] animations;
	private int animationTick,animationIndex, aniSpeed = 12;
	private int playerAction = IDLE;
	private boolean moving = false, attacking = false;
	private boolean left, up, right, down,jump;
	private float playerSpeed = 1.2f;
	private int[][] levelData;
	private float xDrawOffset = 22*Game.SCALE;    
	private float yDrawOffset = 15*Game.SCALE;
	
	
	private float airSpeed = 0f;
	private float gravity = 0.04f*Game.SCALE;
	private float jumpSpeed = -2.25f*Game.SCALE;
	private float fallSpeedAfterCollision = 0.5f*Game.SCALE;
	private boolean inAir = false;
	
	
	private float health = 20;
	private float maxHealth = 20;
	private int regenCooldown = 140; 
	private int regenTick = 0;
	private float regenRate = 0.1f;    
	
	private Game game;
	private int attackCooldown = 20; 
	private Rectangle2D.Float attackBox;
	
	private int flipX = 0;
	private int flipW = 1;
	
	private boolean attackChecked = false;
	private boolean attackLocked = false; 
	
	private boolean knockback;
	private float knockbackSpeed;
	private int knockbackDir;
	private int knockbackDuration = 20;
	private int knockbackTick;
	private RescaleOp redTint;
	private boolean damageFlash;
	
	
	/**
	 * Constructor
	 * Instantiates the game object
	 * loads the Player animations
	 * Instantiates a red tint for when the player is damaged
	 * Initializes the hit box
	 * Initializes the attack box
	 */
	public Player(float x, float y,int width, int height,Game game) 
	{
		
		super(x, y, width, height);
		this.game = game;
		loadAnimations();
		redTint = new RescaleOp(new float[]{1f, 0.4f, 0.4f, 1f},  new float[]{0f, 0f, 0f, 0f},  null);
		initHitBox(x + (width - 20 * Game.SCALE) / 2,y + (height - 34 * Game.SCALE) / 2,20*Game.SCALE,34*Game.SCALE); //Check width and height!! might be offset
		initAttackBox();
	}
	
	
	//Initializes the attackBox
	private void initAttackBox() 
	{
		attackBox = new Rectangle2D.Float(x,y,(int)(30*Game.SCALE),(int)(30*Game.SCALE) );
		
	}

	/**
	 * Updates the gameState based on the player's location on the level
	 * If the player is at or passed 6740, they have reached the Victory point
	 * Updates player knock back
	 * Decrements regenTick
	 * Updates health only if player is moving and regenTick is over
	 * Updates attack box, position, animationTick, and sets Animation
	 */
	public void update(int[][] lvlData)
	{
		
		if(this.getHitbox().x >= 6740) 
		{ 
            game.gameState = GameState.VICTORY;
            game.victory();
        }
		
		
		if(knockback)
		{
		    updateKnockback();
		    return;
		}
		
		
		
	    if(regenTick > 0) 
	    {
	        regenTick--;
	    }
		

	    
	    if (moving && regenTick == 0 && health < maxHealth) 
	    {
	        health += regenRate;
	        if (health > maxHealth) 
	        {
	        	health = maxHealth;
	        }
	    }
		
	    updateAttackBox();
		updatePos();
		if(attacking)
		{
			checkAttack();
		}
		updateAnimationTick();
		setAnimation();
		
		
		
	}

	//Updates the player's hitbox location based on whether or not they have been knocked back by an enemy
	
	private void updateKnockback() 
	{
		float xSpeed = knockbackSpeed * knockbackDir;

	    if(HelpMethods.CanMoveHere(hitbox.x + xSpeed, hitbox.y, hitbox.width, hitbox.height, levelData))
	    {
	        hitbox.x += xSpeed;
	    }

	    knockbackTick++;

	    if(knockbackTick >= knockbackDuration)
	    {
	        knockback = false;
	        damageFlash = false;
	       
	    }
		
	}

	//Checks to see if the player has attacked an enemy, if so, the animation index is changed accordingly 
	 
	 
	private void checkAttack() 
	{
		if(attackChecked || animationIndex !=6)
		{
			return;
		}
		
		attackChecked = true;
		game.checkEnemyHit(attackBox);
	}

	//Updates the attack box depending on which direction the player is facing
	private void updateAttackBox() 
	{
		 float offsetX = Game.SCALE * 2;
		   float offsetY = Game.SCALE * 2;

		   if(flipW == 1) 
		    {
		        attackBox.x = hitbox.x + hitbox.width + offsetX;
		    }
		    else 
		    {
		        attackBox.x = hitbox.x - attackBox.width - offsetX;
		    }

		    attackBox.y = hitbox.y + offsetY;
	}

	/**
	 * Renders the player according to the animations 2D array
	 * If the player is experiencing damage, a red cast is flashed over them
	 * Renders the health bar and game controls
	 */
	public void render(Graphics g, int lvlOffset)
	{
		Graphics2D g2 = (Graphics2D) g;
	    int drawX = (int)(hitbox.x - xDrawOffset) - lvlOffset + flipX;
	    int drawY = (int)(hitbox.y - yDrawOffset);
	    g2.drawImage(animations[playerAction][animationIndex],drawX, drawY, width * flipW, height, null);
	    
	    if(damageFlash && knockbackTick % 6 < 3)
	    {
	        Composite oldComposite = g2.getComposite();

	        g2.setComposite(AlphaComposite.SrcAtop);
	        g2.setColor(new Color(255,0,0,120));

	      
	       

	        g2.fillRect((int)(hitbox.x - lvlOffset),(int)hitbox.y,(int)hitbox.width,(int)hitbox.height);

	        g2.setComposite(oldComposite);
	    }

	    drawHealthBar(g,10,10,80,20);
	    drawControls(g);
		
		
		
	}
	
	/*Updates the player's position
	 * Implements gravity and tile collision depending on whether the Player is on the floor and can move
	 * If the player's airspeed is greater than 0, they will respawn in the air
	 * Sets moving equal to true
	 */
	private void updatePos() 
	{
		
		moving = false;
			
		
		if(jump)
		{
			jump();
		}
		
		
		if(!inAir)
		{
			if((!left && !right)||(right&&left))
			{
				return;
			}
		}
		
		float xSpeed=0;
		
		if(left)
		{
			xSpeed -= playerSpeed;
			flipX = width;
			flipW = -1;
			
		}
		
		if(right)
		{
			xSpeed += playerSpeed;
			flipX = 0;
			flipW = 1;
			
		}
		
		if(!inAir)
		{
			if(!HelpMethods.isEntityOnFloor(hitbox,levelData))
			{
				inAir = true;
			}
		}
		
		if(inAir)
		{
			if(HelpMethods.CanMoveHere(hitbox.x, hitbox.y+airSpeed, hitbox.width, hitbox.height, levelData))
			{
				hitbox.y += airSpeed;
				airSpeed+=gravity;
				updateXPos(xSpeed);
			}
			else
			{
				hitbox.y = HelpMethods.GetEntityYPosUnderRoofOrAboveFloor(hitbox, airSpeed);
				if (airSpeed > 0)
				{
					resetInAir();
				}
				else
				{
					airSpeed = fallSpeedAfterCollision;
					updateXPos(xSpeed);
				}
			}
		}
		else
		{
			updateXPos(xSpeed);
		}
		
		moving = true;
			
		
		
		
		
	}
	

	
	
	
	
	//Sets inAir to true and sets the airSpeed equal to the player's jump speed (if the player ISN'T in air)
	private void jump() 
	{  
		if(inAir)
		{
			return;
		}
		
		inAir = true;
		airSpeed = jumpSpeed;
		
	}


	private void resetInAir() 
	{
		inAir = false;
		airSpeed = 0;
		
	}


	/*Updates the X position of the player depending on whether or not the player can move 
	 * If they cannot move, the player is next to the wall
	*/
	private void updateXPos(float xSpeed) 
	{
		if(HelpMethods.CanMoveHere(hitbox.x+xSpeed, hitbox.y, hitbox.width, hitbox.height, levelData))
		{
			hitbox.x += xSpeed;
			
			
		}
		
		else
		{
			hitbox.x = HelpMethods.GetEntityXPosNextToWall(hitbox, xSpeed);
		}
		
	}


	//Sets the animation of the player depending on their action
	private void setAnimation() 
	{
		
		int startAni = playerAction;

	    if (attacking) 
	    {
	        playerAction = Constants.PlayerConstants.ATTACK;
	    } 
	    else if (moving) 
	    {
	        playerAction = RUNNING;
	    } 
	    else 
	    {
	        playerAction = IDLE;
	    }

	    if (!attacking && startAni != playerAction) 
	    {
	        resetAniTick();
	    }
	}

	//resets the animation tick
	private void resetAniTick() 
	{
		animationTick =0;
		animationIndex = 0;
		
		
	}

	//Updates the animationTick depending on the magnitude of the playerAction value
	private void updateAnimationTick() 
	{
		
		animationTick++;
	    if (animationTick >= aniSpeed) 
	    {
	        animationTick = 0;
	        animationIndex++;

	        if (animationIndex >= animations[playerAction].length) 
	        {
	            animationIndex = 0;

	            if (attacking) 
	            {
	                attacking = false;
	                attackChecked = false;
	            }
	        }
	    }
		
		
	}
	

	
	//Loads the player's animations into the animations 2D array
	private void loadAnimations() 
	{
      
        BufferedImage image = LoadSave.GetSpriteAtlas(LoadSave.PLAYER_ATLAS);
		int frameWidth =  image.getWidth() / 8; 
		int frameHeight = image.getHeight() / 9;
		animations = new BufferedImage[9][8];
			
		for(int j = 0; j<animations.length; j++)
		{
			for(int i =0 ; i<animations[j].length; i++)
			{
				animations[j][i]=image.getSubimage(i*frameWidth, j*frameHeight, frameWidth, frameHeight);
			}
		}
			
			
	}
	
	//Loads the levelData and checks to make sure that the player is NOT on the floor, setting inAir to true
	public void loadLevelData(int[][] lvlData)
	{
		levelData = lvlData;
		if(!HelpMethods.isEntityOnFloor(hitbox, levelData))
		{
			inAir = true;
		}
	}
		

	//Resets the direction booleans 
	public void resetDirBooleans()
	{
		left = false;
		right = false;
		down = false;
		up = false;
	}
	//Sets the player to attacking and resets the animation tick
	public void setAttacking(boolean attacking)
	{
		
	    if (attacking && !this.attacking) 
	    {
	        this.attacking = true;
	        resetAniTick(); 
	    }
	}
	
	
	//Returns boolean left
	public boolean isLeft() 
	{
		return left;
	}

	//Sets the boolean left to true or false
	public void setLeft(boolean left) 
	{
		this.left = left;
	}

	//Returns boolean up
	public boolean isUp() 
	{
		return up;
	}

	//Sets the boolean up to true or false
	public void setUp(boolean up) 
	{
		this.up = up;
	}

	//Returns boolean right
	public boolean isRight() 
	{
		return right;
	}

	//Sets the boolean right to true or false
	public void setRight(boolean right) 
	{
		this.right = right;
	}

	//returns boolean down
	public boolean isDown() 
	{
		return down;
	}

	//Sets the boolean down to true or false
	public void setDown(boolean down) 
	{
		this.down = down;
	}
	
	//Sets the boolean jump to true or false
	public void setJump(boolean jump)
	{
		this.jump = jump;
	}

	/*
	 * Changes the health value of the player depending on the attacking enemy
	 * If the player's health reaches 0, the game is set to Game Over
	 */
	public void changeHealth(int value, float attackerX) 
	{
	   health += value;
	   
	   
	   if(value < 0) 
	    {
	        startKnockback(attackerX);
	    }

	    if(health <= 0)
	    {
	        health = 0;
	        game.gameOver();
	    }

	    regenTick = regenCooldown;

	   if(health > maxHealth)
	   {
		   health = maxHealth;
	   }
	   	       
	 
	}
	
	//Starts the knock back if the player's hit box's x value is less than the attacker's
	private void startKnockback(float attackerX) 
	{
		
		knockback = true;
		damageFlash = true;
	    knockbackTick = 0;
	    knockbackSpeed = 2f;

	    if(hitbox.x < attackerX)
	    {
	    	knockbackDir = -1;
	    }
	        
	    else
	       {
	    	 knockbackDir = 1;  
	       }
		
	}

	//Draws the player's health bar depending on the player's health
	
	public void drawHealthBar(Graphics g, int x, int y, int width, int height) 
	{
		
	    
	    g.setColor(Color.GRAY);
	    g.fillRect(x, y, width, height);

	    
	    
	    int healthWidth = (int)(((float)health / (float)maxHealth) * width);
	    g.setColor(Color.green);
	    g.fillRect(x, y, healthWidth, height);

	    
	    g.setColor(Color.BLACK);
	    g.drawRect(x, y, width, height);
	    
	    g.setColor(Color.WHITE);
	    g.setFont(new Font("Arial", Font.BOLD, 16));
	    g.drawString("Health", x+14, y + height + 15);
	    
	    
	}
	
	
	//Draws the controls of the game
	public void drawControls(Graphics g)
	{
		int startX = 1080; 
	    int startY = 25; 
	    int lineHeight = 30; 

	    g.setColor(Color.WHITE); 
	    g.setFont(new Font("Arial", Font.BOLD, 16));

	    g.drawString("Controls:", startX, startY);
	    g.drawString("D → Move Right", startX, startY + lineHeight);
	    g.drawString("A → Move Left", startX, startY + 2 * lineHeight);
	    g.drawString("SPACE → Jump", startX, startY + 3 * lineHeight);
	    g.drawString("CLICK → Attack", startX, startY + 4 * lineHeight);
	    g.drawString("P → Pause", startX, startY + 5 * lineHeight);
	}
	
	
	
}
