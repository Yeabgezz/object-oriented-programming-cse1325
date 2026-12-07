/*
 * Name: Yeabsra Gebremeskel
 * ID Number: 
 */
package code5_;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/**
 *
 * @author yeabg
 */
public class Code5_
{
    public static void main(String[] args)
    {
        String CANDYFILENAME = args[0].substring(args[0].indexOf('=') + 1);
        String HOUSEFILENAME = args[1].substring(args[1].indexOf('=') + 1);
        String TOTFILENAME = args[2].substring(args[2].indexOf('=') + 1);

        HashMap<String, Integer> CandyList = new HashMap<>();

        ArrayList<House> House_List = new ArrayList<House>();
        ArrayList<TrickOrTreater>  TOT= new ArrayList<TrickOrTreater>();

        CreateCandyList(CANDYFILENAME, CandyList);
        String HouseHeading = CreateHouses(HOUSEFILENAME, House_List, CandyList);
        CreateTOTs(TOTFILENAME, TOT, House_List);      
        
        ExecutorService executorService = Executors.newCachedThreadPool();

        //enhanced for loop over TrickOrTreater ArrayList 
        for (TrickOrTreater it : TOT) //?
        {
            executorService.execute(it);  // where it is iterator over the ArrayList 
        }
        TextAreaFrame TAF = new TextAreaFrame();
        TAF.setVisible(true);
        
        String ScreenOutput;
        
        //while (TrickOrTreater’s ImDone static variable is not equal to the size of TrickOrTreater ArrayList) 
        while (TrickOrTreater.ImDone != TOT.size())
        {
            ScreenOutput = String.format("%s", HouseHeading);
            //enhanced for loop over TrickOrTreater ArrayList 
            for (TrickOrTreater it : TOT)
            {
                ScreenOutput += String.format("%s%s\n", it.getPath(), it.getName());
            }
            TAF.textArea.setText(ScreenOutput);
        }
        executorService.shutdown();
        //Create a string called BucketContents and put “Candy!!” and two newlines in it. 
        String BucketContents = "Candy!!\n\n";
        //enhanced for loop over TrickOrTreater ArrayList 
        for (TrickOrTreater it: TOT)
        {
            // concatenate BucketContents and the return value of printBucket() 
            BucketContents = BucketContents + it.printBucket();
        }
        TAF.textArea.setText(BucketContents);
    }

    //* no return */ CreateCandyList(/*pass in the Candy filename and  the Candy List HashMap*/) 
    public static void CreateCandyList(String CANDYFILENAME, HashMap<String, Integer> CandyList)
    {
        /* Set up File and Scanner and declare String array */
         /* Open file and catch exception if needed.  Exit if file does not open */
        Scanner inFileRead = null;
        File CANDY_FILENAME = new File(CANDYFILENAME);
        try
        {
            inFileRead = new Scanner(CANDY_FILENAME);
        }
        catch (Exception notopen)
        {
            System.out.println("File did not open.CandyList");
            System.exit(0);
        }
        //while reading the file 
       /* while reading the file */
        String Line_Array [] = new String[2];
        while (inFileRead.hasNextLine())
        {
            
            //use split() to put file line into String array */
            Line_Array = inFileRead.nextLine().split("[|]");
            CandyList.put(Line_Array[0],Integer.parseInt(Line_Array[1]));
              //Use map method put() to add (candyname, candynumber) to HashMap */
        }
        //close the file
        inFileRead.close();

    }
//-----------------------------------------------------------------------------------------------------------------------------------------------------
    ///* return String */ CreateHouses(/* pass in House filename and  ArrayList of type House and  the Candy List HashMap */) 

    public static String CreateHouses(String HOUSEFILENAME, ArrayList<House> House_List, HashMap<String, Integer> CandyList)
    {
        /* Create a string named HouseHeading and set it equal to "           "  */
        String HouseHeading = "           ";

        /* Set up File and Scanner */
        Scanner inFileRead = null;
        File HOUSE_FILENAME = new File(HOUSEFILENAME);

        /* Open file and catch exception if needed.  Exit if file does not open */
        try
        {
            inFileRead = new Scanner(HOUSE_FILENAME);
        }
        catch (Exception notopen)
        {
            System.out.println("File did not open. House");
            System.exit(0);
        }
        /* while reading the file */
        String Line;
        while (inFileRead.hasNextLine())
        {
            /*    get next line */
            Line = inFileRead.nextLine();
            HouseHeading += Line;
            /*    concatenate HouseHeading with line from file */
            for (int i = 0; i < 11 - Line.length(); i++)
            {
                HouseHeading += " ";
            }
            /*    if a random number between 0 and 2 is 0 */
            Random rand = new Random();
            int random_Number = rand.nextInt(2);
            if (random_Number == 0)
            {
                /*    then add a CandyHouse to the ArrayList of Houses */
                House_List.add(new CandyHouse(Line, CandyList));
            }
            else
            {
                /*    else add a ToothbrushHouse to the ArrayList of Houses */
                 House_List.add(new ToothbrushHouse(Line, CandyList));
            }
        }
        /* close the file */
        inFileRead.close();
        /* concatenate HouseHeading and 2 newlines */
            HouseHeading += "\n\n";
        /* return HouseHeading */
        return HouseHeading;
    } //------------------------------------------------------------------------------------------------------------------------------------------------------------
    ///* no return */ CreateTOTs(/* pass in TOT filename,  ArrayList of type TrickOrTreater,  ArrayList of Houses)

    public static void CreateTOTs(String TOTFILENAME, ArrayList<TrickOrTreater>  TOT , ArrayList<House> House_List)
    {
        /* Set up File and Scanner */
        /* Open file and catch exception if needed.  Exit if file does not open */
        Scanner inFileRead = null;
        File TOT_FILENAME = new File(TOTFILENAME);
        /* Set up File and Scanner */
        /* Open file and catch exception if needed.  Exit if file does not open */
        try
        {
            inFileRead = new Scanner(TOT_FILENAME);
        }
        catch (Exception notopen)
        {
            System.out.println("File did not open tot.");
            System.exit(0);
        }
        String Line = null;
        while (inFileRead.hasNextLine())
        {
            /*    get next line */
            Line = inFileRead.nextLine();
            TOT.add(new TrickOrTreater(Line, House_List));
        }
        /*    add TrickOrTreater to ArrayList */
        
        /* close file */
        inFileRead.close();
    }
}
