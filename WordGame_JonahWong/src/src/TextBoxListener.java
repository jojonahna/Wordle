/**
* Lead Author(s):
* @author Jonah Wong
*
* References:
*
* Version: 2026-11-18
*/
package src;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JTextField;

/**
 * Purpose: listens for text box input and runs model.guess(enter guess here!)
 */
//TextBoxListener is-a ActionListener
public class TextBoxListener implements ActionListener
{
	//TextBoxListnener has-a model
	private WordGameModel model;
	//TextBoxListener has-a textBox
	private JTextField textBox;
	//TextBoxListener has-a view
	WordGameView view;
	
	//constructor to get references
	public TextBoxListener(WordGameModel newModel, JTextField newTextBox, WordGameView newView)
	{
		this.model = newModel;
		this.textBox = newTextBox;
		this.view = newView;
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		String guessInput = textBox.getText();
		//only updateUI if guessInput is valid (guess() returns true in model)
		if(model.guess(guessInput))
		{
			view.updateUI();
		}
		//clear text field after enter
		textBox.setText("");
	}
}