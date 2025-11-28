package com.example.test.service;

import com.example.test.model.Question;

import java.util.*;

public class JavaQuestionsService implements QuestionService {

    private final Set<Question> questions = new HashSet<>();
    private final Random random = new Random();

    @Override
    public Question add(String question, String answer) {
        Question newQuestion = new Question(question,answer);
        questions.add(newQuestion);
        return newQuestion;
    }

    @Override
    public Question add(Question question) {
        questions.add(question);
        return question;
    }

    @Override
    public Question remove(Question question) {
        if (questions.remove(question)){
            return question;
        }
        return null;
    }

    @Override
    public Question getRandomeQuestion() {
        if (questions.isEmpty()){
            throw new IllegalArgumentException("There is no questions");
        }
        List<Question> questionList = new ArrayList<>(questions);

        int randomIndex = random.nextInt(questionList.size());

        return questionList.get(randomIndex) ;
    }

    @Override
    public Collection<Question> getAll() {
        return Collections.unmodifiableCollection(questions);
    }
}
