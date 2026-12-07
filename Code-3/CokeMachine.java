/*
 * Name: Yeabsra Gebremeskel
 * ID Number: 
 */
package code3_;

/**
 *
 * @author yeabg
 */
public class CokeMachine
{
    private String machineName;
    private int changeLevel;
    private int maxChangeCapacity = 5000;
    private int inventoryLevel;
    private int maxInventoryCapacity = 100;
    private int CokePrice;
    private int changeDispensed;
    private static int numberOfCokeSold = 0;

    public enum ACTION
    {
        NOSALES, OKAY, DISPENSECHANGE, INSUFFICIENTCHANGE, INSUFFICIENTFUNDS, EXACTPAYMENT
    }

    public CokeMachine(String name, int cost, int change, int inventory)
    {
        machineName = name;
        CokePrice = cost;
        changeLevel = change;
        inventoryLevel = inventory;
    }

    public String getMachineName()
    {
        return machineName;
    }

    public int getChangeLevel()
    {
        return changeLevel;
    }

    public int getMaxChangeCapacity()
    {
        return maxChangeCapacity;
    }

    public int getInventoryLevel()
    {
        return inventoryLevel;
    }

    public int getMaxInventoryLevel()
    {
        return maxInventoryCapacity;
    }

    public int getCokePrice()
    {
        return CokePrice;
    }

    public int getChangeDispensed()
    {
        return changeDispensed;
    }

    public int getNumberOfCokesSold()
    {
        return numberOfCokeSold;
    }
    public boolean incrementInventoryLevel(int amountToAdd)
    {
        if ((amountToAdd + inventoryLevel) <= maxInventoryCapacity)
        {
            inventoryLevel = inventoryLevel + amountToAdd;
            return true;
        }
        return false;
    }

    public boolean incrementChangeLevel(int amountToAdd)
    {
        if ((amountToAdd + changeLevel) <= maxChangeCapacity)
        {
            changeLevel = changeLevel + amountToAdd;
            return true;
        }
        return false;
    }

    public ACTION buyACoke(int payment)
    {
        ACTION action;
        if (inventoryLevel <= 0 || changeLevel + CokePrice > maxChangeCapacity)
        {
           action = ACTION.NOSALES; 
        }
        else if ((payment > CokePrice))
        {
            action = ACTION.DISPENSECHANGE;
            changeDispensed = payment - CokePrice;
            changeLevel += CokePrice ;
            inventoryLevel--;
            numberOfCokeSold++;
        }
        else if (changeDispensed > changeLevel)
        {
            action = ACTION.INSUFFICIENTCHANGE;
        }
        else if (payment < CokePrice)
        {
            action = ACTION.INSUFFICIENTFUNDS;
        }
        else if (payment == CokePrice)
        {
            action = ACTION.EXACTPAYMENT;
            changeLevel += CokePrice;
            inventoryLevel--;
            numberOfCokeSold++;
        }
        else
        {
            action = ACTION.OKAY;
        }       
        return action;
    }
    
    public String toString()
    {
        return(String.format("Machine Name\t\t\t\t\t%s\n"
                + "Current Inventory Level\t\t\t\t%d\n"
                + "Current Change Level\t\t\t\t%d\n"
                + "Last Change Dispensed\t\t\t\t%d\n"
                + "Inventory Capacity\t\t\t\t%d\n"
                + "Change Capacity\t\t\t\t\t%d\n"
                + "Coke Price\t\t\t\t\t%d\n"
                + "Cokes Sold\t\t\t\t\t%d\n", 
                machineName, inventoryLevel, changeLevel, changeDispensed, maxInventoryCapacity, maxChangeCapacity, CokePrice, numberOfCokeSold ));
    }
}
