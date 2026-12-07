/*
 * Name: Yeabsra Gebremeskel
 * ID Number: 
 */
package code5_;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 *
 * @author yeabg
 */
public class ToothbrushHouse extends House
{
    public ToothbrushHouse (String name, HashMap<String, Integer> CandyList)
    {
        super(name, CandyList);
        
    }
    public synchronized String ringDoorbell(TrickOrTreater TOT)
    {
        /* Create a string named Candy */
        String Candy;
        /* Call addToPath from TrickOrTreater and pass "+"  */
        TOT.addToPath("-");
        /* Call Thread.sleep to sleep for 3000 milliseconds */
        try
        {
            Thread.sleep(3000);
        }
        catch (Exception e)
        {
            System.out.printf("Exception caught");
        }
        
        return "Toothbrush";
    }

  //A ToothbrushHouse should add a dash (instead of +) to the path.  It should sleep the same amount.  It should NOT pick a 
  //candy – it should just return “Toothbrush”. 
 
} 
