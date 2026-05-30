package com.blogplatform.repository;

import com.blogplatform.entity.BlogPost;
import com.blogplatform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlogPostRepository extends JpaRepository<BlogPost, Long> {
    List<BlogPost> findByUserIdOrderByCreatedAtDesc(Long userId);
    List<BlogPost> findAllByOrderByCreatedAtDesc();
}
