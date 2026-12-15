/**
* Lead Author(s):
* @author Jonah Wong
*
* References:
* FlowLayout
* youtube.com/watch?v=jBOpJ8giqhE&t=32
* 
* JOptionPane
* https://stackoverflow.com/questions/10716828/joptionpane-showconfirmdialog
* https://docs.oracle.com/javase/8/docs/api/javax/swing/JOptionPane.html
* https://coderanch.com/t/344527/java/System-exit-JOptionPane
* https://stackoverflow.com/questions/65552872/how-do-i-center-a-jframe
* 
* Audio
* https://stackoverflow.com/questions/26305/how-can-i-play-sound-in-java
* https://docs.oracle.com/javase/8/docs/technotes/guides/sound/programmer_guide/chapter4.html
*
* Version: 2026-12-14
*/
package src;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.File;
import java.util.Random;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;

/**
 * Purpose: constructs game view
 */

//View is-a JFrame
public class WordGameView extends JFrame
{
	//View has-a model
	private WordGameModel model;
	//View has-many (30) letters
	private Letter[] letters = new Letter[30];
	//View has-a textBox
	private JTextField textBox;
	
	private Clip clip;
	
	public WordGameView(WordGameModel model)
	{
		//do NOT remove this line
		this.model = model;
		//set application title
		this.setTitle("Guess The Word");
		//window size
		this.setSize(500, 500);
		//center on screen
		this.setLocationRelativeTo(null);
				
		//LETTERS PANEL
		//6x5 grid layout
		JPanel lettersPanel = new JPanel(new GridLayout(6, 5));
		//create 30 letters (boxes) and add them to the panel
		for(int i = 0; i < 30; i++)
		{
			letters[i] = new Letter();
			lettersPanel.add(letters[i]);
		}

		//FlowLayout needed to keep JLabel Letters square
		JPanel parentPanel = new JPanel(new FlowLayout());
		//add panel to panel, add panel to frame
		parentPanel.add(lettersPanel);
		this.add(parentPanel, BorderLayout.NORTH);
		
		//textBox needs a panel for consistent size
		JPanel textBoxPanel = new JPanel();
		//instantiate textBox, size 4
		textBox = new JTextField(4);
		//create TextBoxListener that performs actionPerformed() when text is entered
		textBox.addActionListener(new TextBoxListener(model, textBox, this));
		//add to panel, add to frame
		textBoxPanel.add(textBox);
		this.add(textBoxPanel, BorderLayout.CENTER);
		
		//music
		try
		{
			Random random = new Random();
			int randomInt = random.nextInt(3);
			String[] titles = {"32.wav", "weekend.wav", "no guitar bc i'm not home.wav"};
			File wav = new File(titles[randomInt]);
			AudioInputStream audioStream = AudioSystem.getAudioInputStream(wav);
			clip = AudioSystem.getClip();
			clip.open(audioStream);
			clip.start();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		//default settings
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
	}
	
	//populate letter boxes with color and letters
	private int row = 0;
	public void updateUI()
	{
		for(int i = 0; i < 5; i++)
		{
			letters[row].setBackground(model.getColor(i));
			letters[row].setText(model.getChar(i).toUpperCase());
			row++;
		}
		//game over check
		if(model.getGameState() == 1)
		{
			switch(model.getTries())
		    {
		        case 5:
		            gameOverScreen("Play again?", "Genius");
		            break;
		        case 4:
		            gameOverScreen("Play again?", "Magnificent");
		            break;
		        case 3:
		            gameOverScreen("Play again?", "Impressive");
		            break;
		        case 2:
		            gameOverScreen("Play again?", "Splendid");
		            break;
		        case 1:
		            gameOverScreen("Play again?", "Great");
		            break;
		        case 0:
		            gameOverScreen("Play again?", "Phew");
		            break;
		    }
		}
		else if(model.getGameState() == 2)
		{
			gameOverScreen("The word was " + model.getAnswer().toUpperCase() + ". Play again?", "Ahh Almost Almost");
		}
	}
	
	//starts new game and closes game
	private void gameOverScreen(String message, String title)
	{
		int choice = JOptionPane.showConfirmDialog(this, message, title, JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
		if(choice == JOptionPane.YES_OPTION)
		{
			//stop audio
			if(clip != null)
			{
				clip.stop();
				clip.close();
				clip = null;
			}
			
			//close game
			this.dispose();
			
			//start new game
			WordGameModel model = new WordGameModel();
			new WordGameView(model);
			
		}
		if(choice == JOptionPane.NO_OPTION)
			System.exit(0);
	}
	
	//run game here
	public static void main(String[] args)
	{
		WordGameModel model = new WordGameModel();
		if(model.isInit())
		{
			new WordGameView(model);
		}
	}
}
