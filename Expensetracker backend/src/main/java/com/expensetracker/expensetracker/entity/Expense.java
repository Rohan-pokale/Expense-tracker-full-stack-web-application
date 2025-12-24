package com.expensetracker.expensetracker.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private double amount;
    private LocalDate date=LocalDate.now();

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
