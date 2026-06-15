package com.employee.management.service;

import com.employee.management.dto.AddressDTO;
import com.employee.management.dto.StudentRequest;
import com.employee.management.dto.StudentResponse;
import com.employee.management.model.Address;
import com.employee.management.model.Student;
import com.employee.management.repositry.StudentRepositry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepositry studentRepositry;

    public List<StudentResponse> getAllStudent(){
        return studentRepositry.findAll().stream().map(this::mapToUserResponse).collect(Collectors.toList());
    }
    public String addStudent(Student s){
        studentRepositry.save(s);
        return "Added Successfully";
    }
    public StudentResponse getStudent(Long id){
            return studentRepositry.findById(id).map(this::mapToUserResponse).orElse(null);
    }

    public StudentResponse updateStudent(Long id, Student s1) {
        Student student = studentRepositry.findById(id).orElse(null);
        if(student==null){
             return  null;
        }
        student.setFirstName(s1.getFirstName());
        student.setLastName(s1.getLastName());
        student.setAddress(s1.getAddress());
        student.setEmail(s1.getEmail());
        student.setPhone(s1.getPhone());
        student.setId(s1.getId());
        if (student.getAddress() != null) {
            Address address = new Address();

            address.setId(student.getAddress().getId());
            address.setStreet(student.getAddress().getStreet());
            address.setCity(student.getAddress().getCity());
            address.setState(student.getAddress().getState());
            address.setCountry(student.getAddress().getCountry());
            address.setZipcode(student.getAddress().getZipcode());

            student.setAddress(address);
        }
        studentRepositry.save(student);
        return mapToUserResponse(student);



    }


    public boolean deleteStudent(Long id) {
        if(studentRepositry.existsById(id)){
            studentRepositry.deleteById(id);
            return true;
        }
        return false;
    }

    private StudentResponse mapToUserResponse(Student s){
        StudentResponse response = new StudentResponse();
        response.setId(s.getId());
        response.setFirstName(s.getFirstName());
        response.setLastName(s.getLastName());
        response.setPhone(s.getPhone());
        response.setEmail(s.getEmail());
        if(s.getAddress() != null){
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setId(s.getAddress().getId());
            addressDTO.setCity(s.getAddress().getCity());
            addressDTO.setCountry(s.getAddress().getCountry());
            addressDTO.setStreet(s.getAddress().getStreet());
            addressDTO.setState(s.getAddress().getState());
            addressDTO.setZipcode(s.getAddress().getZipcode());
            response.setAddress(addressDTO);
        }
        return response;
    }
    private Student mapToUserRequest(StudentRequest request) {
        Student student = new Student();

        student.setId(request.getId());
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setPhone(request.getPhone());
        student.setEmail(request.getEmail());
        if (request.getAddress() != null) {
            Address address = new Address();

            address.setId(request.getAddress().getId());
            address.setStreet(request.getAddress().getStreet());
            address.setCity(request.getAddress().getCity());
            address.setState(request.getAddress().getState());
            address.setCountry(request.getAddress().getCountry());
            address.setZipcode(request.getAddress().getZipcode());

            student.setAddress(address);
        }

        return student;
    }
}
