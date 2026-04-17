package com.wipro.hospital.test;
import com.wipro.hospital.bean.*;
import com.wipro.hospital.service.*;

import java.time.LocalDate;

public class HospitalTest {
    public static void main(String[] args) {
        HospitalService service = new HospitalService();

        // Add doctors
        service.registerDoctor(new DoctorBean(1, "Dr. Smith", "Cardiology"));
        service.registerDoctor(new DoctorBean(2, "Dr. Alice", "Neurology"));

        // Add patients
        service.registerPatient(new PatientBean(101, "John Doe", 30, "Male"));
        service.registerPatient(new PatientBean(102, "Jane Roe", 25, "Female"));

        // Book appointments
        service.bookAppointment(1001, 101, 1, LocalDate.of(2025, 9, 5));
        service.bookAppointment(1002, 102, 2, LocalDate.of(2025, 9, 6));

        // Show all
        System.out.println("\n👨‍⚕️ Doctors:");
        service.getAllDoctors().forEach(System.out::println);

        System.out.println("\n👩‍🦰 Patients:");
        service.getAllPatients().forEach(System.out::println);

        System.out.println("\n📅 Appointments:");
        service.getAllAppointments().forEach(System.out::println);
    }
}