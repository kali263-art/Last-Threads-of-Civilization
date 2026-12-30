## Sprite Action Array Bug

While testing my walking action array, I realized the array loop was not iterating through all the walking sprites and was stuck on the first frame.

<img width="480" height="289" alt="image" src="https://github.com/user-attachments/assets/5847a5ba-e128-45e5-8d03-c0f41bc5a8ac" />

**Fix:** I verified that the nested for loop in the loadAnimations() method (creates animation array) held the correct amount of walking sprites and restructured the loop in the updateAnimationTick() method.

<br>

## Asymmetrical Enemy Hitboxes

Introducing enemy hitboxes let me restrict the small enemies' pacing to their respective platforms. However, trying to attack enemies revealed their hitboxes were not correctly aligned, allowing them to be untouchable. 

<img width="154" height="132" alt="image" src="https://github.com/user-attachments/assets/e6ebdf51-0f5f-409f-b41d-c9f815b2dff4" />

(red is player attackbox)

Additionally, the main spider enemy that chases the player's hitbox was so large that it was difficult to get it to obey the game's gravity/level.

<img width="358" height="304" alt="image" src="https://github.com/user-attachments/assets/9f1b6579-839a-46a2-805e-056092ad58e4" />

<br>


**Fix:** By creating colored squares that represented the small enemy hitboxes, I visually adjusted them to fit fairly. With the spider, I was unfortunately unable to figure out how to make it obey the level's gravity. I countered this by making the spider's hitbox very tall so that the player would face the same consequences regardless of where the spider is.

<br>

## JDK Version Error

As I prepared to export my jar file, an Eclipse IDE update request appeared and I naively agreed. Due to some of my code relying on an older version of JDK, my program was now filled with errors. 

<img width="5712" height="4284" alt="IMG_4082 (1)" src="https://github.com/user-attachments/assets/38112469-2730-426e-9cf1-cc4f36e5ff4c" />
(moments before disaster)

**Fix:** I spent that night correcting the code that depended on the older JDK to be compatible with newer IDE and JDK versions.


