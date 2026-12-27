package entities;

import static Utils.Constants.EnemyConstants.DSY;
import static Utils.Constants.EnemyConstants.DSY_HEIGHT;
import static Utils.Constants.EnemyConstants.DSY_WIDTH;

import main.Game;

/**
 * Comp
 * Initializes a hitbox for Computer (DS) enemies
 */



public class Comp extends Enemy

{

	public Comp (float x, float y)
	{
		super(x,y,DSY_WIDTH,DSY_HEIGHT,DSY);
		initHitBox(x,y-20,(int)(30*Game.SCALE),(int)(30*Game.SCALE));
		
		
	}
}
