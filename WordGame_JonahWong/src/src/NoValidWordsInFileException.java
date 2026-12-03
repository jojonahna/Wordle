/**
* Lead Author(s):
* @author Jonah Wong
*
* Version: 2026-12-02
*/
package src;

/**
 * Purpose: 
 */

//NoValidWordsInFileException is-an Exception
public class NoValidWordsInFileException extends Exception
{
	public NoValidWordsInFileException()
	{
		super("The words text file is either empty or has no 5-letter words.");		
	}
}
