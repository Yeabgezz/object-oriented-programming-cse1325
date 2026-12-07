/*
 * Name: Yeabsra Gebremeskel
 * ID Number: 
 */
package code5_;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;



public class TrickOrTreater implements Runnable 
{ 
    public static int ImDone; 
     
    private String name; 
    private String path = "."; 
    private ArrayList<House>ListOfHouses = new ArrayList<>(); 
    private HashMap<String, Integer>Bucket = new HashMap<>(); 
     
    /* constructor accepts a name and an ArrayList of Houses */ 
    public TrickOrTreater(String name, ArrayList<House> House_List)
    {
        this.name = name;
        ListOfHouses = House_List;
        
    }    
    /* instance method getName() that returns the name */ 
    public String getName()
    {
        return name;
    }
    /* instance method getPath() that return the path */ 
    public String getPath()
    {
        return path;
    }
    /* void instance method addToPath that accepts a string that it concatenates */ 
    /* onto instance variable path                                               */
    public void addToPath(String x)
    {
        path = path + x;
    }
    /* private void instance method Walk that accepts a speed */ 
    private void Walk (int speed)
    {
        /* for loop 10 times                                 */
        for (int i = 0; i < 10; i++)
        {
            /*    concatenate . onto path                        */
            path = path + ".";
            /*    sleep for speed number of milliseconds         */
            try
            {
                Thread.sleep(speed);
            }
            catch (Exception e)
            {
                Thread.currentThread().interrupt();
            }
        }
    }
//---------------------------------------------------------------------------------------------
    /* public instance method named printBucket that returns a String */     
    public String printBucket()
    { 
        /* declare two strings – Candy and BucketContents                 */ 
        String Candy;
        String BucketContents;
        /* declare an integer named CandyCount and set to 0               */ 
        int CandyCount = 0;
         
        BucketContents = String.format("%-10s - ", name); 
 
        /*  use an enhanced for loop to loop over Bucket – Week12 – Slides 72-76 */ 
        for (HashMap.Entry BucketElement : Bucket.entrySet())
        { 
            /* set Candy equal to the iterator’s key */ 
            Candy = (String) BucketElement.getKey();
            /* set CandyCount equal to the iterator’s value */ 
            CandyCount = (int)BucketElement.getValue();
            
            BucketContents += String.format("%15s %d ", Candy, CandyCount); 
        } 
        BucketContents += "\n"; 
        return BucketContents; 
    } 
     
    // override run() from Runnable *. 
    public void run() 
    { 
        /* create integer speed and count and set both to 0 */
        int speed = 0;
        int count = 0;
        /* create string named Candy */ 
        String Candy;
        Random random = new Random();
        
        //enhanced for loop over ListOfHouses  
        for(House it: ListOfHouses)
        { 
            /* set speed equal to a random number between 1 and 1501 */   
            speed = random.nextInt(1500) + 1;
            /* pass speed to instance method Walk */ 
            Walk(speed);
            /* call ringDoorbell using the iterator and pass in this */ 
            /* store the return value of ringDoorbell() in Candy */ 

            Candy = it.ringDoorbell(this);
           
            /* if HashMap Bucket contains a key of Candy */ 
            if (Bucket.containsKey(Candy))
            {        
               /* set count equal to the value associated with Candy from Bucket */ 
                count = Bucket.get(Candy);
                /* increment count and put (Candy, count) pair in Bucket */ 
                Bucket.put(Candy, ++count);
            }
            else
            {
            /* else Candy is not in Bucket - put Candy in Bucket with a value of 1 */ 
                Bucket.put(Candy, 1);
            } 
        }
                /* add a synchronized block on object this to protect the update of ImDone */ 

        synchronized(this)
        {
            ImDone++;
        }
    }
}
         
