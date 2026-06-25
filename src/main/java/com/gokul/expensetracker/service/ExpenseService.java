package com.gokul.expensetracker.service;

import com.gokul.expensetracker.dto.ExpenseRequest;
import com.gokul.expensetracker.entity.Expense;
import com.gokul.expensetracker.entity.User;
import com.gokul.expensetracker.repository.ExpenseRepository;
import com.gokul.expensetracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    private User getCurrentUser(
            Authentication authentication
    ) {

        String email =
                authentication.getName();

        return userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User Not Found"
                        ));
    }

    public Expense addExpense(
            ExpenseRequest request,
            Authentication authentication
    ) {

        User user =
                getCurrentUser(authentication);

        Expense expense =
                Expense.builder()
                        .title(request.getTitle())
                        .amount(request.getAmount())
                        .category(request.getCategory())
                        .description(request.getDescription())
                        .date(request.getDate())
                        .user(user)
                        .build();

        return expenseRepository.save(expense);
    }

    public List<Expense> getMyExpenses(
            Authentication authentication
    ) {

        User user =
                getCurrentUser(authentication);

        return expenseRepository
                .findByUser(user);
    }

    public Expense updateExpense(
            Long id,
            ExpenseRequest request,
            Authentication authentication
    ) {

        User user =
                getCurrentUser(authentication);

        Expense expense =
                expenseRepository
                        .findByIdAndUser(id, user)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Expense Not Found"
                                ));

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setDescription(request.getDescription());
        expense.setDate(request.getDate());

        return expenseRepository.save(expense);
    }

    public String deleteExpense(
            Long id,
            Authentication authentication
    ) {

        User user =
                getCurrentUser(authentication);

        Expense expense =
                expenseRepository
                        .findByIdAndUser(id, user)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Expense Not Found"
                                ));

        expenseRepository.delete(expense);

        return "Expense Deleted Successfully";
    }
}