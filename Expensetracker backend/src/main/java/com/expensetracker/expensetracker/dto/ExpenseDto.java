package com.expensetracker.expensetracker.dto;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseDto {

    private String title;
    private double amount;
    private Long categoryId;
    private String categoryName;
}
