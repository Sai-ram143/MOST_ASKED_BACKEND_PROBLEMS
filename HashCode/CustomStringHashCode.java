package HashCode;

public class CustomStringHashCode 
{
    public static int customHashCode(String str) //NIT
    {
        if (str == null) 
        {
            return 0; // defualt value for null is 0
        }

        int hashCode = 0;

        for (int i = 0; i < str.length(); i++) 
        {
            char charValue = str.charAt(i);
            hashCode = 31 * hashCode + charValue;
        }

        return hashCode;
    }

    public static void main(String[] args) 
    {
        String exampleString = "null";
        
        // Using the built-in hashCode method
        int builtInHashCode = exampleString.hashCode();
        System.out.println("Built-in hashCode: " + builtInHashCode);

        // Using the customHashCode method
        int customHashCode = customHashCode(exampleString);
        System.out.println("Custom hashCode: " + customHashCode);
    }
}