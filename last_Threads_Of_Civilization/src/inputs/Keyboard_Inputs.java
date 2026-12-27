package inputs;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import gameStates.GameState;
import main.Game;
import main.GamePanel;
import static Utils.Constants.Directions.*;

/**
 * KeyBoard_Inputs
 * Controls the actions that occur when specific keys are pressed,typed, and released
 * Creates a gamePanel object to control Game Actions depending on keyboard inputs
 */



public class Keyboard_Inputs implements KeyListener
{

	private GamePanel gamePanel;
	
	/*
	 * Constructor
	 * Creates instantiates a GamePanel object gamePanel
	 */
	public Keyboard_Inputs(GamePanel gamePanel)
	{
		this.gamePanel = gamePanel;
	}
	
	
	
	//Auto-generated
	@Override
	public void keyTyped(KeyEvent e) 
	{
		
	}

	
	/**
	 * Controls Game appearance when certain keys are pressed and Player Movements
	 * When P is pressed, the game is paused
	 * When escape is pressed (during victory), the game returns to menu
	 * When escape is pressed (during game over), the game returns to menu
	 * A, D, and Space cause the player to move Left, Right, and jump (respectively)
	 */
	@Override
	public void keyPressed(KeyEvent e) 
	{
		
		if (e.getKeyCode() == KeyEvent.VK_P) 
		{
		   gamePanel.getGame().togglePause();
		}
		
		if(e.getKeyCode() == KeyEvent.VK_ESCAPE)
		{
		    if(gamePanel.getGame().gameState == GameState.VICTORY)
		    {
		    	gamePanel.getGame().goToMenu();
		    }
		}
		
		
		int code = e.getKeyCode();

	    if (code == KeyEvent.VK_ESCAPE && gamePanel.getGame().getGameOver()) 
	    {
	        gamePanel.getGame().goToMenu();
	    }
		
		
		
		
		
		switch(e.getKeyCode())
		{
		

			case KeyEvent.VK_A:
			gamePanel.getGame().getPlayer().setLeft(true);
			break;
			case KeyEvent.VK_D:
			gamePanel.getGame().getPlayer().setRight(true);
			break;
			
			case KeyEvent.VK_SPACE:
			gamePanel.getGame().getPlayer().setJump(true);
			break;
			
		
		}
		
		
		
		
	}

	
	//Control what happens when a key is released
	@Override
	public void keyReleased(KeyEvent e) 
	{
		
		switch(e.getKeyCode())
		{
		
			
			
			case KeyEvent.VK_A:
			gamePanel.getGame().getPlayer().setLeft(false);
			break;

			case KeyEvent.VK_D:
			gamePanel.getGame().getPlayer().setRight(false);
			break;
		
			case KeyEvent.VK_SPACE:
			gamePanel.getGame().getPlayer().setJump(false);
			break;	
		}
		

	}


	
}

