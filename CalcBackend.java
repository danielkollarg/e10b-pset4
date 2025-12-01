/*
 * This class contains functionality to properly execute the backend of a
 * calculator. The function has functions to take in a character and perform the
 * necessary operation, and a function to get the correct value to display.
 * 
 * The following operations are linked to these characters:
 *       Operation        char passed to feedChar()
 *       ---------        -------------------------
 *       Clear            'C',
 *       Square Root      '\u221A',
 *       Multiplication   '*',
 *       Division         '/',
 *       Addition         '+',
 *       Subtraction      '-';
 * 
 * Extra credit option #7 is completed
 * 
 * @author Daniel Kollar-Gasiewski
 */

public class CalcBackend {
    // Variables defining calculator's internal state
    // Always contains double value matching GUI's display
    double displayVal; 

    private boolean constructingNumberLeftOfDecimal;
    private boolean constructingNumberRightOfDecimal;
    private boolean decimalReceived;
    private double currentTotal;
    
    private boolean firstOperatorReceived;
    char firstOperator;

    private boolean newOperation;

    enum ButtonCategory {DIGIT, DECIMAL, EQUALS, BINARY, UNARY};

    // Zero-arg constructor initializes calculator's state
    public CalcBackend() {
        displayVal = 0.0;
        currentTotal = 0.0;
        constructingNumberLeftOfDecimal = true;
        constructingNumberRightOfDecimal = false;
        firstOperatorReceived = false;
        firstOperator = ' ';
    }

    /*
     * feedChar is called by GUI to tell CalcBackend that a particular button
     * was clicked.
     * 
     * @param char represents the character that was inputted into the calculator
     */
    public void feedChar(char c) {
        // clear button
        if (c == 'C') {
            clearButton();
            return;
        }

        // determine which type of button was entered and determine what to do
        ButtonCategory inputtedButtonCategory = determineButtonCategory(c);
        switch (inputtedButtonCategory) {
            case DIGIT:
                if (constructingNumberLeftOfDecimal) {
                    constructingNumberLeftOfDecimal_Digit(c);
                } else if (constructingNumberRightOfDecimal) {
                    constructingNumberRightOfDecimal_Digit(c);
                } else if (firstOperatorReceived) {
                    firstOperatorReceived_Digit(c);
                }
                break;
            case DECIMAL:
                if (constructingNumberLeftOfDecimal) {
                    constructingNumberLeftOfDecimal_Decimal();
                } else if (constructingNumberRightOfDecimal) {
                    constructingNumberRightOfDecimal_Decimal();
                } else if (firstOperatorReceived) {
                    firstOperatorReceived_Decimal();
                }
                break;
            case BINARY:
                if (constructingNumberLeftOfDecimal) {
                    constructingNumberLeftOfDecimal_Binary(c);
                } else if (constructingNumberRightOfDecimal) {
                    constructingNumberRightOfDecimal_Binary(c);
                } else if (firstOperatorReceived) {
                    firstOperatorReceived_Binary(c);
                }
                break;
            case UNARY:
                if (constructingNumberLeftOfDecimal) {
                    constructingNumberLeftOfDecimal_Unary();
                } else if (constructingNumberRightOfDecimal) {
                    constructingNumberRightOfDecimal_Unary();
                } else if (firstOperatorReceived) {
                    firstOperatorReceived_Unary();
                }
                break;
            case EQUALS:
                if (constructingNumberLeftOfDecimal) {
                    constructingNumberLeftOfDecimal_Equals();
                } else if (constructingNumberRightOfDecimal) {
                    constructingNumberRightOfDecimal_Equals();
                }
                break;
            default:
                break;
            }
    }

    /*
     * getDisplayVal is called by GUI right after GUI called feedChar, to get
     * the String that the GUI should display.
     */
    public String getDisplayVal() {
        String displayString = "" + this.displayVal;
        return displayString;
    }

    /*
     * constructingNumberLeftOfDecimal_Digit is called when a digit is inputted
     * while a number is being constructed
     * 
     * @param char the character representing the digit
     */
    private void constructingNumberLeftOfDecimal_Digit(char c) {
        // check if new operation to reset display val
        if (newOperation) {
            displayVal = 0.0;
            newOperation = false;
        }
        // transform to int
        int displayInt = (int) displayVal;
        String displayString = Integer.toString(displayInt) + c;
        displayVal = Double.parseDouble(displayString);
    }

    /*
     * constructingNumberLeftOfDecimal_Decimal is called when a decimal is 
     * inputted while a number is being constructed
     * 
     */
    private void constructingNumberLeftOfDecimal_Decimal() {
        constructingNumberLeftOfDecimal = false;
        constructingNumberRightOfDecimal = true;
    }

    /*
     * constructingNumberLeftOfDecimal_Equals is called when an eqauls operator
     * is inputted while a number is being constructed
     * 
     */
    private void constructingNumberLeftOfDecimal_Equals() {
        if (firstOperator == ' ') {
            currentTotal = displayVal;
        } else {
            switch (firstOperator) {
                case '+':
                    currentTotal += displayVal;
                    break;
                case '-':
                    currentTotal -= displayVal;
                    break;
                case '/':
                    currentTotal /= displayVal;
                    break;
                case '*':
                    currentTotal *= displayVal;
                    break;
            }
        }        
        displayVal = currentTotal;
        currentTotal = 0.0;
        firstOperator = ' ';
        constructingNumberLeftOfDecimal = true;
        newOperation = true;
        decimalReceived = false;
    }

    /*
     * constructingNumberLeftOfDecimal_Binary is called when a binary operator
     * is inputted while constructing a number
     * 
     * @param char the character representing the binary operator
     */
    private void constructingNumberLeftOfDecimal_Binary(char c) {
        constructingNumberLeftOfDecimal = false;
        if (firstOperator == ' ') {
            currentTotal = displayVal;
        } else {
            switch (firstOperator) {
                case '+':
                    currentTotal += displayVal;
                    displayVal = currentTotal;
                    break;
                case '-':
                    currentTotal -= displayVal;
                    displayVal = currentTotal;
                    break;
                case '/':
                    currentTotal /= displayVal;
                    displayVal = currentTotal;
                    break;
                case '*':
                    currentTotal *= displayVal;
                    displayVal = currentTotal;
                    break;
            }
        }
        firstOperator = c;
        firstOperatorReceived = true;
    }

    /*
     * constructingNumberLeftOfDecimal_Unary is called when a unary operator is
     * inputted when constructing a number
     */
    private void constructingNumberLeftOfDecimal_Unary() {
        displayVal = Math.sqrt(displayVal);
        newOperation = true;
    }

    /*
     * constructingNumberRightOfDecimal_Digit is called when a digit is inputted
     * when constructing a decimal number
     * 
     * @param char the character representing the digit
     */
    private void constructingNumberRightOfDecimal_Digit(char c) {
        // check if new operation to reset display val
        if (newOperation) {
            displayVal = 0.0;
            newOperation = false;
        }
        // transform to string and split on decimal
        String displayString = "" + this.displayVal;
        String[] splitString = displayString.split("\\.");
        if (decimalReceived) {
            splitString[1] += c;
        } else {
            splitString[1] = Character.toString(c);
            decimalReceived = true;
        }
        displayVal = Double.parseDouble(splitString[0] + "." + splitString[1]);
    }

    /*
     * constructingNumberRightOfDecimal_Decimal is called when a decimal is
     * inputted while constructing a decimal number
     */
    private void constructingNumberRightOfDecimal_Decimal() {
        return;
    }

    /*
     * constructingNumberRightOfDecimal_Equals is called when an equals operator
     * is inputted while constructing a decimal number
     */
    private void constructingNumberRightOfDecimal_Equals() {
        if (firstOperator == ' ') {
            currentTotal = displayVal;
        } else {
            switch (firstOperator) {
                case '+':
                    currentTotal += displayVal;
                    break;
                case '-':
                    currentTotal -= displayVal;
                    break;
                case '/':
                    currentTotal /= displayVal;
                    break;
                case '*':
                    currentTotal *= displayVal;
                    break;
            }
        }
        displayVal = currentTotal;
        currentTotal = 0.0;
        firstOperator = ' ';
        constructingNumberLeftOfDecimal = true;
        constructingNumberRightOfDecimal = false;
        newOperation = true;
        decimalReceived = false;
    }

    /*
     * constructingNumberRightOfDecimal_Binary is called when a binary operator
     * is inputted while constructing a decimal number
     * 
     * @param char the character representing the binary operator
     */
    private void constructingNumberRightOfDecimal_Binary(char c) {
        constructingNumberRightOfDecimal = false;
        if (firstOperator == ' ') {
            currentTotal = displayVal;
        } else {
            switch (firstOperator) {
                case '+':
                    currentTotal += displayVal;
                    displayVal = currentTotal;
                    break;
                case '-':
                    currentTotal -= displayVal;
                    displayVal = currentTotal;
                    break;
                case '/':
                    currentTotal /= displayVal;
                    displayVal = currentTotal;
                    break;
                case '*':
                    currentTotal *= displayVal;
                    displayVal = currentTotal;
                    break;
            }
        }
        firstOperator = c;
        firstOperatorReceived = true;
    }

    /*
     * constructingNumberRightOfDecimal_Unary is called when a unary operator 
     * is inputted while constructing a decimal number
     */
    private void constructingNumberRightOfDecimal_Unary() {
        displayVal = Math.sqrt(displayVal);
        newOperation = true;
    }

    /*
     * firstOperatorReceived_Digit is called when a digit is inputted after an
     * operator is received
     * 
     * @param char the character representing the digit
     */
    private void firstOperatorReceived_Digit(char c) {
        // constructing new number
        displayVal = 0.0;
        decimalReceived = false;
        constructingNumberLeftOfDecimal = true;
        constructingNumberLeftOfDecimal_Digit(c);
    }

    /*
     * firstOperatorReceived_Decimal is called when a decimal is inputted after
     * an operator is received
     */
    private void firstOperatorReceived_Decimal() {
        displayVal = 0.0;
        decimalReceived = false;
        constructingNumberLeftOfDecimal = false;
        constructingNumberRightOfDecimal = true;
    }

    /*
     * firstOperatorReceived_Binary is called when a binary operator is
     * received after an operator is received
     * 
     * @param c the character representing the binary operator
     */
    private void firstOperatorReceived_Binary(char c) {
        firstOperator = c;
    }

    /*
     * firstOperatorReceived_Unary is called when an unary operator is received
     * after an operator is received
     */
    private void firstOperatorReceived_Unary() {
        displayVal = Math.sqrt(displayVal);
        constructingNumberLeftOfDecimal = true;
    }

    /*
     * clearButton is called when the clear character is received
     */
    private void clearButton() {
        displayVal = 0.0;
        currentTotal = 0.0;
        constructingNumberLeftOfDecimal = true;
        constructingNumberRightOfDecimal = false;
        firstOperatorReceived = false;
        firstOperator = ' ';
    }

    /*
     * determineButtonCategory is called to determine which category the
     * character fits into
     * 
     * @param char the character representing the inputted command
     * @return ButtonCategory the category that the inputted command fits in
     */
    private static ButtonCategory determineButtonCategory(char c) {
        if (c == '.') {
            return ButtonCategory.DECIMAL;
        }
        if (c == '=') {
            return ButtonCategory.EQUALS;
        }
        if (c == '\u221A') {
            return ButtonCategory.UNARY;
        }
        if (c == '+' || c == '-' || c == '/' || c == '*') {
            return ButtonCategory.BINARY;
        }
        return ButtonCategory.DIGIT;
    }
}
