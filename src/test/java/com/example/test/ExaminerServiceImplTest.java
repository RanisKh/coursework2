package com.example.test;

import com.example.test.model.Question;
import com.example.test.service.ExaminerServiceImpl;
import com.example.test.service.QuestionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

import static jdk.internal.org.objectweb.asm.util.CheckClassAdapter.verify;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionService;

    private ExaminerServiceImpl examinerService;

    @BeforeEach
    void setUp (){
        examinerService = new ExaminerServiceImpl(questionService);
    }

    @Test
    void getQuestions_ValidAmount() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");
        Question q3 = new Question("Q3", "A3");
        Question q4 = new Question("Q4", "A4");
        Question q5 = new Question("Q5", "A5");

        Collection<Question> allQuestions = Arrays.asList(q1, q2, q3, q4, q5);
        when(questionService.getAll()).thenReturn(allQuestions);

        when(questionService.getRandomeQuestion())
                .thenReturn(q1, q2, q3, q4, q5);


        List<Question> result = examinerService.getQuestions(3);

        assertNotNull(result);
        assertEquals(3, result.size());

        assertEquals(3, new HashSet<>(result).size());

        verify(questionService, atLeast(3)).getRandomQuestion();
        verify(questionService, times(1)).getAll();
    }

    @Test
    void getQuestions_AllQuestions() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");
        Question q3 = new Question("Q3", "A3");

        Collection<Question> allQuestions = Arrays.asList(q1, q2, q3);
        when(questionService.getAll()).thenReturn(allQuestions);
        when(questionService.getRandomeQuestion())
                .thenReturn(q1, q2, q3, q1, q2, q3); // Цикл вопросов

        List<Question> result = examinerService.getQuestions(3);

        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals(3, new HashSet<>(result).size());
        assertTrue(result.containsAll(allQuestions));
    }

    @Test
    void getQuestions_ZeroAmount() {
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> examinerService.getQuestions(0)
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        assertTrue(exception.getMessage().contains("положительным"));

        verify(questionService, never()).getAll();
        verify(questionService, never()).getRandomQuestion();
    }

    @Test
    void getQuestions_ExactAmountAvailable() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");
        Question q3 = new Question("Q3", "A3");

        Collection<Question> allQuestions = Arrays.asList(q1, q2, q3);
        when(questionService.getAll()).thenReturn(allQuestions);
        when(questionService.getRandomeQuestion())
                .thenReturn(q1, q2, q3, q1, q2, q3); // Цикл для обеспечения уникальности

        List<Question> result = examinerService.getQuestions(3);

        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals(3, new HashSet<>(result).size());
        assertTrue(result.containsAll(allQuestions));
    }

    @Test
    void getQuestions_SingleQuestionRequest() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");
        Question q3 = new Question("Q3", "A3");

        Collection<Question> allQuestions = Arrays.asList(q1, q2, q3);
        when(questionService.getAll()).thenReturn(allQuestions);
        when(questionService.getRandomeQuestion()).thenReturn(q2);

        List<Question> result = examinerService.getQuestions(1);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(q2, result.get(0));

        verify(questionService, times(1)).getRandomQuestion();
    }
}
