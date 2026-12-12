package com.skillspring.model;
import jakarta.persistence.*;
@Entity @Table(name="lessons")
public class Lesson {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne(optional=false) public LearningPath path;
 public String title; public Integer position,minutes;
 @Column(length=12000) public String content;
 protected Lesson(){}
 public Lesson(LearningPath p,String t,int pos,int mins,String c){path=p;title=t;position=pos;minutes=mins;content=c;}
}
