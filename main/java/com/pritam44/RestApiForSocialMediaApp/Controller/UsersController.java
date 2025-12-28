package com.pritam44.RestApiForSocialMediaApp.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.pritam44.RestApiForSocialMediaApp.Exception.UserNotFundException;
import com.pritam44.RestApiForSocialMediaApp.Repository.PostsRepository;
import com.pritam44.RestApiForSocialMediaApp.Repository.UsersRepository;
import com.pritam44.RestApiForSocialMediaApp.entity.Posts;
import com.pritam44.RestApiForSocialMediaApp.entity.User;

import jakarta.validation.Valid;

@RestController
public class UsersController {
	@Autowired
	PostsRepository postsRepository;
	@Autowired
	UsersRepository usersRepository ; 
	
	@GetMapping("/users")
	public List<User> retriveAllUsers(){
		return usersRepository.findAll();
	}
	
	@GetMapping("/users/{id}")
	public Optional<User> retriveUser(@PathVariable int id){
		Optional<User> user = usersRepository.findById(id);
		if(user.isEmpty()) {
			throw new UserNotFundException("User not found with id "+id);
		}
		return user;
	}
	@PostMapping("/users")
	public void createUser(@Valid @RequestBody User user) {
		usersRepository.save(user);
	}
	
	@DeleteMapping("/users/{id}")
	public String deleteUserByUser(@PathVariable int id){
	usersRepository.deleteById(id);
//		if(!me) {
//			throw new UserNotFundException("User not found with id "+id);
//		}
		return "Sucessfully deleted"; 
	}
	
	@PostMapping("/users/{id}/post")
	public void createUserPost(@Valid @PathVariable int id, @RequestBody Posts post){
		Optional<User> user = usersRepository.findById(id);
		if(user.isEmpty()) {
			throw new UserNotFundException("User not found with id "+id);
		}
		post.setUser(user.get());
		postsRepository.save(post);
		
	}
	@GetMapping("/users/{id}/posts")
	public List<Posts> retrieveUserPosts(@PathVariable int id) {

	    User user = usersRepository.findById(id)
	            .orElseThrow(() ->
	                    new UserNotFundException("User not found with id " + id));

	    return postsRepository.findByUserId(id);
	}

	

}
