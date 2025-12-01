/*
 * This class contains functionality to create an interface to play the 
 * Fiftenn puzzle game. It contains a main function to create the interface and
 * play the game.
 * 
 * @author Daniel Kollar-Gasiewski
 */
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class FifteenPuzzle {
    
    private static JFrame board;
    private static GridBagLayout gbLayout;
    private static GridBagConstraints gbConstraints;

    private static JButton[][] buttonArray;
    private static int blank_x;
    private static int blank_y;

    private static JButton shuffleButton;
    private static JButton exitButton;

    private static boolean shuffleClicked = false;

    public static void main(String[] args) {
        // initial jpanel
        board = new JFrame("Fifteen Puzzle");
        gbLayout = new GridBagLayout();
        board.setLayout(gbLayout);

        // create initial button array
        createButtons();

        shuffleButton = new JButton("Shuffle");
        shuffleButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                shuffleClicked = true;
                performShuffle();
            }
        });

        exitButton = new JButton("Exit");
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // display array on board
        gbConstraints = new GridBagConstraints();
        createBoard(gbConstraints);

        board.setSize(400, 400);
        board.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        board.setVisible(true);
    }

    /*
     * createButtons functions creates the appropriate buttons for the games and
     * places them on the board
     */
    private static void createButtons() {
        buttonArray = new JButton[4][4];

        int buttonNumber = 0;
        for (int i = 0; i < 4; i++) {
            for (int r = 0; r < 4; r++) {
                if (i == 3 && r == 3) {
                    buttonArray[i][r] = createButton("");
                } else {
                    buttonArray[i][r] = createButton(Integer.toString(buttonNumber));
                    buttonNumber++;
                }
            }
        }
        blank_x = 3;
        blank_y = 3;
    }

    /*
     * createButton creates an indivdual button
     * 
     * @param String the number that will be displayed on the button
     * @return JButton the button that will be placed on the board
     */
    private static JButton createButton(String number) {
        JButton button = new JButton(number);
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!shuffleClicked) {
                    JOptionPane.showMessageDialog(board, "Please shuffle at least one time before starting puzzle");
                    return;
                }
                // determine which button
                String clickedButton = ((JButton) e.getSource()).getText();
                // if blank button, do nothing
                if (clickedButton.isEmpty()) {
                    return;
                }
                // find button location
                for (int i = 0; i < 4; i++) {
                    for (int r = 0; r < 4; r++) {
                        if (buttonArray[i][r].getText().equals(clickedButton)) {
                            // one of x and y diff needs to be 0 and other is 1
                            int yDiff = Math.abs(i - blank_y);
                            int xDiff = Math.abs(r - blank_x);
                            if ((yDiff == 1 && xDiff == 0) || (yDiff == 0 && xDiff == 1)) {
                                // change text on buttons;
                                String temp = buttonArray[i][r].getText();
                                buttonArray[i][r].setText("");
                                buttonArray[blank_y][blank_x].setText(temp);
                                // reset blank coordinates
                                blank_y = i;
                                blank_x = r;
                                // need to recreate jframe
                                board.revalidate();
                                board.repaint();

                                // check if game has been completed
                                if (blank_x == 3 && blank_y == 3 && checkIfSolved()) { 
                                    JOptionPane.showMessageDialog(board, "Congrats on solving the puzzle!");
                                    System.exit(0);
                                }
                            }
                            return;
                        }
                    }
                }
            }
        });
        return button;
    }

    /*
     * createBoard creates the board with the correct layout
     * 
     * @param gbc the constraints that will be used to create the board
     */
    private static void createBoard(GridBagConstraints gbc) {
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;

        for (int i = 0; i < 8; i+=2) {
            gbc.gridy = i;
            for (int r = 0; r < 8; r+=2) {
                gbc.gridx = r;
                gbc.gridwidth = 2;
                gbc.gridheight = 2;

                gbLayout.setConstraints(buttonArray[i/2][r/2], gbc);
                board.add(buttonArray[i/2][r/2]);
            }
        }

        // add shuffle and exit buttons to bottom
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.gridy = 8;
        gbc.gridx = 2;
        gbc.gridheight = 1;
        gbc.gridwidth = 2;
        gbLayout.setConstraints(shuffleButton, gbc);
        board.add(shuffleButton);

        gbc.gridy = 8;
        gbc.gridx = 4;
        gbLayout.setConstraints(exitButton, gbc);
        board.add(exitButton);

        board.repaint();
    }

    /*
     * performShuffle contains the functionality to perform the shuffle. This
     * moves the blank tile once. The user can click the shuffle button as many
     * times as they desire to increase the difficulty
     */
    private static void performShuffle() {
        // determine which way we can move
        boolean up = (blank_y > 0) ? true : false ;
        boolean down = (blank_y < 3) ? true : false;
        boolean left = (blank_x > 0) ? true : false;
        boolean right = (blank_x < 3) ? true : false;

        // randomly determine which of the ways to go
        boolean directionDetermined = false;
        int target_y = 0;
        int target_x = 0;
        while (!directionDetermined) {
            Random rand = new Random();
            int randomNum = rand.nextInt(4);
            switch (randomNum) {
                case (0):
                    if (up) {
                        target_x = blank_x;
                        target_y = blank_y - 1;
                        directionDetermined = true;
                    }
                    break;
                case (1):
                    if (down) {
                        target_x = blank_x;
                        target_y = blank_y + 1;
                        directionDetermined = true;
                    }
                    break;
                case (2):
                    if (left) {
                        target_x = blank_x - 1;
                        target_y = blank_y;
                        directionDetermined = true;
                    }
                    break;
                case (3):
                    if (right) {
                        target_x = blank_x + 1;
                        target_y = blank_y;
                        directionDetermined = true;
                    }
                    break;
            } 

        }

        // change text on buttons;
        String temp = buttonArray[target_y][target_x].getText();
        buttonArray[target_y][target_x].setText("");
        buttonArray[blank_y][blank_x].setText(temp);

        // update blank coordinates
        blank_y = target_y;
        blank_x = target_x;

        board.revalidate();
        board.repaint();
    }

    /*
     * checkIfSolved checks if the puzzle has been solved
     */
    private static boolean checkIfSolved() {
        int numCounter = 0;
        for (int i = 0; i < 4; i++) {
            for (int r = 0; r < 4; r++) {
                if (i == 3 && r == 3) {
                    return true;
                }
                if (!buttonArray[i][r].getText().equals(Integer.toString(numCounter))) {
                    return false;
                }
                numCounter++;
            }
        }
        return true;
    }
}
