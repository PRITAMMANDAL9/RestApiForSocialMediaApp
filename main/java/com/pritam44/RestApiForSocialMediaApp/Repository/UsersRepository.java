package com.pritam44.RestApiForSocialMediaApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pritam44.RestApiForSocialMediaApp.entity.User;

public interface UsersRepository extends JpaRepository<User, Integer> {

}
