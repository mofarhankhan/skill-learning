package com.skillspring.model;
import jakarta.persistence.*;
@Entity @Table(name="quiz_questions")
public class QuizQuestion {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne public Quiz quiz;public String prompt,a,b,c,d,answer;
 protected QuizQuestion(){}
 public QuizQuestion(Quiz q,String p,String a,String b,String c,String d,String ans){quiz=q;prompt=p;this.a=a;this.b=b;this.c=c;this.d=d;answer=ans;}
}
