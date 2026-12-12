package com.skillspring.repo;
import com.skillspring.model.PersonalNote;import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;public interface NoteRepo extends JpaRepository<PersonalNote,Long>{List<PersonalNote> findByUserIdOrderByUpdatedAtDesc(Long id);}
