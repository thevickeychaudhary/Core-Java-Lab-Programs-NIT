package Feb_17_Hospital_management;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class HospitalFinder {
    public static void main(String[] args) {
        // Create an instance of HospitalService
        HospitalService hospitalService = new HospitalService();

        // Add hospitals
        int code1 = hospitalService.addHospital("YASHODA", Arrays.asList("Cardiac", "ENT", "Ortho", "Pediatric", "Gastro"), "MATHEWS", "9848222222", "Sec");
        int code2 = hospitalService.addHospital("APOLLO", Arrays.asList("Cardiac", "Ortho", "Neurology"), "JOHN", "9848333333", "Hyderabad");
        int code3 = hospitalService.addHospital("FORTIS", Arrays.asList("ENT", "Ortho", "Pediatric"), "SMITH", "9848444444", "Bangalore");

        // Print generated hospital codes
        System.out.println("Generated Hospital Codes: " + code1 + ", " + code2 + ", " + code3);

        // Get and print all hospitals
        Map<Integer, String> hospitals = hospitalService.getHospitals();
        System.out.println("\nList of Hospitals:");
        for (Map.Entry<Integer, String> entry : hospitals.entrySet()) {
            System.out.println("Hospital Code: " + entry.getKey() + ", Hospital Name: " + entry.getValue());
        }

        // Get and print hospital details by code
        int searchCode = code2; // Search for Apollo Hospital
        Hospital hospital = hospitalService.getHospitalDetails(searchCode);
        if (hospital != null) {
            System.out.println("\nHospital Details for Code " + searchCode + ":");
            System.out.println(hospital);
        } else {
            System.out.println("\nHospital with code " + searchCode + " not found.");
        }
    }
}