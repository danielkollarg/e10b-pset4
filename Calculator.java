/*
 * This class contains functionality to make a GUI for a calculator. It contains
 * a main function to setup and run the calculator interface.
 * 
 * @author Daniel Kollar-Gasiewski
 */

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class Calculator {
    private static JFrame calculator;
    private static GridBagLayout gbLayout;
    private static GridBagConstraints gbConstraints;

    private static CalcBackend calcBackend;
    private static JLabel displayLabel;
    public static void main(String[] args) {
        calculator = new JFrame("Calculator");
        gbLayout = new GridBagLayout();
        calculator.setLayout(gbLayout);
        gbConstraints = new GridBagConstraints();

        calcBackend = new CalcBackend();

        createCalculator();

        calculator.setSize(300, 400);
        calculator.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        calculator.setVisible(true);

    }

    /*
     * createCalculator creates the graphical interface for the calculator
     */
    private static void createCalculator() {
        displayLabel = new JLabel("0.0", SwingConstants.RIGHT);
        displayLabel.setOpaque(true);
        displayLabel.setBackground(Color.YELLOW);

        gbConstraints.fill = GridBagConstraints.BOTH;

        gbConstraints.weightx = 1;
        gbConstraints.weighty = 1;

        gbConstraints.gridy = 0;
        gbConstraints.gridx = 0;
        gbConstraints.gridheight = 1;
        gbConstraints.gridwidth = 4;

        gbLayout.setConstraints(displayLabel, gbConstraints);
        calculator.add(displayLabel);

        createButton('C', Color.RED, 1, 0, 1, 1);
        createButton('\u221A', Color.GREEN, 1, 1, 1, 1);
        createButton('/', Color.BLUE, 1, 2, 1, 1);
        createButton('*', Color.BLUE, 1, 3, 1, 1);
        
        createButton('7', Color.BLACK, 2, 0, 1, 1);
        createButton('8', Color.BLACK, 2, 1, 1, 1);
        createButton('9', Color.BLACK, 2, 2, 1, 1);
        createButton('-', Color.BLUE, 2, 3, 1, 1);

        createButton('4', Color.BLACK, 3, 0, 1, 1);
        createButton('5', Color.BLACK, 3, 1, 1, 1);
        createButton('6', Color.BLACK, 3, 2, 1, 1);
        createButton('+', Color.BLUE, 3, 3, 1, 1);

        createButton('1', Color.BLACK, 4, 0, 1, 1);
        createButton('2', Color.BLACK, 4, 1, 1, 1);
        createButton('3', Color.BLACK, 4, 2, 1, 1);
        createButton('=', Color.BLUE, 4, 3, 2, 1);

        createButton('0', Color.BLACK, 5, 0, 1, 2);
        createButton('.', Color.BLACK, 5, 2, 1, 1);
    }

    /*
     * createButton creates JButtons that will be placed into the calculator
     * interface.
     * 
     * @param char the character that will be displayed on the button
     * @param Color the color of the character on the button
     * @param int the integer of the x coordinate on the interface
     * @param int the integer of the y coordinate on the interface
     * @param int the height of the button
     * @param int the width of the button
     */
    private static void createButton(char c, Color color, int y, int x, int height, int width) {
        JButton button = new JButton();
        button.setText(String.valueOf(c));
        button.setForeground(color);
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calcBackend.feedChar(c);
                String displayVal = calcBackend.getDisplayVal();
                // update jlabel component
                displayLabel.setText(displayVal);
                calculator.revalidate();
                calculator.repaint();
            }
        });

        gbConstraints.gridy = y;
        gbConstraints.gridx = x;
        gbConstraints.gridheight = height;
        gbConstraints.gridwidth = width;

        gbLayout.setConstraints(button, gbConstraints);
        calculator.add(button);
    }
}
