package Utils;

import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

import main.Game;

/**
 * HelpMethods
 * Contains methods relating to Entity gravity, location, and tile detection
 * 
 * */



public class HelpMethods 
{
	
	/**
	 * Checks to see if the entity can move in a given location
	 * In order to move, the location must not be solid
	 */
	public static boolean CanMoveHere(float x, float y, float width, float height, int[][] lvlData)
	{
			if(!IsSolid(x,y,lvlData))
			{
				if(!IsSolid(x+width,y+height,lvlData))
				{
					if(!IsSolid(x+width,y, lvlData))
					{
						if(!IsSolid(x,y+height,lvlData))
						{
							return true;
						}
					}
				}
			}
			return false;
	}
	
	//Checks to see if a given level location is solid
	private static boolean IsSolid(float x, float y,int[][] lvlData )
	{
		int maxWidth = lvlData[0].length*Game.TILES_SIZE;
		
		if(x < 0 || x >= maxWidth)
		{
			return true;
		}

	    if(y < 0 || y >= Game.GAME_HEIGHT)
	    {
	    	return true;
	    }

	    int xIndex = (int)(x / Game.TILES_SIZE);
	    int yIndex = (int)(y / Game.TILES_SIZE);

	    int value = lvlData[yIndex][xIndex];


	    if(value != 0)
	    {
	    	return true;
	    }

	    return false;
	}
	
	
	//Returns the position of the entity if they are next to a wall
	public static float GetEntityXPosNextToWall(Rectangle2D.Float hitbox, float xSpeed)
	{
		int currentTile = (int)(hitbox.x/Game.TILES_SIZE);
		if(xSpeed>0)
		{
			int tileXPos = currentTile*Game.TILES_SIZE;
			int xOffset = (int)(Game.TILES_SIZE-hitbox.width);
			return tileXPos + xOffset -1; 
			
		}
		else
		{
			
			return currentTile*Game.TILES_SIZE;
		}
	}
	
	
	/*Returns the position of an entity if they are under the roof/above the floor 
	 * Useful for if a player is jumping/falling
	 */
	public static float GetEntityYPosUnderRoofOrAboveFloor(Rectangle2D.Float hitbox, float airSpeed)
	{
		int currentTile = (int)((hitbox.y+hitbox.height)/Game.TILES_SIZE);
		
		if(airSpeed > 0)
		{
			
			int tileYPos = currentTile*Game.TILES_SIZE;
			int yOffset = (int)(Game.TILES_SIZE-hitbox.height);
			return tileYPos + yOffset - 1;
		}
		else
		{
			
			return currentTile*Game.TILES_SIZE;
			
		}
	}
	
	//Checks to see if an entity is on the floor
	
	public static boolean isEntityOnFloor(Rectangle2D.Float hitbox,int[][] lvlData)
	{
		
		
		if(!IsSolid(hitbox.x,hitbox.y+hitbox.height+1, lvlData))
		{
			if(!IsSolid(hitbox.x+hitbox.width,hitbox.y+hitbox.height+1, lvlData))
			{
				return false;
			}
		}
		return true;
	}
	
	//Returns a boolean answering if the entity is on the floor
	public static boolean isFloor(Rectangle2D.Float hitbox, float xSpeed, int[][] lvlData)
	{
		if(xSpeed > 0) 
	    {
	        return IsSolid(hitbox.x + hitbox.width + xSpeed,hitbox.y + hitbox.height + 1,lvlData);
	    }
	    else 
	    {
	        return IsSolid(hitbox.x + xSpeed, hitbox.y + hitbox.height + 1, lvlData);
	    }
	}
	
}
