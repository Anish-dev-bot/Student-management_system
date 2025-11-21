package com.spring.sms.controller;

import com.spring.sms.model.Fee;
import com.spring.sms.service.FeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/fees")
public class FeeController {

    @Autowired
    private FeeService service;

    @PostMapping
    public ResponseEntity<Fee> create(@RequestBody Fee fee, @RequestParam(required = false) Long studentId) {
        Fee saved = service.createFee(fee, studentId);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<Fee>> getAll() {
        return ResponseEntity.ok(service.getAllFees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fee> getById(@PathVariable Long id) {
        Fee f = service.getFeeById(id);
        if (f == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(f);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Fee>> getByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(service.getFeesByStudentId(studentId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fee> update(@PathVariable Long id,
                                      @RequestBody Fee fee,
                                      @RequestParam(required = false) Long studentId) {
        Fee updated = service.updateFee(id, fee, studentId);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteFee(id);
        return ResponseEntity.noContent().build();
    }
}
