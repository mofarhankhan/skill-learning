package com.skillspring.repo;
import com.skillspring.model.AppUser;import org.springframework.data.jpa.repository.JpaRepository;import java.util.Optional;public interface UserRepo extends JpaRepository<AppUser,Long>{Optional<AppUser> findByEmail(String email);}
