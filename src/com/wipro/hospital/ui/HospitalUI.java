package com.wipro.hospital.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.List;

import com.wipro.hospital.bean.*;
import com.wipro.hospital.dao.*;

public class HospitalUI extends JFrame {

    // Patient Fields
    JTextField txtPId, txtPName, txtPAge, txtPGender;

    // Doctor Fields
    JTextField txtDId, txtDName, txtDSpec;

    // Appointment Fields
    JTextField txtAId, txtAPId, txtADId, txtADate;

    JTextArea output;

    PatientDao patientDao = new PatientDao();
    DoctorDao doctorDao = new DoctorDao();
    AppointmentDao appointmentDao = new AppointmentDao();

    public HospitalUI() {   // <-- FIXED HERE

        setTitle("Hospital Management System");
        setSize(750, 650);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== MAIN PANEL =====
        JPanel mainPanel = new JPanel(new GridLayout(3, 1, 10, 10));

        // ===== PATIENT PANEL =====
        JPanel patientPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        patientPanel.setBorder(BorderFactory.createTitledBorder("Patient"));

        txtPId = new JTextField();
        txtPName = new JTextField();
        txtPAge = new JTextField();
        txtPGender = new JTextField();

        JButton btnAddPatient = new JButton("Add Patient");

        patientPanel.add(new JLabel("Patient ID:"));
        patientPanel.add(txtPId);
        patientPanel.add(new JLabel("Name:"));
        patientPanel.add(txtPName);
        patientPanel.add(new JLabel("Age:"));
        patientPanel.add(txtPAge);
        patientPanel.add(new JLabel("Gender:"));
        patientPanel.add(txtPGender);
        patientPanel.add(new JLabel());
        patientPanel.add(btnAddPatient);

        // ===== DOCTOR PANEL =====
        JPanel doctorPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        doctorPanel.setBorder(BorderFactory.createTitledBorder("Doctor"));

        txtDId = new JTextField();
        txtDName = new JTextField();
        txtDSpec = new JTextField();

        JButton btnAddDoctor = new JButton("Add Doctor");

        doctorPanel.add(new JLabel("Doctor ID:"));
        doctorPanel.add(txtDId);
        doctorPanel.add(new JLabel("Name:"));
        doctorPanel.add(txtDName);
        doctorPanel.add(new JLabel("Specialization:"));
        doctorPanel.add(txtDSpec);
        doctorPanel.add(new JLabel());
        doctorPanel.add(btnAddDoctor);

        // ===== APPOINTMENT PANEL =====
        JPanel appointmentPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        appointmentPanel.setBorder(BorderFactory.createTitledBorder("Appointment"));

        txtAId = new JTextField();
        txtAPId = new JTextField();
        txtADId = new JTextField();
        txtADate = new JTextField();

        JButton btnAddAppointment = new JButton("Book Appointment");

        appointmentPanel.add(new JLabel("Appointment ID:"));
        appointmentPanel.add(txtAId);
        appointmentPanel.add(new JLabel("Patient ID:"));
        appointmentPanel.add(txtAPId);
        appointmentPanel.add(new JLabel("Doctor ID:"));
        appointmentPanel.add(txtADId);
        appointmentPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        appointmentPanel.add(txtADate);
        appointmentPanel.add(new JLabel());
        appointmentPanel.add(btnAddAppointment);

        // Add panels
        mainPanel.add(patientPanel);
        mainPanel.add(doctorPanel);
        mainPanel.add(appointmentPanel);

        // ===== OUTPUT PANEL =====
        JPanel bottomPanel = new JPanel(new BorderLayout());

        JPanel buttonPanel = new JPanel();

        JButton btnViewPatients = new JButton("View Patients");
        JButton btnViewDoctors = new JButton("View Doctors");
        JButton btnViewAppointments = new JButton("View Appointments");

        buttonPanel.add(btnViewPatients);
        buttonPanel.add(btnViewDoctors);
        buttonPanel.add(btnViewAppointments);

        output = new JTextArea(10, 50);
        output.setEditable(false);

        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(new JScrollPane(output), BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // ================= ACTIONS =================

        // Add Patient
        btnAddPatient.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    PatientBean p = new PatientBean(
                            Integer.parseInt(txtPId.getText()),
                            txtPName.getText(),
                            Integer.parseInt(txtPAge.getText()),
                            txtPGender.getText()
                    );
                    int res = patientDao.addPatient(p);
                    output.setText(res > 0 ? "Patient Added!" : "Error!");
                } catch (Exception ex) {
                    output.setText("Invalid Patient Input!");
                }
            }
        });

        // Add Doctor
        btnAddDoctor.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    DoctorBean d = new DoctorBean(
                            Integer.parseInt(txtDId.getText()),
                            txtDName.getText(),
                            txtDSpec.getText()
                    );
                    int res = doctorDao.addDoctor(d);
                    output.setText(res > 0 ? "Doctor Added!" : "Error!");
                } catch (Exception ex) {
                    output.setText("Invalid Doctor Input!");
                }
            }
        });

        // Add Appointment
        btnAddAppointment.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    AppointmentBean a = new AppointmentBean(
                            Integer.parseInt(txtAId.getText()),
                            Integer.parseInt(txtAPId.getText()),
                            Integer.parseInt(txtADId.getText()),
                            LocalDate.parse(txtADate.getText())
                    );
                    int res = appointmentDao.addAppointment(a);
                    output.setText(res > 0 ? "Appointment Booked!" : "Error!");
                } catch (Exception ex) {
                    output.setText("Invalid Appointment Input!");
                }
            }
        });

        // View Patients
        btnViewPatients.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                output.setText("");
                List<PatientBean> list = patientDao.getAllPatients();
                for (PatientBean p : list) {
                    output.append(p + "\n");
                }
            }
        });

        // View Doctors
        btnViewDoctors.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                output.setText("");
                List<DoctorBean> list = doctorDao.getAllDoctors();
                for (DoctorBean d : list) {
                    output.append(d + "\n");
                }
            }
        });

        // View Appointments
        btnViewAppointments.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                output.setText("");
                List<AppointmentBean> list = appointmentDao.getAllAppointments();
                for (AppointmentBean a : list) {
                    output.append(a + "\n");
                }
            }
        });
    }

    public static void main(String[] args) {
        new HospitalUI().setVisible(true);
    }
}