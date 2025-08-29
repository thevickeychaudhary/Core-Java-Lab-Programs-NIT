package Feb_20_Serailiaztion;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class RetrieveObject {
    public static void main(String[] args) {
        // Deserialize the ArrayList from the file
        try (FileInputStream fileIn = new FileInputStream("D:\\Naresh It\\Sudent.txt");
             ObjectInputStream in = new ObjectInputStream(fileIn)) {

            // Read the ArrayList from the file
            ArrayList<Sudent> sudentList = (ArrayList<Sudent>) in.readObject();

            // Print student details
            System.out.println("Retrieved Student Objects:");
            for (Sudent student : sudentList) {
                System.out.println(student);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}