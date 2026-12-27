package main;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.Random;
import Utils.LoadSave;
import audio.GameSound;
import entities.Enemy_Manager;
import entities.Player;
import gameStates.GameState;
import levels.LevelManager;

import static Utils.Constants.Environment.*;

/**
 * Game
 * 
 * Controls the flow of the game.
 * Controls the game loop, updates, audio, rendering, and collisions
 * 
 * Responsible for:
 * Executing the game loop
 * Rendering the game states, levels, enemies, and player
 * Initializes classes Enemy_Manager, Player, and LevelManager
 * 
 */







public class Game implements Runnable

{
	
	private GameWindow gw;
	private GamePanel gamePanel;
	private Thread gameThread;
	private final int FPS_SET = 120;
	private final int UPS_SET = 170;
	private Enemy_Manager enemyManager;
	
	public final static int TILES_DEFAULT_SIZE = 32;
	public final static float SCALE = 1.5f;
	public final static int TILES_IN_WIDTH = 26;
	public final static int TILES_IN_HEIGHT = 14;
	public final static int TILES_SIZE = (int)(TILES_DEFAULT_SIZE*SCALE);
	public final static int GAME_WIDTH = TILES_SIZE * TILES_IN_WIDTH;
	public final static int GAME_HEIGHT = TILES_SIZE * TILES_IN_HEIGHT;
	private Player player;
	private LevelManager levelManager;
	public static int floorTile = LoadSave.GetLevelData().length - 1; 
	public static float groundY = floorTile * Game.TILES_SIZE; 
	
	private int xLvlOffset;
	private int leftBorder = (int)(.2*Game.GAME_WIDTH);
	private int rightBorder = (int)(.8*Game.GAME_WIDTH);
	private int lvlTilesWide = LoadSave.GetLevelData()[0].length;
	private int maxTilesOffset = lvlTilesWide - Game.TILES_IN_WIDTH;
	private int maxLvlOffsetX = maxTilesOffset*Game.TILES_SIZE;
	private int[] buildingsPos;
	private BufferedImage backgroundImg, bigCloud,buildings;
	private Random rnd = new Random();
	private float cloudXOffset = 0;   
	private float cloudSpeed = 0.3f;  
	
	public GameState gameState = GameState.MENU; 
	private boolean startGame = false;          
    private boolean isGameOver = false;
    
     
	private BufferedImage menuBackground, gameOver,pause,victory; 
	private GameSound musicPlayer;
	private boolean menuMusicStarted = false;
	private boolean levelMusicStarted = false;
	private boolean cutsceneMusicStarted = false;
	private boolean gameOverMusicStarted = false;
	private boolean paused = false;
	private GameState prevState;
	private boolean showRunMessage = true;
	private int runMessageTimer = 0;
	private int runMessageDuration = 400; 
	 
	 
	 
	/** Game Constructor
	 * Initializes all classes involved in the game (Player, Level, Enemies) through calling initClasses
	 * Loads the images for the background, menuBackground screen, gameOver screen, pause Screen, and victoryScreen
	 * Creates a new GamePanel
	 * starts the GameLoop
	 */
	public Game ()
	{
		
		
		
		musicPlayer = new GameSound();
		if(!menuMusicStarted) 
		{
            musicPlayer.playMusic("Menu.wav", true);
            menuMusicStarted = true;
        }
		
		
		backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.PLAYING_BACKGROUND_IMAGE);
		bigCloud = LoadSave.GetSpriteAtlas(LoadSave.BIG_CLOUDS);
		buildings = LoadSave.GetSpriteAtlas(LoadSave.BUILDINGS);
		menuBackground = LoadSave.GetSpriteAtlas(LoadSave.MENU);
		gameOver = LoadSave.GetSpriteAtlas("GameOver.png");
		pause = LoadSave.GetSpriteAtlas("Pause.png");
		victory= LoadSave.GetSpriteAtlas("Victory.png");
		buildingsPos = new int[8];
		initClasses();
		for(int i = 0 ; i<buildingsPos.length; i++)
		{
			buildingsPos[i] = (int)(400*Game.SCALE);
		}
		
		gamePanel = new GamePanel(this);
		gw = new GameWindow(gamePanel);
		gamePanel.setFocusable(true);
		gamePanel.requestFocus();
		startGameLoop();
		
	}

	 
	
	//Resets the flags that determine when specific sound tracks play
	 public void resetMusicFlags() 
	 {
	        menuMusicStarted = false;
	        levelMusicStarted = false;
	        gameOverMusicStarted = false;
	 }
	
	
	
	
	
	

	//Initializes classes LevelManager, Player, and EnemyManager
	 public void initClasses() 
	{
		
		 
		levelManager = new LevelManager(this);
		player = new Player(200,200,(int)(64*SCALE),(int)(60*SCALE),this);
		enemyManager = new Enemy_Manager(this,player);
		player.loadLevelData(levelManager.getCurrentLevel().getLevelData());
		
	}

	//Starts the game loop
	private void startGameLoop()
	{
		gameThread = new Thread(this);
		gameThread.start();    
	}
	
	
	/**Updates the Game State by using a switch.
	 * Cases check for Game States MENU, PLAYING, GAMEOVER
	 * Allows respective Game States music to be played 
	 * Displays run message shown at the beginning of the level
	 */
	public void update() 
	{
		
		
		switch(gameState) 
		{
        case MENU:
            break;

        case PLAYING:
  
            if(!levelMusicStarted) 
            {
                musicPlayer.stopMusic(); 
                musicPlayer.playMusic("Level.wav", true);
                levelMusicStarted = true;
            }
            
            if(showRunMessage)
            {
                runMessageTimer++;

                if(runMessageTimer > runMessageDuration)
                {
                    showRunMessage = false;
                }
            }
            
            

            
            player.update(levelManager.getCurrentLevel().getLevelData());
            enemyManager.update(levelManager.getCurrentLevel().getLevelData(), player);
            levelManager.update();
            checkCloseToBorder();
            break;

        case GAME_OVER:
            break;

            
         
            
           }
		
	}
	
	
	//Draws the victory screen for when the player completes the level
	private void drawVictory(Graphics g)
	{
	    if(victory == null) return;

	    int imgWidth = victory.getWidth();
	    int imgHeight = victory.getHeight();

	    int drawX = (GAME_WIDTH - imgWidth) / 2;
	    int drawY = (GAME_HEIGHT - imgHeight) / 2;

	    g.drawImage(victory, drawX, drawY, null);
	}
	
	
	
	
	//Draws the menu/home screen
	private void drawMenu(Graphics g) 
	{
		 
		
		
		if(menuBackground != null) 
		{
	        g.drawImage(menuBackground, 0, 0, GAME_WIDTH, GAME_HEIGHT, null);
	    } 
		else 
		{
	        g.setColor(Color.BLACK);
	        g.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);
	    }

	    
	   
	
	}
	
	
	
	
	
	
	//Checks to see how close the player's hit box is to the border of a tile
	private void checkCloseToBorder() 
	{
		int playerX = (int)player.getHitbox().x;
		int diff = playerX - xLvlOffset;
		
		if(diff>rightBorder)
		{
			xLvlOffset+= diff - rightBorder;
		}
		
		else if (diff<leftBorder)
		{
			xLvlOffset+=diff - leftBorder;
		}
		
		if(xLvlOffset>maxLvlOffsetX)
		{
			xLvlOffset=maxLvlOffsetX;
		}
		
		else if (xLvlOffset<0)
		{
			xLvlOffset = 0;
		}
	}





    //Draws each Game State depending on the value of gameState
	
	public void render (Graphics g)
	{
	
		switch(gameState) 
		{
        case MENU:
            drawMenu(g);
            break;
        case PLAYING:
            drawPlaying(g);
            break;
        case GAME_OVER:
            drawGameOver(g);
            break;
        
		case PAUSED:
			drawPaused(g);
			break;
		
		case VICTORY:
		       
		    drawVictory(g);
		    break;
		}	
		
		
			
		
	  
	}


	//Switches gameState value to VICTORY, stops level music, and plays the victory sound track
	
	public void victory() 
	{
	    gameState = GameState.VICTORY;

	    
	    musicPlayer.stopMusic();

	    
	    musicPlayer.playMusic("Victory.wav", false);
	}
	
	
	
	

	//Draws the pause screen if pause is not null
	private void drawPaused(Graphics g) 
	{

		if(pause != null) 
		{
	        g.drawImage(pause, 0, 0, GAME_WIDTH, GAME_HEIGHT, null);
	    } 
		else 
		{
	       
	        g.setColor(Color.BLACK);
	        g.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);
	    }
		
		
	}




/**Draws the PLAYING Game State
 * The background and clouds are drawn
 * levelManager (the level) is drawn
 * Player (the player) is drawn
 * EnemyManager (the enemies) are drawn
 * Run message is shown
 */
	private void drawPlaying(Graphics g) 
	{
		 g.drawImage(backgroundImg, 0, 0, GAME_WIDTH, GAME_HEIGHT, null);
		    drawClouds(g);
		    
		    if(levelManager != null)
		        levelManager.draw(g, xLvlOffset);

		    if(player != null)
		        player.render(g, xLvlOffset);

		    if(enemyManager != null)
		        enemyManager.draw(g, xLvlOffset);
		    
		    if(showRunMessage)
		    {
		        String text = "RUN FROM THE ROBOT!";
		        
		        g.setColor(Color.WHITE);
		        g.setFont(new Font("Arial", Font.BOLD, 40));

		        FontMetrics fm = g.getFontMetrics();
		        int textWidth = fm.stringWidth(text);

		        int x = (GAME_WIDTH - textWidth) / 2;
		        int y = GAME_HEIGHT / 4;

		        g.drawString(text, x, y);
		    }
		    
		    
	}
	
	
	
	
	
	//Draws the clouds in the background with parallax
	
	private void drawClouds(Graphics g) 
	{
		if(bigCloud == null) 
			{
				return;
			}

		float cloudScale = 5f;
	    int cloudW = (int)(bigCloud.getWidth()*cloudScale);
	    int cloudH = (int)(bigCloud.getHeight()*cloudScale-20);
	    int cloudY = (int)(.05 * Game.SCALE);

	    float parallaxSpeed = 0.3f;
	   
	    int cloudOffset = (int)(xLvlOffset * parallaxSpeed) % cloudW;
	    for(int i = -1; i <= Game.GAME_WIDTH / cloudW + 1; i++)
	    {
	        int x = i * cloudW - cloudOffset;
	        g.drawImage(bigCloud, x, cloudY, cloudW, cloudH, null);
	    }

	    

	    int extraHeight = 40;

	    float buildingScale = 15f;
	    for(int i = 0; i < 5; i++)
	    {
	    	
	        int y = 300;
	    	
	    	int width = (int)(buildings.getWidth()*Game.SCALE);
	    	int height =(int) (buildings.getHeight()*Game.SCALE);
	    	int x = i * width - (int)(xLvlOffset * 0.3f);
	        g.drawImage(buildings, x, y, (int)(width*buildingScale), (int)(height*buildingScale), null);
	    }
	    
     }






	/** The Main Game Loop
	 *  Controls Frames per Second and Updates per Second
	 *  Runs continuously as long as gameThread is not null
	 *  Calls for frames to be rendered
	 */
	public void run() 
	{
	
		double timePerFrame = 1000000000.0/FPS_SET;
		double timePerUpdate =1000000000.0/UPS_SET;
		long previousTime = System.nanoTime();
		
		
		
		int frames = 0;
		int updates = 0;
		long lastCheck = System.currentTimeMillis();
		
		double deltaU = 0;
		double deltaF = 0;
		
		while(gameThread != null)
			
		{
			long currentTime = System.nanoTime();
			
			deltaU += (currentTime - previousTime) / timePerUpdate;
			deltaF +=(currentTime - previousTime) / timePerFrame;
			previousTime = currentTime;
			
			if(deltaU>=1)
			{
				update();
				updates++;
				deltaU--;
			}
			
			if(deltaF>=1)
			{
				gamePanel.repaint();
				frames++;
				deltaF--;
			}
			
			
			if(System.currentTimeMillis()-lastCheck >= 1000)  
			{
				lastCheck = System.currentTimeMillis();
				frames=0;
				updates = 0;
			}
		}
		
	}
	
	
	
	//restores game window if focus is lost and detects when the window is no longer active
	public void windowFocusLost()
	{
		player.resetDirBooleans();
	}
	public Player getPlayer()
	{
		return player;
	}


	
	/**resets all elements of the game loop
	 * Creates a new Player
	 * Creates new Enemies
	 * Loads the current level
	 * resets startGame and isGameOver booleans
	*/
	public void resetAll()
	{
		resetMusicFlags();
		showRunMessage = true;
		runMessageTimer = 0;
		levelManager = new LevelManager(this);
		    
		 player = new Player(200, 200, (int)(64 * SCALE), (int)(60 * SCALE), this);
		 enemyManager = new Enemy_Manager(this, player);

		 player.loadLevelData(levelManager.getCurrentLevel().getLevelData());

		 
		 xLvlOffset = 0;

		    
		 startGame = false; 
		    isGameOver = false; 
	}
	
	
	//Checks to see if an attack hits an enemy
	public void checkEnemyHit(Rectangle2D.Float attackBox)
	{
		enemyManager.checkEnemyHit(attackBox);
	}
	
	//returns boolean isGameOver
	public boolean getGameOver()
	{
		return isGameOver;
	}
	
	
	/**Changes the Game State to GAME_OVER and sets isGameOver boolean to true
	*stops level music and plays the GameOver sound track
	* calls for gameOver to be painted on the screen
	*/
	public void gameOver() 
	{
	  

		isGameOver = true;
	    gameState = GameState.GAME_OVER;

	    musicPlayer.stopMusic();

	    musicPlayer.playMusic("GameOver.wav", false);

	    gamePanel.repaint();
	
	}
	
	
	//Draws the game over screen if gameOver is not null
	public void drawGameOver (Graphics g)
	{
		if(gameOver == null) return; 

	    
	    int imgWidth = gameOver.getWidth();
	    int imgHeight = gameOver.getHeight();
	    int drawX = (GAME_WIDTH - imgWidth) / 2;
	    int drawY = (GAME_HEIGHT - imgHeight) / 2;

	    g.drawImage(gameOver, drawX, drawY, null);
	}
	
	/**Returns the player to the menu
	* Resets all of the elements of the game (Player, Level, Enemies, Music)
	*/
	public void goToMenu() 
	{
	   
	    startGame = false; 
	    xLvlOffset = 0;    
	    resetAll();        
	    gameState = GameState.MENU; 
	    musicPlayer.stopMusic();                 
	    musicPlayer.playMusic("Menu.wav", true); 
	}
	

	//returns if the game is paused
	public boolean isPaused() 
	{
	    return paused;
	}

	
	/** Executes when the player toggles the pause button
	 * Stores the previous Game State and sets the current Game State to PAUSED
	 * Stops level music if paused, but continues music depending on what the previous Game State was
	  */
	public void togglePause() 
	{
	    paused = !paused;
	    
	    if(paused) 
	    {
	
	        prevState = gameState;
	        gameState = GameState.PAUSED;
	        musicPlayer.stopMusic(); 
	    } 
	    else 
	    {
	        gameState = prevState;
	        switch(prevState) 
	        {
	            case PLAYING:
	                musicPlayer.playMusic("Level.wav", true);
	                break;
	            case MENU:
	                musicPlayer.playMusic("Menu.wav", true);
	                break;
	            case GAME_OVER:
	            	musicPlayer.playMusic("GameOver.wav",true);
	            
	        }
	    }
	}
	
  
	
	
	
}
