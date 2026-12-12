package com.skillspring.service;
import com.skillspring.model.*;import com.skillspring.repo.*;import org.springframework.stereotype.Service;import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.*;
@Service
public class PlatformService {
 public final UserRepo users;public final PathRepo paths;public final LessonRepo lessons;public final ProgressRepo progress;public final NoteRepo notes;public final DiscussionRepo discussions;public final QuizRepo quizzes;public final QuestionRepo questions;public final AttemptRepo attempts;
 PlatformService(UserRepo u,PathRepo p,LessonRepo l,ProgressRepo pr,NoteRepo n,DiscussionRepo d,QuizRepo q,QuestionRepo qs,AttemptRepo a){users=u;paths=p;lessons=l;progress=pr;notes=n;discussions=d;quizzes=q;questions=qs;attempts=a;}
 public AppUser user(String email){return users.findByEmail(email).orElseThrow();}
}
