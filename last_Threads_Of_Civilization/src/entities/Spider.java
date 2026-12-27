package entities;

import Utils.Constants.EnemyConstants;
import Utils.HelpMethods;
import main.Game;

/**
 * Spider
 * Contains all actions pertaining to the Spider Enemy
 * updates the Spider Enemy
 * damages the player
 */


public class Spider extends Enemy
{
    
    private boolean chaseActive = false;
    private float multiplier = 1f;
    private float chaseSpeed = 0.40f * Game.SCALE * multiplier; 
    private boolean onGround = false;
    boolean climbing = false;   
    private float victoryX;
    private boolean reachedGoal = false;
    private Game game;
    
    
    /**
     * Constructor
     * Sets the Spider's ability to be attacked by the Player to false
     * creates a hitbox for the Spider to use to navigate the level
     */
    public Spider(float x, float y, int width, int height, int enemyType, Game game)
    {
        super(x, y, width, height, enemyType);
        this.game = game;
        this.canBeAttacked = false;
        enemyState = EnemyConstants.WALKING; 
        hitbox.width = width;   
        hitbox.height = height;
        hitbox.x = x + (width*3 - hitbox.width)/2;
        hitbox.y = y + (height*3 - hitbox.height)/2;
        
        this.victoryX = 6742;
    }

    
    //Updates the movement of the spider, increases multiplicatively
    @Override
    protected void updateMove(int[][] lvlData)
    {
    	if (!reachedGoal)
        {
            hitbox.x += chaseSpeed;
            multiplier *= 1.2f;

            if (hitbox.x >= victoryX)
            {
                hitbox.x = victoryX; 
                reachedGoal = true;
                game.gameOver();
                
            }
        }
    }
    
    
    /*updates the spider's movement and animation tick
     * If the Spider is on the floor, it deals with some gravity (despite being immune to tiles)
     * If the spider's hit box intersects the player, the player loses 5 health points
     */
    public void update(int[][] lvlData, Player player) 
    {
        updateMove(lvlData);
        updateAnimationTick();

        if(!HelpMethods.isFloor(hitbox, chaseSpeed, lvlData)) 
        {
            hitbox.y += fallSpeed;        
            fallSpeed += gravity;         
        }
        
        
        else 
        {
            fallSpeed = 0;
        }
         
        
        
        
        
        
        if(damageTick > 0) 
        {
        	damageTick--;
        }

        if(hitbox.intersects(player.getHitbox()) && damageTick == 0) 
        {
            player.changeHealth(-5, hitbox.x);
            damageTick = damageCooldown;
        }
    }
    
 
}