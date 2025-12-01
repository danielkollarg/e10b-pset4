/* 
 * This class contains functionality to create an interactive email interface.
 * This class contains a main function to create the interface and run the
 * application.
 * 
 * @author Daniel Kollar-Gasiewski
 */

import java.awt.Color;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class MailLayout {

    private static GridBagLayout gbLayout;

    public static void main(String[] args) throws IOException {
        JFrame mailFrame = new JFrame("New Message");
        gbLayout = new GridBagLayout();
        mailFrame.setLayout(gbLayout);       
        
        GridBagConstraints gbc = new GridBagConstraints();
    
        // create the buttons and text fields to be shown on the interface
        JButton sendButton = new JButton();
        sendButton.setText("Send");
        JLabel toLabel = new JLabel("To:", SwingConstants.LEFT);
        JTextField toText = new JTextField();
        toText.setBackground(Color.WHITE);

        JLabel ccLabel = new JLabel("Cc:");
        JTextField ccText = new JTextField();

        JLabel bccLabel = new JLabel("Bcc:");
        JTextField bccText = new JTextField();

        JLabel subjectLabel = new JLabel("Subject:");
        JTextField subjectText = new JTextField();

        JLabel fromLabel = new JLabel("From:");
        String[] emails = {"Daniel Kollar-Gasiewski <danielkollarg@gmail.com>", 
                            "Barrack Obama <bobama@whitehouse.com>",
                            "Barry Bonds <barrythegoat@giants.com>"};
        JComboBox<String> emailOptionPane = new JComboBox<>(emails);

        // create the text area for the user to input the email contents
        JTextArea textArea = new JTextArea(8, 40);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(textArea);

        // add left column components
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        toLabel.setHorizontalAlignment(SwingConstants.LEFT);
        addRow(mailFrame, sendButton, gbc, 0, 0, 1, 1);
        addRow(mailFrame, toLabel, gbc, 1, 0, 1, 1);
        addRow(mailFrame, ccLabel, gbc, 2, 0, 1, 1);
        addRow(mailFrame, bccLabel, gbc, 3, 0, 1, 1);
        addRow(mailFrame, subjectLabel, gbc, 4, 0, 1, 1);
        addRow(mailFrame, fromLabel, gbc, 5, 0, 1, 1);

        // add right column components
        gbc.weightx = 1;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        addRow(mailFrame, new JLabel(), gbc, 0, 1, 1, 1);
        addRow(mailFrame, toText, gbc, 1, 1, 1, 1);
        addRow(mailFrame, ccText, gbc, 2, 1, 1, 1);
        addRow(mailFrame, bccText, gbc, 3, 1, 1, 1);
        addRow(mailFrame, subjectText, gbc, 4, 1, 1, 1);
        addRow(mailFrame, emailOptionPane, gbc, 5, 1, 1, 1);
        
        // add bottom component
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        addRow(mailFrame, scrollPane, gbc, 6, 0, 2, 1);

        mailFrame.setSize(400, 350);
        mailFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mailFrame.setVisible(true);

        // add the listener to the send button
        sendButton.addActionListener(new ActionListener() {
            FileWriter fileWriter = new FileWriter("outbox.txt");
            
            public void actionPerformed (ActionEvent e) {
                // output contents of text area to outbox.txt
                PrintWriter writer = new PrintWriter(fileWriter);
                writer.print(textArea.getText());
                writer.close();
                textArea.setText(null);
                
                // clear fields contents and reset title
                toText.setText(null);
                ccText.setText(null);
                bccText.setText(null);
                subjectText.setText(null);
                mailFrame.setTitle("New Message");
            }
        });

        // add the listener on the subject text field
        subjectText.addFocusListener(new FocusAdapter() {
            public void focusLost (FocusEvent e) {
                if (subjectText.getText().isBlank()) {
                    mailFrame.setTitle("New Message");
                } else {
                    mailFrame.setTitle(subjectText.getText());
                }
            }
        });
    }

    /*
     * addRow adds component to the interface
     * 
     * @param JFrame the panel in which the component will be added to
     * @param Component the component that will be added to the panel
     * @param GridBagConstraints the layout constraints that will be used
     * @param integer the row that the component will be added to
     * @param integer the column that the component will be added to
     * @param integer the width of the component
     * @param integer the height of the component
     */
    private static void addRow(JFrame jPanel, Component component, 
        GridBagConstraints constraints, int row, int column, int width, int height) {

            constraints.gridx = column;
            constraints.gridy = row;

            constraints.gridwidth = width;
            constraints.gridheight = height;

            gbLayout.setConstraints(component, constraints);
            jPanel.add(component);
    }
}
