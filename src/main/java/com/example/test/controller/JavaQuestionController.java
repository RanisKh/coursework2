package com.example.test.controller;


import com.example.test.QuestionNotFoundException;
import com.example.test.model.Question;
import com.example.test.service.JavaQuestionsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequestMapping("exam/java")
public class JavaQuestionController {

    private final JavaQuestionsService javaQuestionsService;

    public JavaQuestionController(JavaQuestionsService javaQuestionsService) {
        this.javaQuestionsService = javaQuestionsService;
    }

    @GetMapping("/add")
    public Question addQuestion(
            @RequestParam String question,
            @RequestParam String answer
    ){
        return javaQuestionsService.add(question, answer);
    }

    @GetMapping("/remove")
    public Question removeQuestion(
            @RequestParam String question,
            @RequestParam String answer
    ){
        Question questionToRemove = new Question(question, answer);
        Question removed = javaQuestionsService.remove(questionToRemove);

        if ( removed == null){
            throw new QuestionNotFoundException("Question didn't found" + question);
        }
        return removed;
    }

    @GetMapping
    public Collection<Question> getAllQuestion(){
        return javaQuestionsService.getAll();
    }
}
