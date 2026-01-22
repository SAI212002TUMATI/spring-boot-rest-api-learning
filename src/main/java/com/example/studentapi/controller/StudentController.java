 package com.example.studentapi.controller;
import com.example.studentapi.model.Student;
import org.springframework.web.bind.annotation.*;
import java.util.*;



@RestController
@RequestMapping("/students")
public class StudentController {
    private List<Student> students = new ArrayList<>();
    public StudentController(){
        students.add(new Student(1,"sai",22));
        students.add(new Student(2,"goutham",23));
    }
    @GetMapping
     public List<Student> getAllStudents() {
    return students;
    }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id){
        for (Student s: students){
            if(s.getId()==id)
            return s;
        }
        return null;

    }
    @PostMapping
    public String addStudent(@RequestBody Student student){
        students.add(student);
        return "student added successfully";
    }
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student student){
        for (Student s:students){
            if(s.getId() == id) {
                s.setName(student.getName());
                s.setAge(student.getAge());
                return "student updated successfully";
            }
        }
        return "student not found";
    }
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id){
        students.removeIf(s->s.getId()==id);
        return"student deleted successfully";
    }
    
    }
    
   
    
    

