
import java.util.*;

public class SeasonFinderMain 
{
    public static void main (String []args)
    {
        System.out.print("Enter The Month :");
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(s);

         Month(s); 

    }

    public static void Month(String s)
    {
     switch(s)
     {
        case "January":
             System.out.print("Its Winter season");
             break;
        case "February":
             System.out.print("Its Winter season");
             break;
        case "March":
             System.out.print("Its Summer season");
             break;
        case "Aprail":
             System.out.print("Its Summer season");
             break;
        case "May":
             System.out.print("Its Summer season");
             break;
        case "June":
             System.out.print("Its Summer season");
             break;
        case "July":
             System.out.print("Its Rainy season");
             break;
        case "August":
             System.out.print("Its Rainy season");
             break;
        case "September":
             System.out.print("Its Rainy season");
             break;
        case "October":
             System.out.print("Its Rainy season");
             break;
        case "November":
             System.out.print("Its Winter season");
             break;
        case "December":
             System.out.print("Its Winter season");
             break;
        default :
             System.out.print("Its month doesnot exist");    
                                                                    
     }

    }
}