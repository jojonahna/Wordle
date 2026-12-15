/**
* Lead Author(s):
* @author Jonah Wong
* @author Jake Cheung (friend helped with bugs)
*
* Other Contributors:
*
* References:
* Morelli, R., & Walde, R. (2016).
* Java, Java, Java: Object-Oriented Problem Solving
* https://open.umn.edu/opentextbooks/textbooks/java-java-java-object-oriented-problem-solving
*
* word list
* https://gist.github.com/dracos/dd0668f281e685bad51479e5acaadb93
*
* Version: 2026-12-14
*/
package src;

import java.awt.Color;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 * Purpose: game logic
 */
public class WordGameModel
{
	private boolean init = false;
	//WordGameModel has-a wordToGuess
	private String answer = "";
	//WordGameModel has-a wordsFile
	private final String wordsFile = "valid-wordle-words.txt";
	//WordsGameModel has-a wordsArrayList
	private ArrayList<String> wordsArrayList = new ArrayList<String>();;
	//WordsGameModel has-a number of tries
	private int tries = 6;
	//WordsGameModel has-a gameState
	//0 = playing, 1 = won, 2 = lose
	private int gameState = 0;
	
	//WordGameModel has-many (5) colors for each guess
	private Color[] colors = new Color[5];
	//WordGameModel has-many (5) guesschars for each guess
	private char[] publicGuessChars = new char[5];
	
	//constructor
	public WordGameModel()
	{
		//this method must run first or the game won't work
		if(pickWordToGuess())
		{
			return;
		}
	}
	
	/**
	 * Purpose: adds ALL 5-letter words (real or not) from wordsFile to the ArrayList
	 * a random word from the ArrayList gets stored in answer
	 * FileNotFoundExceptions are caught
	 */
	public boolean pickWordToGuess()
	{
		//initialize File
		File file = new File(wordsFile);
		//initialize Scanner to null
		Scanner myFileScanner = null;
		
		try
		{
			//assign file to scanner
			myFileScanner = new Scanner(file);
			//add word to array list while scanner has next
			for(int index = 0; myFileScanner.hasNext(); index++)
			{
				//MUST use string variable here or causes errors
				//toLowerCase catches any capitalization
				String word = myFileScanner.next().toLowerCase();
				//length check words on the list
				if(word.length() == 5)
				{
					wordsArrayList.add(index, word);
				}
			}
			
			//TODO throw an exception or something
			if(wordsArrayList.isEmpty())
			{
				JOptionPane.showMessageDialog(null, "Error: No 5-letter words found in valid-wordle-words.txt.");
				return false;
			}
			
			Random random = new Random();
			//get random int within wordsArrayList's bounds
			int randomInt = random.nextInt(wordsArrayList.size());
			
			//assign random word from wordsArrayList to wordToGuess
			answer = wordsArrayList.get(randomInt);
			
			//debug
			System.out.println("The answer is: " + answer);
			
			init = true;
			return true;
		}
		catch(FileNotFoundException e)
		{
			System.err.println("File not found: " + e);
			JOptionPane.showMessageDialog(null, "File Not Found: Did you delete valid-wordle-words.txt or change its name?");
			
			return false;
		}
		finally
		{
			if(myFileScanner != null)
			{
				myFileScanner.close();
			}
		}
	}
	
	/**
	 * Purpose: convert guess and answer strings to chars and compare at each index
	 * @param guess
	 * @return true if guess is valid, false if guess is not valid
	 */
	public boolean guess(String guess)
	{
		//this is fine for now
		if(gameState != 0)
		{
			System.out.println("game is already over");
			return false;
		}
		//contents of the ArrayList were made lowercase, so guess must match
		guess = guess.toLowerCase();
		
		//store guess string as chars
		char[] guessChars = guess.toCharArray();
		
		//guessed word must be in "valid-wordle-words.txt"
		if(!wordsArrayList.contains(guess))
		{
			System.out.println(guess + " is not a valid guess");
			return false;
		}
		
		//store answer string as chars
		char[] answerChars = answer.toCharArray();
		
		//CHECKS
		for(int i = 0; i < guessChars.length; i++)
		{
			//GREEN
			if(guessChars[i] == answerChars[i])
			{
				//System.out.println(guessChars[i] + " is green at " + (i+1) + " spot");
				setLetterAndColorAtIndex(guessChars[i], new Color(0 , 180, 0), i);
			}
			//YELLOW
			else if(contains(answerChars, guessChars[i]))
			{
				//System.out.println(guessChars[i] + " is somewhere...");
				setLetterAndColorAtIndex(guessChars[i], new Color(255, 204, 0), i);
			}
			//RED
			else
			{
				//System.out.println(guessChars[i] + " is not in the word");
				setLetterAndColorAtIndex(guessChars[i], Color.GRAY, i);
			}
		}
		
		tries--;
		
		//win
		if(guess.equalsIgnoreCase(answer))
		{
			gameState = 1;
		}
		else if(tries <= 0)
		{
			gameState = 2;
		}
		
		return true;
	}
	
	//helper method
	public boolean contains(char[] charArray, char letter)
	{
		for(int index = 0; index < charArray.length; index++)
		{
			if(charArray[index] == letter)
				return true;
		}
		return false;
	}
	
	public void setLetterAndColorAtIndex(char letter, Color color, int uiIndexPosition)
	{
		colors[uiIndexPosition] = color;
		publicGuessChars[uiIndexPosition] = letter;
	}
	
	//used in updateUI in view
	public Color getColor(int index)
	{
		return colors[index];
	}
	
	//used in updateUI in view
	public String getChar(int index)
	{
		return Character.toString(publicGuessChars[index]);
	}
	
	public boolean isInit()
	{
		return init;
	}
	
	public int getGameState()
	{
		return gameState;
	}
	
	public int getTries()
	{
		return tries;
	}
	
	public String getAnswer()
	{
		return answer;
	}
}