package com.skillspring.repo;
import com.skillspring.model.QuizAttempt;import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;public interface AttemptRepo extends JpaRepository<QuizAttempt,Long>{List<QuizAttempt> findByUserIdOrderByAttemptedAtDesc(Long id);}
