package com.pritam44.RestApiForSocialMediaApp.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pritam44.RestApiForSocialMediaApp.entity.Posts;

public interface PostsRepository extends JpaRepository<Posts, Integer> {
	List<Posts> findByUserId(int userId);


}
