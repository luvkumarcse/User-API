package com.luv.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.luv.dto.UserDto;
import com.luv.entity.User;
import com.luv.exception.UserNotFoundException;
import com.luv.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository repo;
	
	  public Page<UserDto> getUsers(int page, int size, String sortBy, String sortDir, String search) {

	        // Sorting
	        Sort sort = sortDir.equalsIgnoreCase("desc") ?  Sort.by(sortBy).descending() :  Sort.by(sortBy).ascending();

	        Pageable pageable = PageRequest.of(page, size, sort);

	        Page<User> userPage;

	        // Search
	        if (search != null && !search.trim().isEmpty()) {
	            userPage = repo.findByNameContainingIgnoreCase(search, pageable);
	        } else {
	            userPage = repo.findAll(pageable);
	        }

	        return userPage.map(user ->
	                new UserDto(
	                        user.getId(),
	                        user.getName(),
	                        user.getEmail(),
	                        user.getSalary()
	                )
	        );
	    }


	public UserDto saveUser(UserDto user) {
		User saveUser = new User();
		saveUser.setName(user.getName());
		saveUser.setEmail(user.getEmail());
		saveUser.setSalary(user.getSalary());
		User saved = repo.save(saveUser);
		return new UserDto(saved.getId(), saved.getName(), saved.getEmail(), saved.getSalary());
	}

	public List<UserDto> getAllUser() {
		List<UserDto> User = repo.findAll().stream()
				.map(u -> new UserDto(u.getId(), u.getName(), u.getEmail(), u.getSalary())).toList();
		return User;
	}

	public UserDto getUserById(Integer id) {
		User user = repo.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
		return new UserDto(user.getId(), user.getName(), user.getEmail(), user.getSalary());
	}

	public String deleteById(Integer id) {
		repo.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with id:" + id));
		repo.deleteById(id);
		return "User Deleted SuccessFully with id:" + id;
	}

}
