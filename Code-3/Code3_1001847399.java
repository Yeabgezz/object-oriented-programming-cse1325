/*
 * Name: Yeabsra Gebremeskel
 * ID Number: 
 */
package code3_;

import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author yeabg
 */
public class Code3_
{

    public static void main(String[] args) throws FileNotFoundException
    {
        Scanner in = new Scanner(System.in);

        CokeMachine MyCokeMachine = new CokeMachine("CSE 1325 Coke Machine", 50, 500, 100);
        
       

        CokeMachine.ACTION MachineAction = CokeMachine.ACTION.OKAY;       
        int Choice = 0;
        do
        {
            Choice = CokeMenu();
            switch (Choice)
            {
                case 0:
                    if (MyCokeMachine.getNumberOfCokesSold() == 0)
                    {                    
                        System.out.printf("\nAre you sure you aren't really TRISTY and need a Coke? \n");
                    }
                    else 
                    {
                        System.out.printf("\nBye - enjoy your Coke\n");
                    }
                    break;
                case 1:
                    System.out.printf("A coke costs %s\n",displayMoney(MyCokeMachine.getCokePrice()));
                    System.out.printf("Insert payment ");
                    int Amount_Paid = in.nextInt();
                    System.out.println();
                    
                    MachineAction = MyCokeMachine.buyACoke(Amount_Paid);
                        
                    switch (MachineAction)
                    {
                        case DISPENSECHANGE:
                            System.out.printf("\nHere is your Coke and your change of %s \n", displayMoney(MyCokeMachine.getChangeDispensed()));
                            System.out.println();
                            break; 
                        case INSUFFICIENTCHANGE:
                            System.out.println("\ndoes not have enough change and cannot accept your payment.\n");
                            System.out.println();
                            break;
                        case INSUFFICIENTFUNDS:
                            System.out.println("\nInsufficient payment...returning your payment.\n");
                            System.out.println();
                            break;
                        case EXACTPAYMENT:
                            System.out.printf("\nThank you for the exact payment.\nHere is your coke!\n");
                            System.out.println();
                            break;
                        case NOSALES:
                            System.out.printf("\nUnable to sell a Coke - call 1800WEDONTCARE to register a complaint...returning your payment\n");
                            System.out.println();
                            break;
                        default:
                            System.out.println("\nInvalid menu option\n");
                            System.out.println();
                            break;
                    }
                    break;
                case 2:
                    //add inventory
                    System.out.printf("\nHow much product are you adding to the machine?  ");
                    int Amount_added = in.nextInt();
                    boolean Value = MyCokeMachine.incrementInventoryLevel(Amount_added);
                    
                    if (Value == true)
                    {
                        System.out.printf("\nYour machine has been restocked\n");
                        System.out.printf("\nYour inventory level is %d\n",MyCokeMachine.getInventoryLevel());
                    }
                    else
                    {
                        System.out.printf("You have exccedded your machine's max capacity - noinventory was added\n");
                        System.out.printf("Your inventory level is %d\n",MyCokeMachine.getInventoryLevel());
                    }
                    break;
                case 3:
                   // add change
                    System.out.printf("How much change are you adding to the machine?  ");
                    Amount_added = in.nextInt();
                    Value = MyCokeMachine.incrementChangeLevel(Amount_added);
                    
                    if (Value == true )
                    {
                        System.out.printf("Your change level has been updated \n");
                        System.out.printf("Your change level is %s with a max capacity of %s\n",displayMoney(MyCokeMachine.getChangeLevel()),displayMoney(MyCokeMachine.getMaxChangeCapacity()));
                    }
                    else
                    {
                        System.out.printf("You have exccedded your machine's max change capacity - no change was added the\n");
                        System.out.printf("Your change level is %s with a max capacity of %s\n",displayMoney(MyCokeMachine.getChangeLevel()),displayMoney(MyCokeMachine.getMaxChangeCapacity()));
                    }
                    break;
                case 4:
                    System.out.println(MyCokeMachine);
                    break;
                default:
                    System.out.println("");
                    break;
            }
        }
        while (Choice != 0);
    }

    static int CokeMenu()
    {
        CokeMachine MyCokeMachine = new CokeMachine("CSE 1325 Coke Machine", 50, 500, 100);

        Scanner in = new Scanner(System.in);

        int Choice = 0;
        do
        {
            System.out.printf("%s", MyCokeMachine.getMachineName());
            System.out.println();
            System.out.println("Please choose from the following options");
            System.out.println();
            System.out.println("0.Walk Away");
            System.out.println("1.Buy a Coke");
            System.out.println("2.Restoke Machine");
            System.out.println("3.Add change");
            System.out.println("4.Display Machine Info");
            System.out.println();
            System.out.printf("Choice?");

           
            try
            {
                Choice = in.nextInt();
            }
            catch (Exception e)
            {
                Choice = 6;//for bad value to trigger the invalid 
                in.nextLine();
            }
            System.out.println();

            if ((Choice > 4) || (Choice < 0))
            {
                System.out.println("Invalid menu option");
            }
        }
        while ((Choice > 4) || (Choice < 0));

        return Choice;
    }
    static String displayMoney(int money)
    {
        String dollars = String.valueOf(money / 100);

        String cents = String.valueOf(money % 100);

        return "$" + dollars + "."
                + (cents.length() == 1 ? "0" : "") + cents;
    }
}
