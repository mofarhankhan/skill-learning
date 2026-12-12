package com.skillspring.model;
import jakarta.persistence.*;import java.time.LocalDateTime;
@Entity @Table(name="discussion_posts")
public class DiscussionPost {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne(optional=false) @JoinColumn(name="user_id") public AppUser user;
 public String title;@Column(length=4000) public String body;public String topic;public LocalDateTime createdAt=LocalDateTime.now();
 protected DiscussionPost(){}
 public DiscussionPost(AppUser u,String t,String b,String g){user=u;title=t;body=b;topic=g;}
}
