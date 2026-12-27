package entities;
import static Utils.Constants.EnemyConstants.*;

import main.Game;


/**
 * Phone
 * Initializes a hit box for phone enemies
 */
public class Phone extends Enemy

{
	
	public Phone (float x, float y)
	{
		super(x,y,PHONEY_WIDTH,PHONEY_HEIGHT,PHONEY);
		initHitBox(x,y,(int)(30*Game.SCALE),(int)(30*Game.SCALE));
		
	}
	
	

		
	
}
