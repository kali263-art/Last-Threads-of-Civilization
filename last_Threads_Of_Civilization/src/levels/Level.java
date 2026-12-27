package levels;

/**
 * Level
 * Creates a 2D array containing the Level Spite Atlas
 * Returns Sprite Index in the 2D array
 * Returns levelData
 */


public class Level 
{
	private int[][] levelData;
	
	public Level(int[][] levelData)
	{
		this.levelData = levelData;
	}
	
	public int getSpriteIndex(int x, int y)
	{
		return levelData[y][x];
	}

	public int[][] getLevelData ()
	{
		return levelData;
	}
}
