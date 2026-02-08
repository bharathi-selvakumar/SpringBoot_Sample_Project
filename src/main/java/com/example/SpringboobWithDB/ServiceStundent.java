package com.example.SpringboobWithDB;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ServiceStundent {
    @Autowired
    private StudentRepo repo;

    public List<StudentEnity> getdata(){
        List<StudentEnity> student =repo.findAll();
        if(student.isEmpty()){
            return new ArrayList<>();
        }
        return student;
    }

    public StudentEnity getUser(int roll){
        return repo.findById(roll).orElse(null);
    }

    public void UploadData(StudentEnity st){
        repo.save(st);
    }

    public StudentEnity UpdateData(StudentEnity st,int roll){
        Optional<StudentEnity> datast=repo.findById(roll);
        if(datast.isEmpty()){
            return null;
        }
        StudentEnity student=datast.get();
        student.setCity(st.getCity());
        student.setName(st.getName());
        return repo.save(student);
    }

    public boolean deletedata(int roll){
        if(!repo.existsById(roll)){
            return  false;
        }
        repo.deleteById(roll);
        return true;
    }

    public void UloadAlluser(List<StudentEnity> student){
        repo.saveAll(student);
    }
}
