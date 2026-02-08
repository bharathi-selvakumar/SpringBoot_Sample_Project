package com.example.SpringboobWithDB;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RestController
@RequestMapping("/api")
public class ControllerStudent {
    @Autowired
    private ServiceStundent service;


    @GetMapping("/AllData")
    public ResponseEntity<?> alldata(){
        List<StudentEnity> student=service.getdata();
        if(student.isEmpty()){
            return ResponseEntity.status(404).body("There is No Data ");
        }
        return ResponseEntity.ok(student);
    }
    @GetMapping("/getUser/{roll}")
    public ResponseEntity<?> GetUser(@PathVariable("roll") int rollno){
       StudentEnity st= service.getUser(rollno);
       if(st==null){
           return ResponseEntity.status(404).body("The Student is not exist");
       }
       return ResponseEntity.ok(st);
    }

    @PostMapping("/upload")
    public ResponseEntity<?> UploadData(@RequestBody StudentEnity st){
        service.UploadData(st);
        return ResponseEntity.ok("The data is Uploaded");
    }

    @PostMapping("/uploadMultipleUser")
    public ResponseEntity<?> UploadAllData(@RequestBody List<StudentEnity> students){
        service.UloadAlluser(students);
        return ResponseEntity.ok("The Data All are Uplaoded");
    }

    @PutMapping("update/{roll}")
    public ResponseEntity<?> UpdataData(@RequestBody StudentEnity st ,  @PathVariable("roll") int roll){
        if((service.UpdateData(st ,roll))==null){
           return ResponseEntity.status(404).body("the User is not found");
        }
        service.UpdateData(st,roll);
        return ResponseEntity.ok("Data is Updated");
    }

    @DeleteMapping("/deleteData/{roll}")
    public String DeleteData(@PathVariable("roll") int roll){
        if(service.deletedata(roll)){
            return "The Roll No :"+ roll+" Deleted";
        }
        return "The User is not exist";
    }
}
