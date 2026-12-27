package Utils;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import entities.Comp;
import entities.Controller;
import entities.Phone;
import entities.Spider;
import main.Game;
import static Utils.Constants.EnemyConstants.PHONEY;;

/**
 * LoadSave
 * Controls all image imports by using InputStream and BufferedImage
 * Holds ArrayLists of enemies
 * Returns RGB values of the level
 */




public class LoadSave 
{
	public static final String PLAYER_ATLAS = "My character Jute (1).png";
	public static final String LEVEL_ATLAS = "LevelAtlas.png";
	public static final String Level_1_DATA = "Level1ImageLONG.png";
	public static final String  PLAYING_BACKGROUND_IMAGE = "BACKGROUND.png";
	public static final String  BIG_CLOUDS = "BIG_CLOUDS.png";  
	public static final String  BUILDINGS = "BUILDINGS.png"; 
	public static final String SPIDER = "SPIDER_ENEMY.png";
	public static final String PHONE = "SmallEnemy1.png";
	public static final String DS = "SmallEnemy2.png";
	public static final String CONTROLLER = "SmallEnemy3.png";
	public static final String MENU = "Menu.png";
	
	
	//Gets the Sprite Atlas of a parameter fileName
	
	public static BufferedImage GetSpriteAtlas(String fileName) 
	{
		
		BufferedImage image = null;
		InputStream is = LoadSave.class.getResourceAsStream("/"+fileName);
		
		
		try 
		{
			
			image = ImageIO.read(is);
			
			
		}
		
		catch(IOException e)
		{
			e.printStackTrace();
		}
		
		finally
		{
			try 
			{
				is.close();
			}
			catch(IOException e)
			{
				e.printStackTrace();
			}
		}
		
		return image;
		
		

		
		
	}
	
	
	//Creates an ArrayList containing all the enemies that are Phones
	public static ArrayList <Phone> GetPhones()
	{
		BufferedImage image = GetSpriteAtlas(Level_1_DATA);
		ArrayList<Phone> list = new ArrayList<>();	
		for(int j = 0; j<image.getHeight(); j++)
		{
			for(int i =0; i<image.getWidth(); i++)
			{
				Color color = new Color (image.getRGB(i, j));
				int value = color.getGreen();
				
				if(value == PHONEY)
				{
					list.add(new Phone(i*Game.TILES_SIZE, j*Game.TILES_SIZE));
				}
				
			}
			
			
		}
		
		return list;
		
	}
	
	//Creates an an ArrayList that contains all the Enemies that are Computers (otherwise called DS's)
	public static ArrayList <Comp> GetDS()
	{
		BufferedImage image = GetSpriteAtlas(Level_1_DATA);
		ArrayList<Comp> list = new ArrayList<>();	
		for(int j = 0; j<image.getHeight(); j++)
		{
			for(int i =0; i<image.getWidth(); i++)
			{
				Color color = new Color (image.getRGB(i, j));
				int value = color.getGreen();
				
				if(value == Constants.EnemyConstants.DSY)
				{
					list.add(new Comp(i*Game.TILES_SIZE, j*Game.TILES_SIZE));
				}
				
			}
			
			
		}
		
		return list;
		
	}
	
	
	//Creates an ArrayList that contains all the enemies that are Controllers
	public static ArrayList <Controller> GetControllers()
	{
		BufferedImage image = GetSpriteAtlas(Level_1_DATA);
		ArrayList<Controller> list = new ArrayList<>();	
		for(int j = 0; j<image.getHeight(); j++)
		{
			for(int i =0; i<image.getWidth(); i++)
			{
				Color color = new Color (image.getRGB(i, j));
				int value = color.getGreen();
				
				if(value == Constants.EnemyConstants.CONTROLLERY)
				{
					list.add(new Controller(i*Game.TILES_SIZE, j*Game.TILES_SIZE));
				}
				
			}
			
			
		}
		
		return list;
		
	}
	
	
	/*Gets the color value of the Spider image's RGB (i,j) and stores it in the value variable
	 * Only one spider robot in the game, so ArrayList is unnecessary 
	 */
	public static void getSpider()
	{
		BufferedImage image = GetSpriteAtlas(Level_1_DATA);
		
		for(int j = 0; j<image.getHeight(); j++)
		{
			for(int i =0; i<image.getWidth(); i++)
			{
				Color color = new Color (image.getRGB(i, j));
				int value = color.getGreen();
				
				
			}
			
			
		}
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	//Returns the levelData 2D array
	public static int[][] GetLevelData()
	{
		
		BufferedImage image = GetSpriteAtlas(Level_1_DATA);
		int[][] levelData = new int[image.getHeight()][image.getWidth()]; 
		
		for(int j = 0; j<image.getHeight(); j++)
		{
			for(int i =0; i<image.getWidth(); i++)
			{
				Color color = new Color (image.getRGB(i, j));
				int value = color.getRed();
				
				levelData[j][i] = value;
			}
			
			
		}
		
		return levelData;
	}
	
	
	
	
}
