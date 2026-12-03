/**
* Lead Author(s):
* @author Jonah Wong
*
* References:

*
* Version: 2026-11-15
*/
package src;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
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
	
	public WordGameView(WordGameModel model)
	{
		//do NOT remove this line
		this.model = model;
		//set application title
		this.setTitle("Guess The Word");
		//set to FLOW layout
		this.setLayout(new FlowLayout());
		//window size
		this.setSize(800, 600);		
				
		//LETTERS PANEL
		//6x5 grid layout
		JPanel lettersPanel = new JPanel(new GridLayout(6, 5));
		
		//create 30 letters (boxes) and adds them to the panel
		int count = 0;
		while(count < 30)
		{
			letters[count] = new Letter();
			lettersPanel.add(letters[count]);
			count++;
		}
		
		//add panel to view
		this.add(lettersPanel, BorderLayout.CENTER);
		
		//instantiate textBox
		textBox = new JTextField("Enter Guess");
		//create TextBoxListener that performs actionPerformed() when text is entered
		textBox.addActionListener(new TextBoxListener(model, textBox, this));
		//add to gui
		add(textBox);
		
		//default settings
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
	}
	
	//populate letter boxes with color and letters
	private int index = 0;
	public void updateUI()
	{
		for(int i = 0; i < 5; i++)
		{
			letters[index].setBackground(model.getColor(i));
			letters[index].setText(model.getChar(i));
			index++;
		}
	}
	
	public static void main(String[] args) throws NoValidWordsInFileException
	{
		WordGameModel model = new WordGameModel();
		new WordGameView(model);
	}
}
