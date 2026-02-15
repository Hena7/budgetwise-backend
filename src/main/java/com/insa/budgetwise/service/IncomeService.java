package com.insa.budgetwise.service;

import com.insa.budgetwise.entity.Income;
import com.insa.budgetwise.repository.IncomeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IncomeService {
    private final IncomeRepository incomeRepository;

    public Income addIncome(Income income) {
        return incomeRepository.save(income);
    }

    public List<Income> getIncomesByUserId(Long userId) {
        return incomeRepository.findByUserId(userId);
    }

    public void deleteIncome(Long id) {
        incomeRepository.deleteById(id);
    }
}
