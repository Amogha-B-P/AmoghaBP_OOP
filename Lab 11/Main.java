import java.io.*;

class PatientRecord<T1, T2> {
    T1 patientID;
    T2 doctorAssigned;

    void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    void displayRecord() {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Doctor Assigned: " + doctorAssigned);
    }
}

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        PatientRecord<String, String> p1 =
            new PatientRecord<>();

        PatientRecord<String, String> p2 =
            new PatientRecord<>();

        System.out.println("Enter Alphanumeric Patient ID:");
        String id1 = br.readLine();

        System.out.println("Enter Doctor Name:");
        String doc1 = br.readLine();

        p1.addRecord(id1, doc1);

        System.out.println("\nEnter Numeric Patient ID:");
        String id2 = br.readLine();

        System.out.println("Enter Doctor Name:");
        String doc2 = br.readLine();

        p2.addRecord(id2, doc2);

        System.out.println("\n--- Patient Records ---");

        p1.displayRecord();
        System.out.println();

        p2.displayRecord();
    }
}
