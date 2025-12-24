package com.expensetracker.expensetracker.dto;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseDto {

    private Long id;
    private String title;
    private double amount;
    private LocalDate date;
    private Long categoryId;
    private String categoryName;
}
