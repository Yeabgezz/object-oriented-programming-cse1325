/*
 * Name: Yeabsra Gebremeskel
 * ID Number: 
 */
package code5_;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 *
 * @author yeabg
 */
public abstract class House
{  
    //Create a class named House.  This class needs to be abstract.  It will have a private String instance variable named 
    //houseName and a HashMap of type String,Integer named CandyList.  The constructor will set houseName to the 
    //passed in name and CandyList to the passed in CandyList.  This class will also contain an abstract method named 
    //ringDoorbell that takes a parameter of a TrickOrTreaters
    
    private String houseName;
    HashMap <String, Integer> CandyList = new HashMap<>();
    
    public House (String name, HashMap<String, Integer> CandyList)
    {
        houseName = name;
        this.CandyList = CandyList;
    }    

    abstract public String ringDoorbell(TrickOrTreater TOT);
   
} 
 