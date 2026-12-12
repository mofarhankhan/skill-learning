package com.skillspring.model;
import jakarta.persistence.*;import java.time.LocalDateTime;
@Entity @Table(name="quiz_attempts")
public class QuizAttempt {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne public AppUser user;@ManyToOne public Quiz quiz;public int score,total;public LocalDateTime attemptedAt=LocalDateTime.now();
 protected QuizAttempt(){}
 public QuizAttempt(AppUser u,Quiz q,int s,int t){user=u;quiz=q;score=s;total=t;}
}
