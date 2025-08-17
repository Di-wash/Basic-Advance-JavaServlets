package HospitalManagementSystem;

import javax.print.Doc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class HospitalManagementSystem {
    private static final String url = "jdbc:mysql://localhost:3306/hotpital";
    private static final String username = "root";
    private static final String password = "123diwash!@#";

    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.jdbc.cj.Driver");
        }catch (ClassNotFoundException e){
            e.printStackTrace();
        }

        Scanner scanner = new Scanner(System.in);
        try{
            Connection connection = DriverManager.getConnection(url, username, password);

            Patient patient = new Patient(connection,scanner);
            Doctor doctor = new Doctor(connection);

            while(true){
                System.out.println("HOSPITAL MANAGEMENT SYSTEM");
                System.out.println("1. Add Patient");
                System.out.println("2. View Patient");
                System.out.println("3. Add Doctor");
                System.out.println("4. Book Appointment");
                System.out.println("5. Exit");

                System.out.println("Enter Your Choice: ");
                int choice = scanner.nextInt();

                switch (choice){
                    case 1:
                        //Add Patient
                        patient.addPatients();
                        break;
                    case 2:
                        //View Patient
                        patient.viewPatients();
                        break;

                    case 3:
                        //View Doctor
                        doctor.viewDoctors();
                        break;

                    case 4:
                        //Book Appointment
                    case 5:
                        return;
                    default:
                        System.out.println("Enter valid Choice!!!");

                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static void bookAppointment(Patient patient, Doctor doctor, Connection connection, Scanner scanner){
        System.out.print("Enter patient id: ");
        int patientId = scanner.nextInt();
        System.out.print("Enter doctor id: ");
        int doctorId = scanner.nextInt();
        System.out.println("Enter appointment date (YYYY-MM-DD): ");
        String appointmentDate = scanner.next();

        if(patient.getPatientById(patientId) && doctor.getDoctorById(doctorId)){

        }

    }
}
