import javax.swing.*; //GUI components like JFrame,JTextField
import java.awt.*;  //Layouts like BorderLayot,GridLayout
import java.awt.event.*; //Action listners
import java.util.ArrayList;//Dynamic array to store expenses

public class ExpenseTracker extends JFrame {  //Declares a class ExpenseTracker that extends JFrame (the main window class in Swing)
       private JTextField categoryField, amountField, dateField; //Text fields for user to input category, amount, and date
       private DefaultListModel<String> listModel; //stores the string version of each expenses
       private JList<String> expenseList;

       private ArrayList<Expense1> expenses; // A list to store Expense objects for further logic or file-saving

       public ExpenseTracker(){ //Constructor to initialize the GUI components
        
          setTitle("Expense Tracker");//Sets window title, size, close behavior, and layout manager (BorderLayout divides window into top, center, etc.)
          setSize(400, 500);
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          setLayout(new BorderLayout());

          expenses = new ArrayList<>();//Initializes the expenses list.

          JPanel inputPanel = new JPanel(new GridLayout(4, 2)); //Creates a panel to hold input fields in a grid (4 rows × 2 columns).

          inputPanel.add((new JLabel("Category: "))); //Adds label and text field for category.
          categoryField = new JTextField();
          inputPanel.add(categoryField);

          inputPanel.add(new JLabel("Amount:"));//Adds label and field for amount.
          amountField = new JTextField();
          inputPanel.add(amountField);

          inputPanel.add(new JLabel("Date (dd-mm-yyyy):"));//Adds label and field for date.
          dateField = new JTextField();
          inputPanel.add(dateField);

          JButton addButton = new JButton("Add Expense");//Button to add expense.
           inputPanel.add(addButton);

           JButton clearButton = new JButton("Clear");//Button to clear input fields.
           inputPanel.add(clearButton);


           add(inputPanel, BorderLayout.NORTH);//Adds the input panel to the top (North) of the main layout.


           //List Panel
           //Initializes the list model and list view.

           // Adds the list in the center of the window inside a scroll pane so it’s scrollable.


           listModel = new DefaultListModel<>(); // Initializes the list model to store expense strings.
           expenseList = new JList<>(listModel);  // Creates the list using the model.
           add(new JScrollPane(expenseList), BorderLayout.CENTER);// Puts the list inside a scrollable view and places it in the center.

           // Add Button Action
           addButton.addActionListener(e -> addExpense());  //When "Add Expense" is clicked, it calls the addExpense() method.
           clearButton.addActionListener(e -> clearFields());// When "Clear" is clicked, it calls the clearFields() method.

        }

        private void addExpense(){  //This method is called when user clicks "Add Expense".
           
        //Gets text entered in the category and date fields.
            String category = categoryField.getText();
            String date = dateField.getText();

            //Converts the amount input (string) into a number.

             // If invalid (like "abc"), it shows a popup and exits the method.

            double amount;
               try {
                    amount = Double.parseDouble(amountField.getText());

                     } catch (NumberFormatException ex) {

                // TODO: handle exception
                       JOptionPane.showMessageDialog(this, "Invalid amount");
                       return;

                    }

                    Expense1 expense = new Expense1(category, amount, date); // ✅ use Expense1 // Creates a new Expense1 object using constructor.

                    expenses.add(expense); // ✅ add to the ArrayList  //Adds the object to the list for storing all expenses
                    listModel.addElement(expense.toString()); // ✅ show in the list // Converts the expense to a string (using toString() method in Expense1) and adds it to the display list.
                    clearFields(); // Clears all input fields for new entry.


            
            }
            //Clears all the input boxes.
            private void clearFields(){
                categoryField.setText("");
                dateField.setText("");
                amountField.setText("");
            }
            
              //Tells Java to start the GUI on the Event Dispatch Thread.

              //Creates a new ExpenseTracker object and shows the window.
            public static void main(String[] args) {
                  SwingUtilities.invokeLater(() -> {
                    new ExpenseTracker().setVisible(true);
                });
        }





    }




    
