package com.example.B_HospitalManagementSystem.service;

import com.example.B_HospitalManagementSystem.entity.Patient;

import java.util.List;

public interface PatientService {

    Patient savePatient(Patient patient);

    List<Patient> getAllPatientList();

    Patient getPatientById(int id);

    String deletePatientById(int id);

    Patient updatePatient(int id, Patient patient);
}
