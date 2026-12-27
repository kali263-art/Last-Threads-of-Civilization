package main;

import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;

import javax.swing.JFrame;

//JFrame - the backbone for a window, the frame of a painting, part of larger collections of GUI's (graphical user interface)

/**
 * GameWindow
 * Creates the borders/size of the Game
 * Controls the visibility of the frame
 * Ensures that the window is exited when close
 */
public class GameWindow 

{
	private JFrame jframe; 
	
	/**
	 * Creates the jFrame (window)
	 * Allows for visibility of the window
	 * adds a WindowFocusListener
	 * Sets the Game Window's size
	 */
	
	public GameWindow (GamePanel gamePanel)
	{
		jframe = new JFrame();
		jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		jframe.add(gamePanel);
		jframe.setLocationRelativeTo(null);
		jframe.setResizable(false);
		jframe.pack();
		jframe.setVisible(true);
		jframe.addWindowFocusListener(new WindowFocusListener() 
		{

			
			//Used to make sure that the game understood when the User's input exited the window
			@Override
			public void windowGainedFocus(WindowEvent e) 
			{
				//System.out.println("BYEE!");
				
			}

			
			//Restored focus in the case that the user exited the game
			@Override
			public void windowLostFocus(WindowEvent e) 
			{
				gamePanel.getGame().windowFocusLost();
				
			}
			
		});
				
	}
}
