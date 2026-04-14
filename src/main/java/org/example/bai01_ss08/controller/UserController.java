package org.example.bai01_ss08.controller;

import jakarta.validation.Valid;
import org.example.bai01_ss08.dto.AddressDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<?> updateAddress(
            @Valid @RequestBody AddressDto addressDto) {

        return ResponseEntity.ok("Cap nhat dia chi thanh cong!");
    }
}