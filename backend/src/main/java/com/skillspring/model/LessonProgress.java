package com.skillspring.model;
import jakarta.persistence.*;import java.time.LocalDateTime;
@Entity @Table(name="lesson_progress",uniqueConstraints=@UniqueConstraint(columnNames={"user_id","lesson_id"}))
public class LessonProgress {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne(optional=false) @JoinColumn(name="user_id") public AppUser user;
 @ManyToOne(optional=false) @JoinColumn(name="lesson_id") public Lesson lesson;
 public boolean completed=true; public LocalDateTime completedAt=LocalDateTime.now();
 protected LessonProgress(){}
 public LessonProgress(AppUser u,Lesson l){user=u;lesson=l;}
}
