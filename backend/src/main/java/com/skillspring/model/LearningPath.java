package com.skillspring.model;
import jakarta.persistence.*;
@Entity @Table(name="learning_paths")
public class LearningPath {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public String title;
 @Column(length=1200) public String description;
 public String topic,level,duration,accent,iconName;
 protected LearningPath(){}
 public LearningPath(String t,String d,String topic,String level,String duration,String accent,String icon){title=t;description=d;this.topic=topic;this.level=level;this.duration=duration;this.accent=accent;iconName=icon;}
}
