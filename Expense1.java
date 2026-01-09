public class Expense1{  //Define a new class Expense1

// This is called encapsulation — one of the main principles of Object-Oriented Programming (OOP).

// You hide the data inside the class so it cannot be directly accessed or modified from outside.

// It protects your data from being changed accidentally or incorrectly.
        private String category;
        private double amount;
        private String date;


        public Expense1(String category, double amount, String date){
                this.category = category;
                this.amount = amount;
                this.date = date;
        }
        
        //These are public methods to safely access the private variables.
        //If later you want to add validation or logic, you can add it here easily.
        public String getCategory() {
                 return category;
        }
         public double getAmount() {
                 return amount;
        }
        public String getDate() {
                 return date;
        }
        
        //Getter methods to access private variables from other classes


// @Override is optional but:
// It helps the compiler check that you're correctly overriding a method from a parent class (in this case, Object).

// If you misspell toString (like toStrng), @Override will give an error so you can fix it.

        @Override //When you print the Expense object ,this is shown "01-05-2025- Food: 1500"
        public String toString(){
                return date + " - " + category + " - " + amount;
        }


}


// If you don't override toString(), it prints something like:

// Expense1@1b6d3586
// With @Override:
// It prints what you want:
// 01-05-2025 - Food - 1500.0