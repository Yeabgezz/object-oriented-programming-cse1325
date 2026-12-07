/*
 * Name: Yeabsra Gebremeskel
 * ID Number: 
 */
package code6_;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JOptionPane;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author yeabg
 */
//Class Password extends JFrame
public class Password extends JFrame
{
    //Set up a private final JPassword variable like we did in class.
    private final JPasswordField passwordField;
    //Create a variable to hold the user entered password.
    private String entered_password;
    //Create a final String variable and set it to the actual password.
    private final String password = "Yeab";
    //Create the Password class constructor
    public Password()
    {
        //Call the superclass constructor
        super("Enter the password");
        //    set the layout to FlowLayout
        setLayout(new FlowLayout());
        //    instantiate a JPasswordField
        passwordField = new JPasswordField(20);
        //    look in the Java documentation on how to set the Echo char to '
        passwordField.setEchoChar('x');
        //    add
        add(passwordField);

        //    Add event handling to Password class??
        //    Instantiate an event handler from class EventHandler
        EventHandler handler = new EventHandler();

        //    Add an ActionListener to passwordField
        passwordField.addActionListener(handler);
    }

    private class EventHandler implements ActionListener
    {
        @Override
        public void actionPerformed (ActionEvent event)
        {            
            if (event.getSource() == passwordField)
                entered_password = event.getActionCommand();
            if (entered_password.equals(password))
            {
                setVisible(false);
                GameFrame gf = new GameFrame();
                gf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                gf.setSize(460, 380);
                gf.setVisible(true);
            }
            else 
                JOptionPane.showMessageDialog(null,"Incorrect password");
        }
        
        //Instantiating GameFrame inside EventHandler
      
    }
}
