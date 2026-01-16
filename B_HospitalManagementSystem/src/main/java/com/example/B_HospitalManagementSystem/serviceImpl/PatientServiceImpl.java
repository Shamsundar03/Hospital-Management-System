package com.example.B_HospitalManagementSystem.serviceImpl;

import com.example.B_HospitalManagementSystem.entity.Patient;
import com.example.B_HospitalManagementSystem.exceptionHandler.PatientNotFoundException;
import com.example.B_HospitalManagementSystem.repository.PatientRepo;
import com.example.B_HospitalManagementSystem.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
    public class PatientServiceImpl implements  PatientService{

    @Autowired
    private PatientRepo patientRepo;

    @Override
    public Patient savePatient(Patient patient){
        Patient newPatient = patientRepo.save(patient);
        System.err.println("Patient saved Successfully");
        return newPatient;
    }

    @Override
    public  List<Patient> getAllPatientList(){
        List<Patient> allPatient = patientRepo.findAll();
        return allPatient;
    }

    @Override
    public Patient getPatientById(int id){
        Patient patientById = patientRepo.findById(id).orElseThrow(
                ()->new PatientNotFoundException("Patient is not available with id : " +id));
        return  patientById;
    }
    @Override
    public String deletePatientById(int id){
        patientRepo.deleteById(id);
        String msg = "Patient deleted with id : " + id;
        return msg;
    }

    @Override
    public  Patient updatePatient(int id, Patient patient){
        //get object from database which need to be updated [get by id]
        Patient patientFromDb = patientRepo.findById(id).orElseThrow(()-> new IllegalArgumentException());

        //update patientFromDb with new values
        patientFromDb.setPatientName(patient.getPatientName());
        patientFromDb.setAge(patient.getAge());
        patientFromDb.setMobileNo((patient.getMobileNo()));

        //save object to db
        Patient updatedPatient = patientRepo.save(patientFromDb);

        return updatedPatient;

    }
}
