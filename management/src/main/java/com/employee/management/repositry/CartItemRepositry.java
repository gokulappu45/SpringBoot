package com.employee.management.repositry;

import com.employee.management.model.Cartitem;
import com.employee.management.model.Product;
import com.employee.management.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepositry extends JpaRepository<Cartitem,Long> {
    Cartitem findByStudentAndProduct(Student student, Product product);

    void deleteByStudentIdAndProductId(Student student, Product product);

    List<Cartitem> findByStudent(Student student);
}
