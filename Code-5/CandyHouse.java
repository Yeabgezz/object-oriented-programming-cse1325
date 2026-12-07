/*
 * Name: Yeabsra Gebremeskel
 * ID Number: 
 */
package code5_;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author yeabg
 */
public class CandyHouse extends House
{
   public CandyHouse (String name, HashMap<String, Integer> CandyList)
    {
        super(name, CandyList);
        
    }
    public synchronized String ringDoorbell(TrickOrTreater TOT)
    {
        /* Create a string named Candy */
        String Candy = null;
        /* Call addToPath from TrickOrTreater and pass "+"  */
        TOT.addToPath("+");
        
        /* Call Thread.sleep to sleep for 3000 milliseconds */
        try
        {
            Thread.sleep(3000);
        }
        catch (Exception e)
        {
            System.out.printf("Exception caught");
        }
        /* get random number between 1 and number of candies listed in the CandyList */
        Random rand = new Random();
        int random_Number = rand.nextInt(CandyList.size());
        
        /* use an enhanced for loop to loop over the CandyList – Week12 – Slides 72-76 */
        for(Map.Entry CandyListElement : CandyList.entrySet())
        {
            /* if the iterator’s value equals the chosen random number */
            if ((int)CandyListElement.getValue() == random_Number)
            {
                /* then set Candy equal to key from the iterator */
                Candy = (String)CandyListElement.getKey();
            }
        }
        /* return Candy */
        return Candy;
    }
}
