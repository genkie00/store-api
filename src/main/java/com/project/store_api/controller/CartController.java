package com.project.store_api.controller;

import com.project.store_api.dto.request.CartRequestDto;
import com.project.store_api.dto.response.CartResponseDto;
import com.project.store_api.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<CartResponseDto> getCartItems(Authentication authentication) {
        return ResponseEntity.ok(cartService.getItems(authentication.getName()));
    }

    @PostMapping
    public ResponseEntity<CartResponseDto> addCartItem(Authentication authentication,
                                                       @Valid @RequestBody CartRequestDto requestDto) {
        return ResponseEntity.ok(cartService.addItem(authentication.getName(), requestDto));
    }

    @PutMapping
    public ResponseEntity<CartResponseDto> updateCartItem(Authentication authentication,
                                                          @Valid @RequestBody CartRequestDto requestDto) {
        return ResponseEntity.ok(cartService.updateItem(authentication.getName(), requestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(Authentication authentication, @PathVariable Long id) {
        cartService.deleteItem(authentication.getName(), id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllItems(Authentication authentication) {
        cartService.deleteAllItems(authentication.getName());
        return ResponseEntity.ok().build();
    }

}
