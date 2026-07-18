package com.luv.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.luv.dto.UserDto;
import com.luv.service.UserService;

import jakarta.validation.Valid;

@RestController
public class UserController {
	@Autowired
	private UserService service;

	

    @GetMapping("/users")
    public ResponseEntity<Page<UserDto>> getUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String search
    ) {

        Page<UserDto> users = service.getUsers(page, size, sortBy, sortDir, search);
        return ResponseEntity.ok(users);
    }
    
	@PostMapping("/users")
	public ResponseEntity<UserDto> saveUser(@Valid @RequestBody UserDto user) {
		UserDto saveUser = service.saveUser(user);
		return new ResponseEntity<>(saveUser, HttpStatus.CREATED);
	}

	/*
	 * @GetMapping("/users") public ResponseEntity<List<UserDto>> getAllUser() {
	 * List<UserDto> users = service.getAllUser(); return new
	 * ResponseEntity<>(users, HttpStatus.OK); }
	 */

	@GetMapping("/users/{id}")
	public ResponseEntity<UserDto> getUserById(@PathVariable Integer id) {
		UserDto user = service.getUserById(id);
		return new ResponseEntity<>(user,HttpStatus.OK);
		
	}
	@DeleteMapping("users/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable Integer id){
		return ResponseEntity.ok(service.deleteById(id));
	}

}
