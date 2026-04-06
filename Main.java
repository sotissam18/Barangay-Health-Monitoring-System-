package Java;

import java.util.ArrayList;
import java.util.Scanner;

class BarangayHealthSystem {
    private ArrayList<Patient> patients;
    private ArrayList<Appointment> appointments;
    private ArrayList<HealthRecord> healthRecords;
    private Scanner scanner;
    private int nextPatientId = 1;
    private int nextApptId = 1;
    private int nextRecordId = 1;

    public BarangayHealthSystem() {
        patients = new ArrayList<>();
        appointments = new ArrayList<>();
        healthRecords = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("    BARANGAY HEALTH MONITORING SYSTEM");
        System.out.println("=".repeat(50));
        System.out.println("1. Register New Patient");
        System.out.println("2. Schedule Appointment");
        System.out.println("3. Add Health Record");
        System.out.println("4. View All Patients");
        System.out.println("5. View Appointments");
        System.out.println("6. View Health Records");
        System.out.println("7. Search Patient");
        System.out.println("8. Update Appointment Status");
        System.out.println("9. Exit");
        System.out.print("Choose option: ");
    }

    public void registerPatient() {
        System.out.print("Enter patient name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        String age = scanner.nextLine();
        System.out.print("Enter address: ");
        String address = scanner.nextLine();
        System.out.print("Enter contact number: ");
        String contact = scanner.nextLine();
        System.out.print("Enter barangay: ");
        String barangay = scanner.nextLine();

        Patient patient = new Patient("P" + nextPatientId++, name, age, address, 
                                    contact, barangay);
        patients.add(patient);
        System.out.println("✓ Patient registered successfully! ID: " + patient.getPatientId());
    }

    public void scheduleAppointment() {
        System.out.print("Enter patient ID: ");
        String patientId = scanner.nextLine();
        Patient patient = findPatient(patientId);
        if (patient == null) {
            System.out.println("❌ Patient not found!");
            return;
        }

        System.out.print("Enter date (MM/DD/YYYY): ");
        String date = scanner.nextLine();
        System.out.print("Enter time (HH:MM): ");
        String time = scanner.nextLine();
        System.out.print("Enter doctor name: ");
        String doctor = scanner.nextLine();

        Appointment appt = new Appointment("A" + nextApptId++, patientId, date, time, doctor);
        appointments.add(appt);
        System.out.println("✓ Appointment scheduled! ID: " + appt.getAppointmentId());
    }

    public void addHealthRecord() {
        System.out.print("Enter patient ID: ");
        String patientId = scanner.nextLine();
        Patient patient = findPatient(patientId);
        if (patient == null) {
            System.out.println("❌ Patient not found!");
            return;
        }

        System.out.print("Enter date (MM/DD/YYYY): ");
        String date = scanner.nextLine();
        System.out.print("Enter blood pressure: ");
        String bp = scanner.nextLine();
        System.out.print("Enter temperature (°C): ");
        String temp = scanner.nextLine();
        System.out.print("Enter weight (kg): ");
        String weight = scanner.nextLine();
        System.out.print("Enter notes: ");
        String notes = scanner.nextLine();

        HealthRecord record = new HealthRecord("R" + nextRecordId++, patientId, date,
                                             bp, temp, weight, notes);
        healthRecords.add(record);
        System.out.println("✓ Health record added! ID: " + record.getRecordId());
    }

    public Patient findPatient(String patientId) {
        for (Patient p : patients) {
            if (p.getPatientId().equals(patientId)) {
                return p;
            }
        }
        return null;
    }

    public void viewAllPatients() {
        System.out.println("\n📋 ALL PATIENTS:");
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }
        for (Patient p : patients) {
            System.out.println(p);
        }
    }

    public void viewAppointments() {
        System.out.println("\n📅 ALL APPOINTMENTS:");
        if (appointments.isEmpty()) {
            System.out.println("No appointments scheduled.");
            return;
        }
        for (Appointment a : appointments) {
            System.out.println(a);
        }
    }

    public void viewHealthRecords() {
        System.out.println("\n📊 ALL HEALTH RECORDS:");
        if (healthRecords.isEmpty()) {
            System.out.println("No health records available.");
            return;
        }
        for (HealthRecord r : healthRecords) {
            System.out.println(r);
        }
    }

    public void searchPatient() {
        System.out.print("Enter patient ID or name: ");
        String search = scanner.nextLine().toLowerCase();
        boolean found = false;
        
        for (Patient p : patients) {
            if (p.getPatientId().toLowerCase().contains(search) || 
                p.getName().toLowerCase().contains(search)) {
                System.out.println(p);
                System.out.println("Address: " + p.getAddress());
                System.out.println("Contact: " + p.getContactNumber());
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("❌ Patient not found!");
        }
    }

    public void updateAppointmentStatus() {
        System.out.print("Enter appointment ID: ");
        String apptId = scanner.nextLine();
        Appointment appt = null;
        
        for (Appointment a : appointments) {
            if (a.getAppointmentId().equals(apptId)) {
                appt = a;
                break;
            }
        }
        
        if (appt == null) {
            System.out.println("❌ Appointment not found!");
            return;
        }
        
        System.out.println("Current status: " + appt.getStatus());
        System.out.print("New status (Completed/Cancelled): ");
        String newStatus = scanner.nextLine();
        appt.setStatus(newStatus);
        System.out.println("✓ Status updated!");
    }

    public void run() {
        while (true) {
            displayMenu();
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    registerPatient();
                    break;
                case "2":
                    scheduleAppointment();
                    break;
                case "3":
                    addHealthRecord();
                    break;
                case "4":
                    viewAllPatients();
                    break;
                case "5":
                    viewAppointments();
                    break;
                case "6":
                    viewHealthRecords();
                    break;
                case "7":
                    searchPatient();
                    break;
                case "8":
                    updateAppointmentStatus();
                    break;
                case "0":
                    System.out.println("Thank you for using Barangay Health System! 👋");
                    scanner.close();
                    return;
                default:
                    System.out.println("❌ Invalid option! Try again.");
            }
        }
    }
}

class HealthRecord {
    private String recordId;
    private String patientId;
    private String date;
    private String bloodPressure;
    private String temperature;
    private String weight;
    private String notes;

    public HealthRecord(String recordId, String patientId, String date, 
                       String bloodPressure, String temperature, 
                       String weight, String notes) {
        this.recordId = recordId;
        this.patientId = patientId;
        this.date = date;
        this.bloodPressure = bloodPressure;
        this.temperature = temperature;
        this.weight = weight;
        this.notes = notes;
    }

    // Getters
    public String getRecordId() { return recordId; }
    public String getPatientId() { return patientId; }
    public String getDate() { return date; }
    public String getBloodPressure() { return bloodPressure; }
    public String getTemperature() { return temperature; }
    public String getWeight() { return weight; }
    public String getNotes() { return notes; }

    @Override
    public String toString() {
        return String.format("Record ID: %s | Patient: %s | Date: %s | BP: %s | Temp: %s°C | Weight: %skg",
                           recordId, patientId, date, bloodPressure, temperature, weight);
    }
}

 class Patient {
    private String patientId;
    private String name;
    private String age;
    private String address;
    private String contactNumber;
    private String barangay;

    public Patient(String patientId, String name, String age, String address, 
                   String contactNumber, String barangay) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.address = address;
        this.contactNumber = contactNumber;
        this.barangay = barangay;
    }

    // Getters
    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public String getAge() { return age; }
    public String getAddress() { return address; }
    public String getContactNumber() { return contactNumber; }
    public String getBarangay() { return barangay; }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Age: %s | Barangay: %s", 
                           patientId, name, age, barangay);
    }
}

class Appointment {
    private String appointmentId;
    private String patientId;
    private String date;
    private String time;
    private String doctor;
    private String status; // "Scheduled", "Completed", "Cancelled"

    public Appointment(String appointmentId, String patientId, String date, 
                      String time, String doctor) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.date = date;
        this.time = time;
        this.doctor = doctor;
        this.status = "Scheduled";
    }

    // Getters
    public String getAppointmentId() { return appointmentId; }
    public String getPatientId() { return patientId; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getDoctor() { return doctor; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("Appt ID: %s | Patient: %s | Date: %s %s | Doctor: %s | Status: %s",
                           appointmentId, patientId, date, time, doctor, status);
    }
}

class Main {
    public static void main(String[] args) {
        BarangayHealthSystem system = new BarangayHealthSystem();
        system.run();


    }
}