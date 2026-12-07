/*
 * Name: Yeabsra Gebremeskel
 * ID Number: 
 */
package code1_;

/**
 *
 * @author yeabg
 */
import java.util.Scanner;

public class Code1_
{

    enum ACTION
    {
        OKAY, DISPENSECHANGE, INSUFFICIENTCHANGE, INSUFFICIENTFUNDS, EXACTPAYMENT
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)
    {
        final int Price_Per_Pencil = 60;
        int Change_Level = 500;
        int Inventory_level = 100;
        int Change_and_Inv[] =
        {
            Change_Level, Inventory_level
        };
        int Change = 0;
        String Change_Array [] = {""};
        int Min_Inventory = 0;

        Scanner in = new Scanner(System.in);
        System.out.println("Welcome to my Pencil Machine!");
        System.out.println();

        ACTION MachineAction = ACTION.OKAY;

        int Choice = 0;
        do
        {
            Choice = PencilMenu();
            switch (Choice)
            {
                case 1:
                    //Call buyapencil
                    if (Inventory_level == 0)
                    {
                        System.out.printf("Machine is out of inventory.\n");
                    }
                    else
                    {
                        System.out.printf("How many pencils would you like to purchase? ");
                        int Amount_to_be_purchased = in.nextInt();
                        System.out.println();

                        while ((Amount_to_be_purchased <= 0) || (Amount_to_be_purchased > Inventory_level))
                        {
                            System.out.print("Cannot sell that quantity of pencils.Please reenter quantity");
                            System.out.println();
                            Amount_to_be_purchased = in.nextInt();
                            System.out.println();
                        }
                        int Total_Price = (Price_Per_Pencil * Amount_to_be_purchased);
                        String TotalPrice = displayMoney(Total_Price);
                        System.out.printf("Your total price is %s", TotalPrice);
                        System.out.println();

                        System.out.printf("Enter your payments in cents: ");
                        int Amount_Paid = in.nextInt();
                        System.out.println();
                        Change_and_Inv[0] = Change_Level;
                        //Change_and_Inv[1] = Inventory_level;
                        //When you return put the array element to the regular elements
                        // pass in Change_and_Inv
                        MachineAction = buyPencils(Amount_Paid, Total_Price, Change_and_Inv, Change_Array, Amount_to_be_purchased);
                        Change_Level = Change_and_Inv[0];
                        Inventory_level = Change_and_Inv[1];
                      
                        //use the sting change array [0] for dispensechange 
                        switch (MachineAction)
                        {
                            case DISPENSECHANGE:
                                System.out.printf("Here is your pencil and your change of %s ", Change_Array[0]);
                                System.out.println();
                                break;
                            case INSUFFICIENTCHANGE:
                                System.out.println("This pencil dispencer does not have enough change and cannot accept your payment.");
                                System.out.println();
                                break;
                            case INSUFFICIENTFUNDS:
                                System.out.println("You did not enter a sufficient payment. No pencils for you.");
                                System.out.println();
                                break;
                            case EXACTPAYMENT:
                                System.out.println("Here is your pencil! Thank you for the exact payment.");
                                System.out.println();
                                break;
                            default:
                                System.out.println("Invalid menu option");
                                System.out.println();
                                break;
                        }
                    }
                    break;
                case 2:
                    System.out.printf("The current inventory level is %d ", Inventory_level);
                    System.out.println();
                    break;
                case 3:
                    System.out.printf("The current change level is %s ", displayMoney(Change_Level));
                    System.out.println();
                    break;
                default:
                    System.out.println("");
                    break;
            }
        }
        while (Choice != 0);

        //Menu option 1
        //When menu option 1 is chosen, main() should check if the inventory level is 0 or not. See video for
        //what to display when inventory level is 0. If the inventory level is not 0, then print out how much a
        //pencil costs using the final int constant created earlier and function displayMoney(). Prompt
        //user for quantity as shown in the video. A while or do while loop should be used to verify that the
        //quantity is greater than 0 and less than the inventory level. The condition of the loop must use the
        //entered quantity to decide whether to continue or stop. Once an in range quantity is input, use the
        //pencil price and the quantity along with displayMoney() to print the total cost. Payment should be
        //stored in an integer (there should not be any decimal/floating numbers in this assignment). Call your
        //buy pencil function and pass in the necessary values.
        //If the inventory level is not 0, then print out how much a
        //pencil costs using the final int constant created earlier and function displayMoney().
    }

    static int PencilMenu()
    {
        //PencilMenu()
        //Create a function to handle the menu. Your menu should look like the menu in the video. It should print the
        //menu and handle getting the user’s input. The call to the menu function should be in a conditional loop in
        //main() so that the program will keep running until the user chooses to exit. The validation loop inside the
        //function should use the user input to determine the loop continues or ends. The Scanner used in the menu
        //function should be declared locally. A globally declared Scanner will result in a 0 for this assignment.

        Scanner in = new Scanner(System.in);

        int Choice = 0;
        do 
        {
            System.out.println("Please choose from the following options");
            System.out.println();
            System.out.println("0.No pencils for me today");
            System.out.println("1.Purchase pencil");
            System.out.println("2.Check inventory level");
            System.out.println("3.Check change level");
            
            System.out.println();
            Choice = in.nextInt();
            System.out.println();
            
            if ((Choice > 3) ||(Choice < 0 ))
            {
                System.out.println("Invalid menu option");

            }
        }
        while ((Choice > 3) ||(Choice < 0 ));
        
        System.out.printf("Choice = %d", Choice);
        System.out.println();

        return Choice;
    }

    static String displayMoney(int money)
    {
        //displayMoney()
        //Create a function to display any money amounts as a string containing $xx.yy where xx is the number of
        //dollars and yy is the number of cents. Anywhere a money amount needs to be displayed by the program, this
        //function must be called.
        String dollars = String.valueOf(money / 100);

        String cents = String.valueOf(money % 100);

        return "$" + dollars + "."
                + (cents.length() == 1 ? "0" : "") + cents;
    }

    //     buyPencils()
    //    Create a function to buy pencils. This function should do the following…
    static ACTION buyPencils(int Amount_Paid, int Total_Price, int Change_and_Inv[], String Change_Array [], int Amount_to_be_purchased )
    {
        //The variables for tracking the inventory level and change level will be declared in main()and will be passed to your function to buy pencils
        //using an integer array so that the increments/decrementsmade in your buy pencils function continue to exist outside of the function.
        //Variables in Java are passed by value so to actually change the inventory level and the change level in the function, you must add the values to
        //an integer array and pass the array rather than the individual variables.  To facilitate uniform testing for the GTAs, 
        //please initialize inventory level to 100 and change level to 500(500 cents which is $5.00 –we will not use floats to represent 
        //money –we will be using the number of cents).
        int Change_Level = Change_and_Inv[0];
        int Inventory_Level = Change_and_Inv[1];
       
        
         
        // Pass a string array for change and use diplaymoney to fix it and then pass it to main
        //a) Does not print anything or accept anything – everything is passed in/passed back
        int Change = Amount_Paid - Total_Price;
        Change_Array[0] = displayMoney(Change);

        //b) Check if exact payment was entered or not. If the payment exceeds the cost, then change must be given.
        ACTION action;
        if ((Amount_Paid > Total_Price) && (Change < Change_Level))
        {
            action = ACTION.DISPENSECHANGE;
            Change_Level = Change_Level - Change;
            Change_Level = Amount_Paid + Change_Level;
            Inventory_Level = Inventory_Level - Amount_to_be_purchased;
        }
        //c) Check if enough change is already in the machine to give back change to the user. Money from the
        //payment itself may not be used for providing change for the payment during the current transaction.
        else if (Change > Change_Level)
        {
            action = ACTION.INSUFFICIENTCHANGE;
        }
        //d) Check if insufficient payment was given
        else if (Amount_Paid < Total_Price)
        {
            action = ACTION.INSUFFICIENTFUNDS;
        }
        //e) Decrement inventory level and increment change level as needed.
        else if (Amount_Paid == Total_Price)
        {
            action = ACTION.EXACTPAYMENT;
            Change_Level = Amount_Paid + Change_Level;
            Inventory_Level = Inventory_Level - Amount_to_be_purchased;

        }
        //f) This function will have a return type of ACTION and that tells main() what action/information should
        //be printed out in main(). A switch statement should be used in main() where the switch is based
        //on the action that was returned by the buy a pencil function.
        //default - something unknown happened
        else
        {
            action = ACTION.OKAY;
        }
        
        Change_and_Inv[0] = Change_Level;
        Change_and_Inv[1] = Inventory_Level;
        //Change_Array[0] = Change;
        return action;
    }

    //f) This function will have a return type of ACTION and that tells main() what action/information should
    //be printed out in main(). A switch statement should be used in main() where the switch is based
    //on the action that was returned by the buy a pencil function.
    //DISPENSECHANGE - Pencils were sold and change was given.
    //EXACTPAYMENT - Pencils were sold and exact payment was given and no change was needed
    //INSUFFICIENTCHANGE - not enough change was available to complete the purchase
    //INSUFFICIENTFUNDS - the provided payment was insufficient (no sale took place)
    //default - something unknown happened
    //The values returned in the ACTION variable must be enumerated to make your program more readable. For
    //example, set your ACTION variable to an enumeration of OK rather than a value of 0.
}
