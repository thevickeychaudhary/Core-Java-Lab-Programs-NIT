package Feb_17_Hospital_management;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HospitalService {
    private ArrayList<Hospital> hospitals = new ArrayList<>();

    // Method to add a hospital and return the generated hospital code
    public int addHospital(String hospitalName, List<String> listOfTreatments, String contactPerson, String contactNumber, String location) {
        Hospital hospital = new Hospital(hospitalName, listOfTreatments, contactPerson, contactNumber, location);
        hospitals.add(hospital);
        return hospital.getHospitalCode(); // Return the auto-generated hospital code
    }

    // Method to return a Map of hospital codes and names
    public Map<Integer, String> getHospitals() {
        Map<Integer, String> hospitalMap = new HashMap<>();
        for (Hospital hospital : hospitals) {
            hospitalMap.put(hospital.getHospitalCode(), hospital.getHospitalName());
        }
        return hospitalMap;
    }

    // Method to return hospital details based on hospital code
    public Hospital getHospitalDetails(int hospitalCode) {
        for (Hospital hospital : hospitals) {
            if (hospital.getHospitalCode() == hospitalCode) {
                return hospital;
            }
        }
        return null; // Return null if hospital not found
    }
}