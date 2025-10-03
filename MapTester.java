import java.util.HashMap;
/**
 * Write a description of class MapTester here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MapTester
{
    // instance variables - replace the example below with your own
    private int x;
    private HashMap<String, String> phonebook;
    
    /**
     * Constructor for objects of class MapTester
     */
    public MapTester()
    {
        phonebook = new HashMap<>();
        phonebook.put("Micheline", "234");
        
        x = 0;
    }
    public String lookupNumber(String name)
    {
        String number = phonebook.get(name);
        return number;
        //return phonebook.get(name);
    }
    public void put(String name, String number)
    {   
     phonebook.put(name, number);
    }
    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public int sampleMethod(int y)
    {
        // put your code here
        return x + y;
    }
}