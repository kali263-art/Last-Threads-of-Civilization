package audio;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.net.URL;

/**
 * GameSound
 * Converts the parameter .wav files into playable audio
 */
public class GameSound 
{

	 private Clip clip;

	    // Load and play a .wav file from the classpath (inside res)
	    public void playMusic(String filePath, boolean loop) 
	    {
	        stopMusic(); 

	        try 
	        {
	            
	            URL url = getClass().getResource("/" + filePath);
	            if (url == null) 
	            {
	                System.err.println("Could not find file: " + filePath);
	                return;
	            }

	            AudioInputStream audio = AudioSystem.getAudioInputStream(url);
	            clip = AudioSystem.getClip();
	            clip.open(audio);

	            if (loop) 
	            {
	                clip.loop(Clip.LOOP_CONTINUOUSLY);
	            }

	            clip.start();
	        } 
	        catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) 
	        {
	            e.printStackTrace();
	        }
	    }

	    
	    //Stops the music
	    public void stopMusic() 
	    {
	        if (clip != null && clip.isRunning()) 
	        {
	            clip.stop();
	            clip.close();
	        }
	    }
}