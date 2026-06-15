package com.employee.management.service;

import com.employee.management.dto.CartItemRequest;
import com.employee.management.model.Cartitem;
import com.employee.management.model.Product;
import com.employee.management.model.Student;
import com.employee.management.repositry.CartItemRepositry;
import com.employee.management.repositry.ProductRepositry;
import com.employee.management.repositry.StudentRepositry;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class CartService {
    private final ProductRepositry productRepository;
    private final StudentRepositry studentRepository;
    private final CartItemRepositry cartItemRepository;

    public Boolean addToCart(String studentId, CartItemRequest request) {
        Optional<Product> productOpt=productRepository.findById(request.getProduct().getId());
        if (productOpt.isEmpty()){
            return false;
        }
        Product product=productOpt.get();
        if(product.getStockQuantity()<request.getQuantity()){
            return false;
        }
        Optional<Student> studentOpt=studentRepository.findById(Long.valueOf(studentId));
        if(studentOpt.isEmpty()){
            return false;
        }
        Student student=studentOpt.get();
        Cartitem existingCartItem = cartItemRepository.findByStudentAndProduct(student, product);
        if(existingCartItem!=null){
            existingCartItem.setQuantity(existingCartItem.getQuantity()+ request.getQuantity());
            existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
            cartItemRepository.save(existingCartItem);
        }
        else{
            Cartitem cartItem=new Cartitem();
            cartItem.setStudent(student);
            cartItem.setProduct(product);
            cartItem.setQuantity(request.getQuantity());
            cartItem.setPrice(product.getPrice()
                    .multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
            cartItemRepository.save(existingCartItem);

        }
        return true;
    }

    public boolean deleteItemFromCart(String studentId, Long productId) {
        Optional<Product> productOpt = productRepository.findById(productId);
        Optional<Student> studentOpt = studentRepository.findById(Long.valueOf(studentId));
        if(productOpt.isPresent() && studentOpt.isPresent()){
            cartItemRepository.deleteByStudentIdAndProductId(studentOpt.get(),productOpt.get());
            return true;
        }
        return false;
    }
    public List<Cartitem> getCart(String studentId){
        return studentRepository.findById(Long.valueOf(studentId))
                .map(cartItemRepository::findByStudent)
                .orElseGet(List::of);
    }
}