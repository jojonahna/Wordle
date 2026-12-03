/**
* Lead Author(s):
* @author Jonah Wong
*
* References:
*
* https://examples.javacodegeeks.com/java-development/desktop-java/swing/jlabel/set-background-color-in-jlabel/
* 
* https://stackoverflow.com/questions/6810581/how-to-center-the-text-in-a-jlabel
*
* Version: 2026-11-15
*/
package src;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.*;

/**
 * Purpose: Letter constructor, custom graphical settings
 */

//Letter is-a JLabel
public class Letter extends JLabel
{
	
	public Letter()
	{
		//blank by default
		this.setText("");
		
		//makes bg color visible
		this.setOpaque(true);
		
		//gray bg by default
		this.setBackground(Color.GRAY);
		
		//white outline, thickness 2
		this.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
		
		//center letter inside JLabel
		this.setHorizontalAlignment(SwingConstants.CENTER);
		this.setVerticalAlignment(SwingConstants.CENTER);
		
		//set size of box
		this.setPreferredSize(new Dimension(60, 60));;
	}
}
