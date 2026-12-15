/**
* Lead Author(s):
* @author Jonah Wong
*
* Version: 2026-11-07
*/
package src;


/**
 * Purpose: run game here
 */
public class Main
{
	public static void main(String[] args) throws NoValidWordsInFileException
	{
//		//testing
//		WordGameModel model = new WordGameModel();
//		new WordGameView(model);
//		model.guess("aptly");
//		model.guess("unbox");
//		model.guess("unbox");
//		model.guess("unbox");
//		model.guess("unbox");
//		model.guess("unbox");
//		
//		//out of guesses
//		model.guess("achoo");
		
		WordGameModel model = new WordGameModel();
		if(model.isInit())
		{
			new WordGameView(model);
		}
	}
}
