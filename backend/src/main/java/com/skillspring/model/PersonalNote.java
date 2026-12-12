package com.skillspring.model;
import jakarta.persistence.*;import java.time.LocalDateTime;
@Entity @Table(name="personal_notes")
public class PersonalNote {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne(optional=false) @JoinColumn(name="user_id") public AppUser user;
 public String title,tag;@Column(length=10000) public String body;public LocalDateTime updatedAt=LocalDateTime.now();
 protected PersonalNote(){}
 public PersonalNote(AppUser u,String t,String b,String g){user=u;title=t;body=b;tag=g;}
}
