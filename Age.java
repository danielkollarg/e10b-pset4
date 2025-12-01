/*
 * This class displays an option pane for the user to input their age and it
 * displays a message based on the input. The functionality is run through the
 * main function.
 * 
 * @author Daniel Kollar-Gasiewski
 */

import javax.swing.JOptionPane;

public class Age {
    public static void main(String[] args) {
        String ageString = JOptionPane.showInputDialog(null, "What's your age, cowbow?");
        int age = Integer.parseInt(ageString);
        if (age < 40) {
            JOptionPane.showMessageDialog(null, "You are young!");
        } else {
            JOptionPane.showMessageDialog(null, "Wow you are ancient!");
        }
    }
}
