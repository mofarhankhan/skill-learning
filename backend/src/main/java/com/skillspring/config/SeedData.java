package com.skillspring.config;
import com.skillspring.model.*;import com.skillspring.repo.*;import org.springframework.boot.CommandLineRunner;import org.springframework.context.annotation.*;import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration class SeedData {
 @Bean CommandLineRunner seed(UserRepo users,PathRepo paths,LessonRepo lessons,QuizRepo quizzes,QuestionRepo questions,PasswordEncoder enc){return args->{
 if(users.findByEmail("learner@skillspring.local").isEmpty())users.save(new AppUser("Alex Morgan","learner@skillspring.local",enc.encode("Learn123!")));
 if(paths.count()==0){
 var p=paths.save(new LearningPath("Modern Web Development","Build beautiful, accessible web experiences from the ground up.","Development","Beginner","6.5 hours","violet","code"));
 var d=paths.save(new LearningPath("Data Thinking with Python","Turn raw information into clear insights and useful stories.","Data Science","Intermediate","8 hours","mint","chart"));
 var x=paths.save(new LearningPath("Designing Better Products","Learn the principles behind thoughtful, user-centered design.","Design","Beginner","4 hours","peach","palette"));
 lessons.save(new Lesson(p,"How the web works",1,18,"The web is a network of clients and servers. A browser requests a resource using HTTP, and a server responds with HTML, CSS, JavaScript or data.\n\nHTML describes structure, CSS controls presentation, and JavaScript adds behavior."));
 lessons.save(new Lesson(p,"HTML, CSS and semantic structure",2,25,"Semantic HTML gives meaning to page structure. Use headings in order, buttons for actions, links for navigation, and labels for form fields. CSS styles those elements using Flexbox and Grid."));
 lessons.save(new Lesson(p,"JavaScript and component thinking",3,32,"JavaScript makes pages interactive. Components package a piece of interface with its behavior. In React, components are functions that return UI, props pass information, and state stores changing values."));
 lessons.save(new Lesson(d,"Thinking in data",1,22,"Data work begins with a question. Identify the information needed, inspect its quality, and make a plan before choosing a chart or model."));
 lessons.save(new Lesson(x,"Start with the user",1,20,"Good product design starts by understanding people and their context. Interview users, observe workflows, and write down the problem before jumping to a solution."));
 var q=quizzes.save(new Quiz(p,"Web foundations check"));questions.save(new QuizQuestion(q,"Which language defines a web page structure?","CSS","HTML","SQL","Java","B"));questions.save(new QuizQuestion(q,"What does HTTP describe?","A request-response protocol","A database","A design system","A language","A"));
 }};}
}
