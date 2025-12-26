package com.project.health.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.project.health.exception.QuestionNotFoundException;
import com.project.health.model.Assessment;
import com.project.health.model.Question;
import com.project.health.myEnums.Option;
import com.project.health.repository.QuestionRepository;

@Service
public class QuestionService {
	
	private QuestionRepository questionRepo;
	
	public QuestionService(QuestionRepository questionRepo) {
		this.questionRepo = questionRepo;
	}
	
	//getAll
	public List<Question> getAllQuestions(){
		return questionRepo.findAll();
	}
	
	//getById
	public Question getQuestionById(Long id) {
		Optional<Question> found = questionRepo.findById(id);
		if(found.isPresent()) {
			return found.get();
		}
		else {
			throw new QuestionNotFoundException(id);
		}
	}
	
	//create
	public Question createQuestion(Question question) {
		if(question.getAnswers()!=null) {
			throw new RuntimeException("Answer should not be given when creating Question");
		}
		if(question.getOptions()==null || question.getOptions().isEmpty()) {
			throw new RuntimeException("Options should be provided when creating Question");
		}
		return questionRepo.save(question);
	}
	
	//update
	public Question updateQuestion(Long id, Question question) {
		Question found = getQuestionById(id);
		if(question.getQns()!=null) {
			found.setQns(question.getQns());
		}
		if(question.getOptions() != null && !question.getOptions().isEmpty()) {
		    found.setOptions(question.getOptions());
		}
		if(question.getAssessment()!=null) {
			found.setAssessment(question.getAssessment());
		}
		if(question.getAnswers()!=null) {
			throw new RuntimeException("Answer should not be updated via Question updation");
		}
		questionRepo.save(found);
		return found;
	}
	
	//delete
	public void deleteQuestion(Long id) {
	    if(!questionRepo.existsById(id)) {
		    throw new QuestionNotFoundException(id);
		}
		questionRepo.deleteById(id);
	}
}