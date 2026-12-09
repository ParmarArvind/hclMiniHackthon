// package hospital_management_system;
import java.util.*;
import java.util.stream.Collectors;
import java.util.function.*;

class Doctor {
    private int id;
    private String name;
    private String specialization;
    private double fee;

    public Doctor(int id, String name, String specialization, double fee) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.fee = fee;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getFee() {
        return fee;
    }
 
}

class Patient {
    private int AppoinmentID;
    private String patientName;
    private String doctorName;
    private String appointmentDate;
    private String bookingDate;
    private String appointmentTime;
    private String bookingTime;
    private double fee;
    private String status;

    public Patient(int AppoinmentID, String patientName, String doctorName, String appointmentDate, String bookingDate, String appointmentTime, String bookingTime, double fee, String status) {
        this.AppoinmentID = AppoinmentID;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.appointmentDate = appointmentDate;
        this.bookingDate = bookingDate;
        this.appointmentTime = appointmentTime;
        this.bookingTime = bookingTime;
        this.fee = fee;
        this.status = status;
    }

    public int getAppoinmentID() {
        return AppoinmentID;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public String getBookingTime() {
        return bookingTime;
    }

    public double getFee() {
        return fee;
    }

    public String getStatus() {
        return status;
    }
   
    
}   

public class Main {
    public static void main(String[] args) {

    Doctor d1 = new Doctor(101, "Dr. Amit", "Cardiologist", 800.0);
    Doctor d2 = new Doctor(102, "Dr. Priya", "Dermatologist", 600.0);
    Doctor d3 = new Doctor(103, "Dr. Rahul", "Neurologist", 1000.0);
    Doctor d4 = new Doctor(104, "Dr. Neha", "Dentist", 500.0);
    Doctor d5 = new Doctor(105, "Dr. Karan", "Orthopedic", 700.0);

    ArrayList<Doctor> doctors = new ArrayList<>(List.of(d1, d2, d3, d4, d5));

    // Predefined patient records
    Patient p1 = new Patient(1, "John Doe", "Dr. Amit", "2024-06-15", "2024-06-10", "10:00 AM", "09:00 AM", 800.0, "BOOKED");
    Patient p2 = new Patient(2, "Jane Smith", "Dr. Priya    ", "2024-06-16", "2024-06-11", "11:00 AM", "10:00 AM", 600.0, "BOOKED");


    // booking using patient id and doctor id
    ArrayList<Patient> patients = new ArrayList<>(List.of(p1, p2));

    HashMap<Integer, Doctor> doctorMap = new HashMap<>();
    doctors.forEach(doctor -> doctorMap.put(doctor.getId(), doctor));

     HashMap<Integer, Doctor> patientMap = new HashMap<>();
    patients.forEach(patient -> patientMap.put(patient.getAppoinmentID(), doctorMap.getOrDefault(patient.getAppoinmentID(), null)));

     //1. Display All Doctors
    Consumer<ArrayList<Doctor> > displayDoctor = doctor -> {
        for(Doctor doc : doctors) {
            System.out.println("Doctor ID: " + doc.getId());
            System.out.println("Doctor Name: " + doc.getName());
            System.out.println("Specialization: " + doc.getSpecialization());
            System.out.println("Consultation Fee: ₹" + doc.getFee());
            System.out.println("-----------------------------------");
        }
        
    };

    Consumer<Patient> displayPatient = patient -> {
        System.out.println("Patient ID: " + patient.getAppoinmentID());
        System.out.println("Patient Name: " + patient.getPatientName());
        System.out.println("Doctor Name: " + patient.getDoctorName());
        System.out.println("Appointment Date: " + patient.getAppointmentDate());
        System.out.println("Booking Date: " + patient.getBookingDate());
        System.out.println("Appointment Time: " + patient.getAppointmentTime());
        System.out.println("Booking Time: " + patient.getBookingTime());
        System.out.println("Consultation Fee: ₹" + patient.getFee());
        System.out.println("Status: " + patient.getStatus());
        System.out.println("-----------------------------------");
    };
    //2. Search doctors by specialization
    Function<String,  ArrayList<Doctor>> searchDoctorBySpecialization = specialization -> doctors.stream()
            .filter(doctor -> doctor.getSpecialization().equalsIgnoreCase(specialization))
            .collect(Collectors.toCollection(ArrayList::new));

    //3. Search patients by Patient ID
    Function<Integer, Optional<Patient>> searchPatientById = patientId -> patients.stream()
            .filter(patient -> patient.getAppoinmentID() == patientId)
            .findFirst();
        
    // book appointment using Patient ID and Doctor ID using map
    HashMap<Integer, Doctor> doctorPatientMap = new HashMap<>();
    //book appointment using Patient ID and Doctor ID using map
    Consumer<Patient> bookAppointment = patient -> {
        Doctor doctor = doctorMap.get(patient.getAppoinmentID());
        if (doctor != null) {
            doctorPatientMap.put(patient.getAppoinmentID(), doctor);
            System.out.println("Appointment booked successfully for Patient ID: " + patient.getAppoinmentID() + " with Doctor: " + doctor.getName());
        } else {
            System.out.println("Invalid Doctor ID. Appointment booking failed.");
        }
    };

    
    //4. Filter doctors with consultation fees above ₹600
    Predicate<Doctor> findDoctorByFees= doctor -> doctor.getFee() > 600.0;

    // 5. Sort doctors by consultation fee
    Comparator<Doctor> sortDoctorsByFee = Comparator.comparingDouble(Doctor::getFee);
    


    Scanner sc = new Scanner(System.in);
    int choice = 0;

    while(choice != 11) {
         System.out.println("===================================== HOSPITAL APPOINTMENT MANAGEMENT =====================================");
    System.out.println("1. Display All Doctors");
    System.out.println("2. Search Doctor By Specialization");
    System.out.println("3. Search Patient By ID");
    System.out.println("4. Book Appointment");
    System.out.println("5. Display All Appointments");
    System.out.println("6. Search Appointment By ID");
    System.out.println("7. Cancel Appointment");
    System.out.println("8. Display Today's Appointments");
    System.out.println("9. Generate Hospital Report");
    System.out.println("10. Generate Async Report");
    System.out.println("11. Exit");
        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

    switch (choice) {
        case 1:
            displayDoctor.accept(doctors);  
            break;
        case 2:
            System.out.print("Enter specialization to search: ");
            String specialization = sc.next();
            ArrayList<Doctor> filteredDoctors = searchDoctorBySpecialization.apply(specialization);
            displayDoctor.accept(filteredDoctors);
            break;
        case 3:
            System.out.print("Enter Patient ID to search: ");
            int patientId = sc.nextInt();
            Optional<Patient> foundPatient = searchPatientById.apply(patientId);
            if (foundPatient.isPresent()) {
                displayPatient.accept(foundPatient.get());
            } else {
                System.out.println("Patient not found.");
            }
            break;
        // case 4:
        //     System.out.print("Enter Patient ID to book appointment: ");
        //     patientId = sc.nextInt();
        //     bookAppointment(patientId);
        //     break;
        // case 5:
        //     displayAllAppointments();
        //     break;
        // case 6:
        //     searchAppointmentById();
        //     break;
        // case 7:
        //     cancelAppointment();
        //     break;
        // case 8:
        //     displayTodaysAppointments();
        //     break;
        // case 9:
        //     generateHospitalReport();
        //     break;
        // case 10:
        //     generateAsyncReport();
        //     break;
        case 11:
            System.out.println("Exiting the application. Goodbye!");
            System.exit(0);
        default:
            System.out.println("Invalid choice. Please try again.");
    }
}
}
}



















 //Problem Statement A hospital wants to develop a simple Hospital Appointment Management System to manage doctor details, patient registrations, appointment bookings, and generate appointment reports. Your task is to develop a console-based Java application that allows hospital staff to view doctors, search patients, book appointments, cancel appointments, and generate basic hospital reports. The project must be completed within 90 minutes using Core Java only. 
 //2. Functional Requirements – Three Modules  Module 1: Doctor & Patient Management (20 Marks) Use the following predefined data.  Doctor Records ID Doctor Name Specialization Fee 101 Dr. Amit Cardiologist 800 102 Dr. Priya Dermatologist 600 103 Dr. Rahul Neurologist 1000 104 Dr. Neha Dentist 500 105 Dr. Karan Orthopedic 700  Requirements: 1. Display all doctors. 2. Search doctors by specialization. 3. Search patients by Patient ID. 4. Filter doctors with consultation fees above ₹600. 5. Sort doctors by consultation fee. 6. Store predefined records using List.of() and Map.of(). Java concepts: • Records • Lambda Expressions • Predicate, Function, Consumer, Supplier • Method References • Stream API 
//  Requirements: 1. Book an appointment using Patient ID and Doctor ID. 2. Automatically calculate consultation fees. 3. Search appointment using Appointment ID. 4. Display all appointments. 5. Cancel an appointment. 6. Display appointments scheduled for today. 7. Prevent duplicate bookings for the same doctor at the same date and time. 8. Handle invalid patient and doctor IDs using Optional. 