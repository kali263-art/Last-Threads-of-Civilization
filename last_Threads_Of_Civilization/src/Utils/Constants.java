package Utils;

import main.Game;

/**
 * Constants
 * Contains all the constants (final) used by the Enemies, Player, and Environment
 * Holds directional values
 */




public class Constants 
{

	/**
	 * EnemyConstants
	 * Holds all of the final constant values relating to the Enemy
	 * Controls where enemies are allowed to spawn according to RGB of level
	 * Sets the width and height of each enemy
	 * Sets the Speed of the Spider enemy
	 * Sets the animation indexes for WALKING, HIT, and DEAD
	 */
	public static class EnemyConstants
	{
		public static final int PHONEY = 1;
		public static final int DSY = 2;
		public static final int CONTROLLERY = 3;
		public static final int SPIDEY = 0;
		public static final int WALKING = 0;
		public static final int HIT = 1;
		public static final int DEAD = 2;
		
		public static final int PHONEY_WIDTH_DEFAULT = 32;
		public static final int PHONEY_HEIGHT_DEFAULT = 32;
		public static final int PHONEY_WIDTH =(int)( PHONEY_WIDTH_DEFAULT * Game.SCALE*1.2);
		public static final int PHONEY_HEIGHT =(int)( PHONEY_HEIGHT_DEFAULT * Game.SCALE*1.2);
		
		public static final int DSY_WIDTH_DEFAULT = 32;
		public static final int DSY_HEIGHT_DEFAULT = 32;
		public static final int DSY_WIDTH =(int)( DSY_WIDTH_DEFAULT * Game.SCALE*1.2);
		public static final int DSY_HEIGHT =(int)( DSY_HEIGHT_DEFAULT * Game.SCALE*1.2);
		
		public static final int CONTROLLERY_WIDTH_DEFAULT = 32;
		public static final int CONTROLLERY_HEIGHT_DEFAULT = 32;
		public static final int CONTROLLERY_WIDTH =(int)( CONTROLLERY_WIDTH_DEFAULT * Game.SCALE*1.2);
		public static final int CONTROLLERY_HEIGHT =(int)( CONTROLLERY_HEIGHT_DEFAULT * Game.SCALE*1.2);
		
		public static final int SPIDEY_WIDTH_DEFAULT = 120;
		public static final int SPIDEY_HEIGHT_DEFAULT = 120;
		public static final int SPIDEY_WIDTH =(int)( SPIDEY_WIDTH_DEFAULT * Game.SCALE);
		public static final int SPIDEY_HEIGHT =(int)( SPIDEY_HEIGHT_DEFAULT * Game.SCALE);
		
		
		public static final int CHASING_SPIDER = 0;
		float spawnX = -100 * Game.SCALE; 
		float spawnY = Game.groundY;           
		
		public static final int PHONE_DRAWOFFSET_X = (int)(26*Game.SCALE);
		public static final int PHONE_DRAWOFFSET_Y = (int)(9*Game.SCALE);
		
		public static final int CONTROLLER_DRAWOFFSET_X = (int)(26*Game.SCALE);
		public static final int CONTROLLER_DRAWOFFSET_Y = (int)(9*Game.SCALE);
		
		public static final int DS_DRAWOFFSET_X = (int)(26*Game.SCALE);
		public static final int DS_DRAWOFFSET_Y = (int)(9*Game.SCALE);
		
		
		
		//Returns the max health of the parameter enemy
		
		public static int GetMaxHealth(int enemy_type)
		{
			switch(enemy_type)
			{
				case PHONEY:
				case DSY:
				case CONTROLLERY:
					return 20;
				default:
					return 1;
			}
			
		}
		
		//Returns the amount of damage an enemy can deliver on the Player
		
		public static int GetEnemyDmg(int enemy_type)
		{
			switch(enemy_type)
			{
				case PHONEY:
				case DSY:
				case CONTROLLERY:
					return 15;
					
				case SPIDEY:
					return 30;
				default:
					return 0;
			}
		}
		
		
	
	}
	
	
	
	/**
	 * Environment
	 * Constants for anything pertaining to the Environment of the Player (buildings,clouds)
	 * Sets the width and height of the buildings and clouds
	 */
	
	
	public static class Environment
	{
		
		
		
		
		
		public static final int BIG_CLOUD_WIDTH_DEFAULT = 300;
		public static final int BIG_CLOUD_HEIGHT_DEFAULT = 101;
		
		public static final int BIG_CLOUD_WIDTH = (int)(BIG_CLOUD_WIDTH_DEFAULT*Game.SCALE);
		public static final int BIG_CLOUD_HEIGHT = (int)(BIG_CLOUD_HEIGHT_DEFAULT*Game.SCALE);
		
		public static final int BUILDING_WIDTH_DEFAULT = 60;
		public static final int BUILDING_HEIGHT_DEFAULT = 24;
		
		public static final int BUILDING_WIDTH = (int)(BUILDING_WIDTH_DEFAULT*Game.SCALE);
		public static final int BUILDING_HEIGHT = (int)(BUILDING_HEIGHT_DEFAULT*Game.SCALE);
	}
	
	
	/**
	 * Directions
	 * Sets the values for different directions
	 */
	public static class Directions
	{
		public static final int LEFT = 0;
		public static final int UP = 1;
		public static final int RIGHT = 2;
		public static final int DOWN = 3;
		
	}
	
	
	/**
	 * PlayerConstants
	 * Sets the index values for different player animations
	 * Methods allow for the sprite amount of the player to be acquired
	 */
	
	public static class PlayerConstants
	{
		public static final int IDLE = 0;
		public static final int RUNNING = 1;
		public static final int UNSHEATH = 2;
		public static final int ATTACK = 3;
		public static final int PUTAWAY = 4;
		public static final int HIT = 5;
		public static final int JUMP = 6;
		public static final int JUMP_ATTACK = 7;
		public static final int DEATH = 8;
		
		
		//Returns the sprite amount of the given player action (all 8)
		public static int getSpriteAmount(int player_action)
		{
			switch(player_action)
			{
			    case IDLE:
			    case RUNNING:
			    case UNSHEATH:
			    case ATTACK:
			    case PUTAWAY:
			    case HIT:
			    case JUMP:
			    case JUMP_ATTACK:
			    case DEATH:
			    	return 8;
			    
			    default:
			    	return 1;
			}
		}
		
	}
}
