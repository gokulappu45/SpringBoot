package com.employee.management.controller;


import com.employee.management.dto.CartItemRequest;
import com.employee.management.model.Cartitem;
import com.employee.management.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carts")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @PostMapping("")
    public ResponseEntity<String> addTOCart(@RequestHeader("X-Student-ID") String studentId,
                                            @RequestBody CartItemRequest cartItemRequest){
        if(!cartService.addToCart(studentId,cartItemRequest)){
            return ResponseEntity.badRequest().body("Product is Out of Stock or User not Found");

        }
        return ResponseEntity.status(HttpStatus.CREATED).build();

    }
    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Void> removeFromCart(@RequestHeader("X-Student-ID") String studentId,
                                               @PathVariable Long productId){
        boolean deleted = cartService.deleteItemFromCart(studentId,productId);
        return deleted  ?  ResponseEntity.noContent().build()  : ResponseEntity.notFound().build();
    }
    @GetMapping()
    public ResponseEntity<List<Cartitem>> getCart(@RequestHeader("X-Student-ID") String studentId){
        return ResponseEntity.ok(cartService.getCart(studentId));
    }
}
