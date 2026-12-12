package com.skillspring.model;
import jakarta.persistence.*;
@Entity @Table(name="quizzes")
public class Quiz {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne public LearningPath path;public String title;
 protected Quiz(){}
 public Quiz(LearningPath p,String t){path=p;title=t;}
}
