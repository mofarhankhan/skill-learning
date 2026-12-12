package com.skillspring.repo;
import com.skillspring.model.Lesson;import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;public interface LessonRepo extends JpaRepository<Lesson,Long>{List<Lesson> findByPathIdOrderByPosition(Long id);}
