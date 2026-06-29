package com.enterprise.studentmanagement.controller.rest;

import com.enterprise.studentmanagement.dto.fee.FeeRequest;
import com.enterprise.studentmanagement.dto.fee.FeeResponse;
import com.enterprise.studentmanagement.service.FeeService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/fees")
@RequiredArgsConstructor
public class FeeController {

    private final FeeService feeService;

    @PostMapping
    public ResponseEntity<FeeResponse> addPayment(@Valid @RequestBody FeeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(feeService.addPayment(request));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<FeeResponse>> getByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(feeService.getByStudent(studentId));
    }
}
