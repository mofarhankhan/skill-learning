package com.skillspring.model;
import jakarta.persistence.*;
@Entity @Table(name="app_users")
public class AppUser {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(unique=true,nullable=false) public String email;
 @Column(nullable=false) public String password;
 @Column(nullable=false) public String displayName;
 public String role="LEARNER";
 protected AppUser(){}
 public AppUser(String n,String e,String p){displayName=n;email=e;password=p;}
}
