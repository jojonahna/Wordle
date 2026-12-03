/**
* Lead Author(s):
* @author Jonah Wong
* @author Jake Cheung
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
* Version: 2026-11-07
*/
package src;

import java.awt.Color;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * Purpose: 
 */
public class WordGameModel
{
	//WordGameModel has-a wordToGuess
	private String answer = "";
	//WordGameModel has-a wordsFile
	private final String wordsFile = "valid-wordle-words.txt";
	//WordsGameModel has-a wordsArrayList
	private ArrayList<String> wordsArrayList = new ArrayList<String>();;
	//WordsGameModel has-a number of tries
	private int tries = 6;
	//WordsGameModel has-a gameOverFlag
	private boolean playerWon = false;
	//WordsGameModel has-many (5) colors
	private Color[] colors = new Color[5];
	//WordsGameModel has-many (5) guesschars
	private char[] publicGuessChars = new char[5];
	
	//constructor
	public WordGameModel() throws NoValidWordsInFileException
	{
		//this method must run or the game won't work
		pickWordToGuess();
	}
	
	/**
	 * 
	 * Purpose: adds ALL 5-letter words (real or not) from wordsFile to the ArrayList
	 * a random word from the ArrayList gets stored in answer
	 * FileNotFoundExceptions are caught
	 * TODO: add more functionality to the catch block
	 * TODO: replace exception with GUI
	 * @throws NoValidWordsInFileException 
	 */
	public void pickWordToGuess() throws NoValidWordsInFileException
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
				String word = myFileScanner.next();
				//length check words on the list
				if(word.length() == 5)
				{
					wordsArrayList.add(index, word);
				}
			}
			
			//TODO throw an exception or something
			if(wordsArrayList.isEmpty())
			{
				throw new NoValidWordsInFileException();
			}
			
			Random random = new Random();
			//get random int within wordsArrayList's bounds
			int randomInt = random.nextInt(wordsArrayList.size());
			
			//assign random word from wordsArrayList to wordToGuess
			answer = wordsArrayList.get(randomInt);
			
			//TEST
			//answer = "achoo";
			
			//debug
			System.out.println("The answer is: " + answer);
		}
		catch(FileNotFoundException e)
		{
			System.err.println("File not found: " + e);
			return;
		}
		finally
		{
			if(myFileScanner != null)
			{
				myFileScanner.close();
			}
		}
	}
	
	public boolean guess(String guess)
	{
		//this is fine for now
		if(playerWon == true)
		{
			System.out.println("You won already");
			return false;
		}
		//format guess first to pass contains check
		guess = guess.toLowerCase();
		
		if(tries <= 0)
		{
			System.out.println("You are out of guesses");
			return false;
		}
		
		tries--;
		
		//store guess string as chars
		char[] guessChars;
		guessChars = guess.toCharArray();
		
		//guessed word must be in "valid-wordle-words.txt"
		if(!wordsArrayList.contains(guess))
		{
			System.out.println(guess + " is not a valid guess");
			return false;
		}
		//store answer string as chars
		char[] answerChars;
		answerChars = answer.toCharArray();
		
		//CHECKS
		for(int i = 0; i < guessChars.length; i++)
		{
			//GREEN
			if(guessChars[i] == answerChars[i])
			{
				//System.out.println(guessChars[i] + " is green at " + (i+1) + " spot");
				updateColor(i, guessChars[i], Color.GREEN);
			}
			//YELLOW
			else if(contains(answerChars, guessChars[i]))
			{
				//System.out.println(guessChars[i] + " is somewhere...");
				updateColor(i, guessChars[i], Color.YELLOW);
			}
			//RED
			else
			{
				//System.out.println(guessChars[i] + " is not in the word");
				updateColor(i, guessChars[i], Color.GRAY);
			}
		}
		//GREEN BEAN
		if(guess.equalsIgnoreCase(answer))
		{
			System.out.println("YOU'RE WINNER");
			playerWon = true;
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
	
	public void updateColor(int uiIndexPosition, char letter, Color color)
	{
		colors[uiIndexPosition] = color;
		publicGuessChars[uiIndexPosition] = letter;
	}
	
	public Color getColor(int index)
	{
		return colors[index];
	}
	
	public String getChar(int index)
	{
		return Character.toString(publicGuessChars[index]);
	}
	
	public int getTries()
	{
		return tries;
	}
}