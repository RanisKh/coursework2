package com.example.test.service;

import com.example.test.model.Question;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

public class ExaminerServiceImpl implements ExaminerService{
    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public List<Question> getQuestions(int amount) {
        if (amount <= 0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Количество вопросов должно быть положительным числом");
        }
        Collection<Question> allQuestions = questionService.getAll();
        int totalQuestions = allQuestions.size();

        if (amount > totalQuestions){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, String.format("Запрошено %d вопросов, но доступно только %d", amount, totalQuestions));
        }

        Set<Question> uniqueQuestions = new HashSet<>();
        Random random = new Random();

        while (uniqueQuestions.size() < amount){
            Question randomQuestions = questionService.getRandomeQuestion();
            uniqueQuestions.add(randomQuestions);
        }
        return new ArrayList<>(uniqueQuestions);
    }
}
