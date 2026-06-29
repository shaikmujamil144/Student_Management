package com.enterprise.studentmanagement.controller.rest;

import com.enterprise.studentmanagement.dto.marks.MarkRequest;
import com.enterprise.studentmanagement.dto.marks.MarkResponse;
import com.enterprise.studentmanagement.service.MarkService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/marks")
@RequiredArgsConstructor
public class MarkController {

    private final MarkService markService;

    @PostMapping
    public ResponseEntity<MarkResponse> add(@Valid @RequestBody MarkRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(markService.add(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MarkResponse> update(@PathVariable Long id, @Valid @RequestBody MarkRequest request) {
        return ResponseEntity.ok(markService.update(id, request));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<MarkResponse>> getByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(markService.getByStudent(studentId));
    }
}
