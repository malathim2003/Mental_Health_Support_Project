package com.project.health.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.project.health.myEnums.Option;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
//@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Question {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="assessment_id", nullable=false)
	@JsonBackReference("assessment-question")
	private Assessment assessment;
	
	@Column(nullable=false)
	private String qns;
	
	@ElementCollection(targetClass = Option.class)
	@CollectionTable(name = "question_options", joinColumns = @JoinColumn(name = "question_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "option_value")
	private List<Option> options = new ArrayList<>();          // One question can have multiple options
	
	@OneToMany(mappedBy="question", cascade= {CascadeType.PERSIST,CascadeType.DETACH, CascadeType.MERGE}, orphanRemoval=true)
	@JsonManagedReference("question-answer")
	private List<Answer> answers = new ArrayList<>();         //Inverse side
	
}
