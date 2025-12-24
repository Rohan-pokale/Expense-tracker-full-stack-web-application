package com.expensetracker.expensetracker.repository;
import com.expensetracker.expensetracker.entity.Expense;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    @Query("""
           SELECT e.category.name, SUM(e.amount)
           FROM Expense e
           GROUP BY e.category.name
           """)
    List<Object[]> getCategoryWiseTotal();

    @Query("""
           SELECT SUM(e.amount)
           FROM Expense e
           WHERE MONTH(e.date)=:month AND YEAR(e.date)=:year
           """)
    Double getMonthlyTotal(int month, int year);
    Page<Expense> findByDateBetween(LocalDate start, LocalDate end, Pageable pageable);
}
