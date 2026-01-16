package com.example.B_HospitalManagementSystem.controller;

import com.example.B_HospitalManagementSystem.entity.Patient;
import com.example.B_HospitalManagementSystem.service.PatientService;
import com.example.B_HospitalManagementSystem.serviceImpl.PatientServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    PatientService patientService;

    @PostMapping("/save")
    public ResponseEntity<Patient> insertPatient(@RequestBody Patient patient){
        Patient savePatient = patientService.savePatient(patient);
        return  new ResponseEntity<>(savePatient, HttpStatus.CREATED);
    }

    @GetMapping("/getAllPatient")
    public ResponseEntity<List<Patient>> getAllPatient(){
        List<Patient> allPatientList = patientService.getAllPatientList();
        return  new ResponseEntity<>(allPatientList,HttpStatus.FOUND);
    }
    @GetMapping("getPatientById/{id}")
    public  ResponseEntity<Patient> getPatientById(@PathVariable ("id") int id){
        Patient patientById = patientService.getPatientById(id);
        return new ResponseEntity<>(patientById,HttpStatus.FOUND);
    }
    @DeleteMapping("deletePatientById/{id}")
    public ResponseEntity<String> deletePatientById(@PathVariable ("id") int id){
        String msg = patientService.deletePatientById(id);
        return  new ResponseEntity<>(msg,HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable ("id") int id,@RequestBody  Patient patient){
        Patient updatePatient = patientService.updatePatient(id,patient);
        return  new ResponseEntity<>(updatePatient,HttpStatus.OK);
    }

}
