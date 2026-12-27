package inputs;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import gameStates.GameState;
import main.Game;
import main.GamePanel;

/**
 * Mouse_Inputs
 * Controls the game's actions when Mouse Inputs are received
 * Triggered by Game States
 */

public class Mouse_Inputs implements MouseListener,MouseMotionListener
{
	private GamePanel gamePanel;
	
	/*
	 * Constructor
	 * Instantiates a GamePanel object
	 */
	public Mouse_Inputs(GamePanel gamePanel)
	{
		this.gamePanel = gamePanel;
		
	}
	
	//Auto-generated
	@Override
	public void mouseDragged(MouseEvent e) 
	{
		// TODO Auto-generated method stub
		
	}

	//Auto-generated
	@Override
	public void mouseMoved(MouseEvent e) 
	{
		
		
		
	}

	/*
	 * Creates a game object that sets new values to GameState
	 * If the player clicks in the menu, the game's classes initialize
	 * Otherwise, if the game is over, the player can click to continue
	 * Sets the player to attacking if they click
	 */
	@Override
	public void mouseClicked(MouseEvent e) 

	{
		Game game = gamePanel.getGame();

       
		
		 if (game.getGameOver()) 
		 {
		        game.resetAll();
		 }
	
		
		
		if(game.gameState == GameState.MENU) 
        {
            game.gameState = GameState.PLAYING;
            game.initClasses(); 
        } 
        else if(game.gameState == GameState.GAME_OVER) 
        {
            game.gameState = GameState.MENU;
        }
		
		
		if(e.getButton()==MouseEvent.BUTTON1)
		{
			gamePanel.getGame().getPlayer().setAttacking(true);
		}
		
	}

	
	//Auto-generated
	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	//Auto-generated
	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	//Auto-generated
	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	//Auto-generated
	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	
}
