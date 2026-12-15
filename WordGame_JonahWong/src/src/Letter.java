/**
* Lead Author(s):
* @author Jonah Wong
*
* References:
* https://examples.javacodegeeks.com/java-development/desktop-java/swing/jlabel/set-background-color-in-jlabel/
* 
* https://stackoverflow.com/questions/6810581/how-to-center-the-text-in-a-jlabel
* 
* https://stackoverflow.com/questions/2715118/how-to-change-the-size-of-the-font-of-a-jlabel-to-take-the-maximum-size
*
* Version: 2026-12-14
*/
package src;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.*;
import java.awt.Font;

/**
 * Purpose: Letter JLabel constructor with custom graphical settings
 */

//Letter is-a JLabel
public class Letter extends JLabel
{
	
	public Letter()
	{	
		//blank by default
		this.setText("");
		
		//increase text size
		this.setFont(new Font("Arial", Font.BOLD, 24));
		
		//makes background color visible
		this.setOpaque(true);
		
		//gray background
		this.setBackground(Color.GRAY);
		
		//white text
		this.setForeground(Color.WHITE);
		
		//white outline, thickness 2
		this.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
		
		//center letter inside JLabel
		this.setHorizontalAlignment(SwingConstants.CENTER);
		this.setVerticalAlignment(SwingConstants.CENTER);
		
		//set size of box
		this.setPreferredSize(new Dimension(60, 60));;
	}
}
