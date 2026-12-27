package main;
import javax.imageio.ImageIO;

import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Random;

import inputs.Keyboard_Inputs;
import inputs.Mouse_Inputs;

import static Utils.Constants.PlayerConstants.*;
import static Utils.Constants.Directions.*;


/**
 * GamePanel
 * Controls the Game Object, Keyboard Inputs, and Mouse inputs
 * sets the panel size 
 * Renders the game and the gameOver screen
 * 
 */

public class GamePanel extends JPanel
{
	private Mouse_Inputs mI;
	private Game game;
	
	
 /**
  * Constructor
  * Creates a mouse listener and keyboard listener to take user keyboard/mouse inputs
  * call for the PanelSize of the Game to be set
  */
	public GamePanel(Game game)
	{
		
	    mI = new Mouse_Inputs(this);
	    this.game = game;
	    setPanelSize();
		addKeyListener(new Keyboard_Inputs(this));
	    addMouseListener(mI);
	    addMouseMotionListener(mI);
	    

	    
		
		
		
		
	} 
	

	

  //Sets the size of the Game's panel according to the game's width and height	
	private void setPanelSize() 
	{
		Dimension size = new Dimension (Game.GAME_WIDTH, Game.GAME_HEIGHT);
		setPreferredSize(size);
		
	}



	
	
	
 //gets called when play button is pressed, responsible for rendering the game and the gameOver screen
	public void paintComponent(Graphics g)
	{
		
		super.paintComponent(g);

		if (game.getGameOver()) 
		{
	        game.drawGameOver(g);  
	    } 
		else 
		{
	        game.render(g);        
	    }
		
	
		
	}
	
	
	

	//Returns the current Game
	public Game getGame ()
	{
		return game;
	}
	
	



}
