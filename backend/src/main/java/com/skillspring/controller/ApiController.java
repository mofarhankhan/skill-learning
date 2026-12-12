package com.skillspring.controller;
import com.skillspring.model.*;import com.skillspring.repo.*;import com.skillspring.security.JwtService;
import org.springframework.web.bind.annotation.*;import org.springframework.security.authentication.*;import org.springframework.security.core.Authentication;import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.HttpStatus;import org.springframework.web.server.ResponseStatusException;
import java.util.*;
@RestController
class ApiController {
 final UserRepo users;final PathRepo paths;final LessonRepo lessons;final ProgressRepo progress;final NoteRepo notes;final DiscussionRepo discussions;final QuizRepo quizzes;final QuestionRepo questions;final AttemptRepo attempts;final AuthenticationManager auth;final JwtService jwt;
 ApiController(UserRepo u,PathRepo p,LessonRepo l,ProgressRepo pr,NoteRepo n,DiscussionRepo d,QuizRepo q,QuestionRepo qs,AttemptRepo a,AuthenticationManager am,JwtService j){users=u;paths=p;lessons=l;progress=pr;notes=n;discussions=d;quizzes=q;questions=qs;attempts=a;auth=am;jwt=j;}
 AppUser me(Authentication a){return users.findByEmail(a.getName()).orElseThrow();}
 record Login(String email,String password){} record NoteInput(String title,String body,String tag){} record PostInput(String title,String body,String topic){} record Answers(Map<Long,String> answers){}
 @PostMapping("/auth/login") Map<String,Object> login(@RequestBody Login r){auth.authenticate(new UsernamePasswordAuthenticationToken(r.email(),r.password()));var u=users.findByEmail(r.email()).orElseThrow();return Map.of("token",jwt.create(u.email),"email",u.email,"name",u.displayName,"role",u.role);}
 @GetMapping("/paths") List<?> allPaths(){return paths.findAll().stream().map(p->Map.of("id",p.id,"title",p.title,"description",p.description,"topic",p.topic,"level",p.level,"duration",p.duration,"accent",p.accent,"iconName",p.iconName,"lessons",lessons.findByPathIdOrderByPosition(p.id).size())).toList();}
 @GetMapping("/paths/{id}") Map<String,Object> path(@PathVariable Long id){var p=paths.findById(id).orElseThrow();return Map.of("id",p.id,"title",p.title,"description",p.description,"topic",p.topic,"level",p.level,"duration",p.duration,"lessons",lessons.findByPathIdOrderByPosition(id));}
 @GetMapping("/lessons/{id}") Lesson lesson(@PathVariable Long id){return lessons.findById(id).orElseThrow();}
 @PostMapping("/progress/{lessonId}/complete") Object complete(@PathVariable Long lessonId,Authentication a){var u=me(a);var l=lessons.findById(lessonId).orElseThrow();return progress.save(progress.findByUserIdAndLessonId(u.id,lessonId).orElseGet(()->new LessonProgress(u,l)));}
 @GetMapping("/progress/me") List<?> myProgress(Authentication a){return progress.findByUserId(me(a).id).stream().map(p->Map.of("lessonId",p.lesson.id,"pathId",p.lesson.path.id,"completed",p.completed)).toList();}
 @GetMapping("/notes") List<PersonalNote> myNotes(Authentication a){return notes.findByUserIdOrderByUpdatedAtDesc(me(a).id);}
 @PostMapping("/notes") PersonalNote addNote(@RequestBody NoteInput r,Authentication a){return notes.save(new PersonalNote(me(a),r.title(),r.body(),r.tag()));}
 @DeleteMapping("/notes/{id}") void deleteNote(@PathVariable Long id,Authentication a){var n=notes.findById(id).orElseThrow();if(!n.user.id.equals(me(a).id))throw new ResponseStatusException(HttpStatus.FORBIDDEN);notes.delete(n);}
 @GetMapping("/discussions") List<?> feed(){return discussions.findAll().stream().sorted(Comparator.comparing((DiscussionPost p)->p.createdAt).reversed()).map(p->Map.of("id",p.id,"title",p.title,"body",p.body,"topic",p.topic==null?"General":p.topic,"author",p.user.displayName)).toList();}
 @PostMapping("/discussions") DiscussionPost post(@RequestBody PostInput r,Authentication a){return discussions.save(new DiscussionPost(me(a),r.title(),r.body(),r.topic()));}
 @GetMapping("/quizzes/{id}") Map<String,Object> quiz(@PathVariable Long id){var q=quizzes.findById(id).orElseThrow();var qs=questions.findByQuizId(id).stream().map(x->Map.of("id",x.id,"prompt",x.prompt,"options",Map.of("A",x.a,"B",x.b,"C",x.c,"D",x.d))).toList();return Map.of("id",q.id,"title",q.title,"questions",qs);}
 @PostMapping("/quizzes/{id}/attempts") Map<String,Object> attempt(@PathVariable Long id,@RequestBody Answers r,Authentication a){var q=quizzes.findById(id).orElseThrow();var qs=questions.findByQuizId(id);int score=(int)qs.stream().filter(x->x.answer.equalsIgnoreCase(r.answers().get(x.id))).count();attempts.save(new QuizAttempt(me(a),q,score,qs.size()));return Map.of("score",score,"total",qs.size(),"percentage",qs.isEmpty()?0:score*100/qs.size());}
}
