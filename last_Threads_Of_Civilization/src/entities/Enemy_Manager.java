package entities;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import Utils.Constants.EnemyConstants;
import Utils.LoadSave;
import main.Game;
import static Utils.Constants.EnemyConstants.*;

/**
 * Enemy_Manager
 * Manages all enemy Entities
 * Stores all instances of an Enemy
 * Loads and Draws the enemies
 */


public class Enemy_Manager 
{
	private Game playing;
	private BufferedImage[][] phoneyArray;
	private BufferedImage[][] compArray;
	private BufferedImage[][] controllerArray;
	private BufferedImage[][] spiderArray;
	private ArrayList<Phone> phones = new ArrayList<>();
	private ArrayList<Comp> DS = new ArrayList<>();
	private ArrayList<Controller> controllers = new ArrayList<>();
	private Spider spider;
	private Player player;
	
	/**
	 * Constructor
	 * Initializes a Player and Game object
	 * Loads the enemy images and adds enemies
	 * Creates a single spider enemy
	 */
	public Enemy_Manager(Game playing, Player player)
	{
		this.player = player;
		this.playing = playing;
		loadEnemyImages();
		addEnemies();
		int groundY = Game.GAME_HEIGHT - Game.TILES_SIZE; 
	    float spawnX = -200;                            
	    float spawnY = groundY - SPIDEY_HEIGHT -370;            

	    spider = new Spider(spawnX-300, spawnY, SPIDEY_WIDTH, SPIDEY_HEIGHT, EnemyConstants.SPIDEY,playing);
	    
	}
	
	
	
	//Checks to see if an enemy has been attacked by the player depending on their type
	public void checkEnemyHit(Rectangle2D.Float attackBox)
	{
		for(Phone p : phones)
		{
			
			if(p.isActive())		
			{
				if(attackBox.intersects(p.getHitbox()))
				{
					p.hurt(20); 
					p.takeKnockback((int)(player.getHitbox().x), 2.5f, 15); 
					
				}
			}
			
			
		}
		
		for(Controller c : controllers)
		{
			
			if(c.isActive())
				
			{
				if(attackBox.intersects(c.getHitbox()))
				{
					c.hurt(20); 
					c.takeKnockback((int)(player.getHitbox().x), 2.5f, 15); 
					
				}
			}
			
			
		}
		
		for(Comp d : DS)
		{
			if(d.isActive())
			{
				if(attackBox.intersects(d.getHitbox()))
				{
					d.hurt(20); 
					d.takeKnockback((int)(player.getHitbox().x), 2.5f, 15); 
					
				}
			}
			
			
			
		}
		
		
		
		
		
		
	}
	
	//adds enemies to their respective ArrayLists
	private void addEnemies() 
	{
      phones = LoadSave.GetPhones();
      DS = LoadSave.GetDS();
      controllers = LoadSave.GetControllers();
		
	}

	/*
	 * Updates the enemies depending on whether or not they are active
	 */
	public void update (int[][]lvlData, Player player)
	{
		for(Phone p: phones)
		{
			if(p.isActive())
			{
				p.update(lvlData, player);
			}
			
		}
		
		for(Comp d: DS)
		{
			if(d.isActive())
			{
				d.update(lvlData, player);
			}
		}
		
		for(Controller c: controllers)
		{
			if(c.isActive())
			{
				c.update(lvlData, player);
			}
		}
		
		 if(spider != null)
		 {
			 spider.update(lvlData, player);
		 }
		
	}
	
	/*
	 * Draws each enemy based on their respective draw methods
	 * Spider is drawn (spawns once)
	 */
	public void draw (Graphics g, int xLvlOffset)
	{

		drawDS(g, xLvlOffset);
		drawPhones(g, xLvlOffset);
		drawControllers(g, xLvlOffset);
		if(spider != null)
		{
		    g.drawImage(spiderArray[spider.getEnemyState()][spider.getAniIndex()],(int)(spider.getHitbox().x - xLvlOffset)-300,(int)(spider.getHitbox().y)-55,SPIDEY_WIDTH*3,SPIDEY_HEIGHT*3,null);
		}
	}
	
	//Draws each Phone in the phones ArrayList
	private void drawPhones(Graphics g, int xLvlOffset) 
	{
		for(Phone p: phones)
		{
			if(p.isActive())
				{
					g.drawImage(phoneyArray[p.getEnemyState()][p.getAniIndex()], (int)(p.getHitbox().x-xLvlOffset), (int)(p.getHitbox().y-20), (int)(PHONEY_WIDTH*1.2),(int)(PHONEY_HEIGHT*1.2), null);
				}
		}
		
		
	}
	
	//Draws each DS (Comp) in the DS ArrayList
	private void drawDS(Graphics g, int xLvlOffset) 
	{
        for (Comp d: DS)
		{
        	if(d.isActive())
        	{
        		g.drawImage(compArray[d.getEnemyState()][d.getAniIndex()], (int)(d.getHitbox().x-xLvlOffset), (int)(d.getHitbox().y-20), DSY_WIDTH*1,DSY_HEIGHT, null);
        	}
			
		}
		
		
	}
	
	//Draws each Controller in the controllers ArrayList
	private void drawControllers(Graphics g, int xLvlOffset) 
	{
        for (Controller c: controllers)
		{
			if(c.isActive())
			{
				g.drawImage(controllerArray[c.getEnemyState()][c.getAniIndex()], (int)(c.getHitbox().x-xLvlOffset), (int)(c.getHitbox().y-20), (int)(CONTROLLERY_WIDTH*1.2),(int)(CONTROLLERY_HEIGHT*1.2), null);
			}
        	
		}
		
		
	}
	
	
	
	
	
	//Loads the enemy images depending on their respective 2D arrays
	private void loadEnemyImages() 
	{
		
		phoneyArray = new BufferedImage[3][8];
		BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.PHONE);
		for(int j = 0; j<phoneyArray.length; j++)
		{
			for(int i = 0; i<phoneyArray[0].length; i++)
			{
				phoneyArray[j][i] = temp.getSubimage(i*PHONEY_WIDTH_DEFAULT, j*PHONEY_HEIGHT_DEFAULT, PHONEY_WIDTH_DEFAULT, PHONEY_HEIGHT_DEFAULT);
				
			}
		}
		
		compArray = new BufferedImage[3][8];
		BufferedImage temp1 = LoadSave.GetSpriteAtlas(LoadSave.DS);
		for(int j = 0; j<compArray.length; j++)
		{
			for(int i = 0; i<compArray[0].length; i++)
			{
				compArray[j][i] = temp1.getSubimage(i*DSY_WIDTH_DEFAULT, j*DSY_HEIGHT_DEFAULT, DSY_WIDTH_DEFAULT, DSY_HEIGHT_DEFAULT);
				
			}
		}
		
		controllerArray = new BufferedImage[3][8];
		BufferedImage temp2 = LoadSave.GetSpriteAtlas(LoadSave.CONTROLLER);
		for(int j = 0; j<controllerArray.length; j++)
		{
			for(int i = 0; i<controllerArray[0].length; i++)
			{
				controllerArray[j][i] = temp2.getSubimage(i*CONTROLLERY_WIDTH_DEFAULT, j*CONTROLLERY_HEIGHT_DEFAULT, CONTROLLERY_WIDTH_DEFAULT, CONTROLLERY_HEIGHT_DEFAULT);
				
			}
		}
		
		
		
		BufferedImage temp3 = LoadSave.GetSpriteAtlas(LoadSave.SPIDER);

        int framesPerRow = temp3.getWidth() / SPIDEY_WIDTH_DEFAULT;
        int numRows = temp3.getHeight() / SPIDEY_HEIGHT_DEFAULT;

        spiderArray = new BufferedImage[numRows][framesPerRow];

        for(int j = 0; j < numRows; j++) 
        {
        	for(int i = 0; i < framesPerRow; i++) 
        	{spiderArray[j][i] = temp3.getSubimage(i * SPIDEY_WIDTH_DEFAULT,j * SPIDEY_HEIGHT_DEFAULT,SPIDEY_WIDTH_DEFAULT,SPIDEY_HEIGHT_DEFAULT);
            }
        }
		
		
		
	}

}
