package Feb_20_Serailiaztion;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class StoreObject {
    private static final Sudent SudentUtil = null;

	public static void main(String[] args) {
        ArrayList<Sudent> sudentList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        String choice;

        do {
            // Get Student object from user
            Sudent sudent = SudentUtil.getStudentObject();
            sudentList.add(sudent); // Add to ArrayList

            System.out.println("Do you want to add another student? (yes/no):");
            choice = scanner.next();
        } while (choice.equalsIgnoreCase("yes"));

        // Serialize the ArrayList to a file
        try (
        		FileOutputStream fileOut = new FileOutputStream("D:\\Naresh It\\Sudent.txt");
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

            out.writeObject(sudentList); // Write the ArrayList to the file
            System.out.println("Student objects serialized and saved to Student.txt");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}