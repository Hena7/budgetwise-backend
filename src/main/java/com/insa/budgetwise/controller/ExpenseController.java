    package com.insa.budgetwise.controller;


    import com.insa.budgetwise.entity.Expense;
    import com.insa.budgetwise.service.ExpenseService;
    import lombok.RequiredArgsConstructor;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;

    @RestController
    @RequestMapping("/api/expense")
    @RequiredArgsConstructor
    public class ExpenseController {
        private final ExpenseService expenseService;

        @PostMapping
        public ResponseEntity<Expense> addExpense(@RequestBody Expense expense) {
            return ResponseEntity.ok(expenseService.addExpense(expense));
        }

        @GetMapping("/user/{userId}")
        public ResponseEntity<List<Expense>> getExpenseByUserId(@PathVariable Long userId) {
            return ResponseEntity.ok(expenseService.getExpensesByUserId(userId));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<String> deleteExpense(@PathVariable Long id) {
            expenseService.deleteExpense(id);
            return ResponseEntity.ok("Expense deleted successfully!");
        }

    }
