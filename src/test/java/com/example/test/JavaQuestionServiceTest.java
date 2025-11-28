package com.example.test;

import com.example.test.model.Question;
import com.example.test.service.JavaQuestionsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class JavaQuestionServiceTest {
    private JavaQuestionsService javaQuestionsService;

    @BeforeEach
    void setUp(){
        javaQuestionsService= new JavaQuestionsService();
    }

    @Test
    void add_WithStringParams() {

        String questionText = "Что такое Java?";
        String answerText = "Язык программирования";

        Question result = javaQuestionsService.add(questionText,answerText);

        assertNotNull(result);
        assertEquals(questionText, result.getQuestion());
        assertEquals(answerText, result.getAnswer());
        assertTrue(javaQuestionsService.getAll().contains(result));
    }

    @Test
    void add_WithQuestionObject() {

        Question question = new Question("Что такое JVM?", "Виртуальная машина Java");

        Question result = javaQuestionsService.add(question);

        assertNotNull(result);
        assertEquals(question, result);
        assertTrue(javaQuestionsService.getAll().contains(question));
    }

    @Test
    void remove_ExistingQuestion() {

        Question question = new Question("Что такое Java?", "Язык программирования");
        javaQuestionsService.add(question);

        Question removed = javaQuestionsService.remove(question);

        assertNotNull(removed);
        assertEquals(question, removed);
        assertFalse(javaQuestionsService.getAll().contains(question));
        assertEquals(0, javaQuestionsService.getAll().size());
    }

    @Test
    void remove_NonExistingQuestion() {

        Question question = new Question("Что такое Java?", "Язык программирования");

        Question removed = javaQuestionsService.remove(question);

        assertNull(removed);
    }

    @Test
    void getAll_WithQuestions() {

        javaQuestionsService.add("Q1", "A1");
        javaQuestionsService.add("Q2", "A2");

        Collection<Question> result = javaQuestionsService.getAll();

        assertNotNull(result);
        assertEquals(2, result.size());

        assertThrows(UnsupportedOperationException.class, () -> result.add(new Question("Q3", "A3")));
    }

    @Test
    void getRandomQuestion_WhenEmpty() {

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> javaQuestionsService.getRandomeQuestion()
        );

        assertEquals("В хранилище нет вопросов", exception.getMessage());
    }

    @Test
    void getRandomQuestion_WithMultipleQuestions() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");
        Question q3 = new Question("Q3", "A3");

        javaQuestionsService.add(q1);
        javaQuestionsService.add(q2);
        javaQuestionsService.add(q3);

        int q1Count = 0, q2Count = 0, q3Count = 0;
        final int attempts = 100;

        for (int i = 0; i < attempts; i++) {
            Question random = javaQuestionsService.getRandomeQuestion();
            if (random.equals(q1)) q1Count++;
            else if (random.equals(q2)) q2Count++;
            else if (random.equals(q3)) q3Count++;
        }

        assertTrue(q1Count > 0, "Q1 должен возвращаться случайно");
        assertTrue(q2Count > 0, "Q2 должен возвращаться случайно");
        assertTrue(q3Count > 0, "Q3 должен возвращаться случайно");

        assertEquals(attempts, q1Count + q2Count + q3Count);
    }
}
