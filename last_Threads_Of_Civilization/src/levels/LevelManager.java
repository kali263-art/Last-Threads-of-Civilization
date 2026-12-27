package levels;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

import Utils.LoadSave;
import main.Game;


/**
 * LevelManager
 * Manages anything pertaining to the Game's level
 * Imports level the level Atlas
 * Draws the level
 * Returns the current level
 */



public class LevelManager 
{

	private Game game;
	private BufferedImage[] levelSprite;
	private Level levelOne;
	
	
	/*
	 * Constructor
	 * instantiates a game object and creates the current level from LoadSave
	 */
	public LevelManager(Game game)
	{
		this.game = game;
		importOutsideSprites();
		levelOne = new Level (LoadSave.GetLevelData());
	}
	
	//Imports the level Atlas into the levelSprite array
	private void importOutsideSprites() 
	{
		BufferedImage img = LoadSave.GetSpriteAtlas(LoadSave.LEVEL_ATLAS);
		
		levelSprite = new BufferedImage[4];  //16 * 85
		
		for(int j = 0; j<2; j++)
		{
			for(int i = 0; i<2; i++)
			{
				int index = j*2+i;
				levelSprite[index] = img.getSubimage(i*32, j*32, 32, 32);
				
			}
		}
		
	}

	//draws the level given a Graphics object and the offset of the level
	public void draw (Graphics g, int lvlOffset)
	{
		
		
		
		for(int j = 0; j<levelOne.getLevelData().length; j++)
		{
			for(int i = 0; i<levelOne.getLevelData()[0].length; i++)
			{
				int index = levelOne.getSpriteIndex(i,j);
				if(index != 0)
				{
					g.drawImage(levelSprite[index], Game.TILES_SIZE*i-lvlOffset, Game.TILES_SIZE*j, Game.TILES_SIZE,Game.TILES_SIZE, null);
				}
				
			}
		}
	}
	
	public void update()
	{
		
	}
	
	//Returns the current level
	public Level getCurrentLevel()
	{
		return levelOne;
	}
	
}
