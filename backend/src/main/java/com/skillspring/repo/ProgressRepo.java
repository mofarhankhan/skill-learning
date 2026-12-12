package com.skillspring.repo;
import com.skillspring.model.LessonProgress;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;public interface ProgressRepo extends JpaRepository<LessonProgress,Long>{List<LessonProgress> findByUserId(Long id);Optional<LessonProgress> findByUserIdAndLessonId(Long u,Long l);}
