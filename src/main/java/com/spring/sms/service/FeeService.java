package com.spring.sms.service;

import com.spring.sms.model.Fee;
import com.spring.sms.model.Student;
import com.spring.sms.repository.FeeRepository;
import com.spring.sms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FeeService {

    @Autowired
    private FeeRepository repository;

    @Autowired
    private StudentRepository studentRepository;

    public Fee createFee(Fee fee, Long studentId) {
        if (studentId != null) {
            Student s = studentRepository.findById(studentId).orElse(null);
            fee.setStudent(s);
        } else {
            fee.setStudent(null);
        }
        if (fee.getPaymentDate() == null) fee.setPaymentDate(LocalDate.now());
        return repository.save(fee);
    }

    public List<Fee> getAllFees() {
        return repository.findAll();
    }

    public Fee getFeeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Fee> getFeesByStudentId(Long studentId) {
        return repository.findByStudentId(studentId);
    }

    public Fee updateFee(Long id, Fee updated, Long studentId) {
        Fee existing = repository.findById(id).orElse(null);
        if (existing == null) return null;

        if (studentId != null) {
            Student s = studentRepository.findById(studentId).orElse(null);
            existing.setStudent(s);
        }
        existing.setAmountPaid(updated.getAmountPaid());
        existing.setDueAmount(updated.getDueAmount());
        existing.setPaymentDate(updated.getPaymentDate() != null ? updated.getPaymentDate() : existing.getPaymentDate());
        existing.setStatus(updated.getStatus());

        return repository.save(existing);
    }

    public void deleteFee(Long id) {
        repository.deleteById(id);
    }
}
