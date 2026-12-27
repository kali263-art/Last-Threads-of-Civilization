package entities;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;

/**
 * Entity
 * Creates and updates hit boxes for the Player and Enemies
 */


public abstract class Entity 
{
	
	protected float x,y;
	protected int width,height;
	protected Rectangle2D.Float hitbox;
	
	/*Constructor
	 * Initializes x,y,width,and height
	 */
	public Entity(float x, float y,int width, int height)
	{
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		
	}
	
	
	
	
	//Initializes a hit box according to x, y, width, and height parameters
	protected void initHitBox(float x, float y, float width, float height) 
	{
		hitbox = new Rectangle2D.Float(x,y,width,height);
		
		
		
	}
	
	//Returns hit box
	public Rectangle2D.Float getHitbox ()
	{
		return hitbox;
	}
	
	//Updates a hit box
	public void updateHitbox(int update)
	{
		hitbox.x = update;
	}
	
	
	
	
	
}
