/*
 * Name: Yeabsra Gebremeskel
 * ID Number: 
 */
package code6_;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.EventHandler;
import java.util.Random;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

/**
 *
 * @author yeabg
 */
public class GameFrame extends JFrame
{

    private final JLabel label1;
    private final JButton OKButton;
    private final JButton CancelButton;
    private final JTextField textField1;

    String CCName;

    public GameFrame()
    {
        //Call super constructor, 
        super("Guess the Character");
        
        //set the layout and 
        setLayout(new FlowLayout());
        
        //set the default close operation.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        //Use a random number to choose
        //one of your four character names. I used a switch
        //with the random number to pick 1 of my 4. For example, a random number of 2 sets
        //my CCName variable to " Wilma
        //How?
        Random random = new Random();
        int Random_item = random.nextInt(3) + 1;
  
        switch (Random_item)
        {
            case 0:
                CCName = "Phineas";
                break;
            case 1:
                CCName = "Ferb";
                break;
            case 2:
                CCName = "Perry";
                break;
            case 3:
                CCName = "Candace";
                break;
        }

        //set the icon
        Icon CC = new ImageIcon(getClass().getResource(CCName + "png"));

        //Create a new JLabel called label1 and set the text
        label1 = new JLabel("What is the name?");

        //set to horizontal and vertical position
        label1.setHorizontalTextPosition(SwingConstants.CENTER);
        label1.setVerticalTextPosition(SwingConstants.BOTTOM);
        
        //set the tool tip to be a hint
        label1.setToolTipText("This is label1");

        //add it
        add(label1);

        //Instantiate an event handler from class EventHandler
        EventHandler handler = new EventHandler();
        //Check the Java documentation on how to select All of the text in
        //the field so that you can just start typing and overwrite it without
        //having to manual select it or delete it.

        //Set an ActionListener for textField1 and add textField1 to the container.
        textField1 = new JTextField("Type your answer here: ");
        textField1.selectAll();
        textField1.addActionListener(handler);
        add(textField1);

        //Instantiate a new JButton named OKButton .
        OKButton = new JButton("Ok");

        //Set an ActionListener for OKButton and add OKButton to the container
        OKButton.addActionListener(handler);
        add(OKButton);

        //Instantiate a new JButton named Cancel Button .
        CancelButton = new JButton("Cancel");

        //Set an ActionListener for Cancel Button and add Cancel Button to the container.
        CancelButton.addActionListener(handler);
        add(CancelButton);
    }

    //private inner class EventHandler will implement interface ActionListener
    private class EventHandler implements ActionListener
    {

        @Override
        public void actionPerformed(ActionEvent event)
        {
            String Response;
            //Set up a String that will hold the response that you will show to the user
            String string = "";
            string = textField1.getText();
            //Create a boolean that will be true if the user entered guess matches the character's name 
            //initialize it to false
            boolean result = false;

            //if the character's name equals* the user entered string
            if (CCName.equalsIgnoreCase(string))
            {
                //set the response string to the guessed correctly phrase
                Response = "You won!Well Done";
                //set the boolean to true
                result = true;
            }
            else
            {
                //set the response string to the guessed incorrectly phrase
                Response = "You lost. Please try again.";
            }
            if (event.getSource() == OKButton || event.getSource() == textField1)
            {
                //display message;
                JOptionPane.showMessageDialog(null, Response);
            }
        }
    }
}
