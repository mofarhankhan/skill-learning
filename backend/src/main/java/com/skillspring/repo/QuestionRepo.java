package com.skillspring.repo;
import com.skillspring.model.QuizQuestion;import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;public interface QuestionRepo extends JpaRepository<QuizQuestion,Long>{List<QuizQuestion> findByQuizId(Long id);}
