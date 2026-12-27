package entities;


import static Utils.Constants.EnemyConstants.CONTROLLERY_HEIGHT;
import static Utils.Constants.EnemyConstants.CONTROLLERY_WIDTH;
import static Utils.Constants.EnemyConstants.CONTROLLERY;
import main.Game;

/**
 * Controller
 * Initializes a hit box for controller enemies
 */



public class Controller extends Enemy
{

	public Controller (float x, float y)
	{
		super(x,y,CONTROLLERY_WIDTH,CONTROLLERY_HEIGHT,CONTROLLERY);
		initHitBox(x,y,(int)(30*Game.SCALE),(int)(30*Game.SCALE));
		
	}
}
