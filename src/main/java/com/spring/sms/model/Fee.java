package com.spring.sms.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "fees")
public class Fee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // which student this fee belongs to
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    // amount paid in this transaction
    private Double amountPaid;

    // remaining due amount after this payment
    private Double dueAmount;

    // payment date
    private LocalDate paymentDate;

    // e.g., "PAID", "PARTIAL", "DUE"
    private String status;

    public Fee() {}

    public Fee(Student student, Double amountPaid, Double dueAmount, LocalDate paymentDate, String status) {
        this.student = student;
        this.amountPaid = amountPaid;
        this.dueAmount = dueAmount;
        this.paymentDate = paymentDate;
        this.status = status;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Double getAmountPaid() { return amountPaid; }
    public void setAmountPaid(Double amountPaid) { this.amountPaid = amountPaid; }

    public Double getDueAmount() { return dueAmount; }
    public void setDueAmount(Double dueAmount) { this.dueAmount = dueAmount; }

    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
