package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.Route;
import com.demo.service.RouteService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/routes")
public class RouteController {
	
	private RouteService service;
	
	@Autowired
	public RouteController(RouteService service) {
		this.service = service;
	}
	
	@PostMapping("/add")
	public ResponseEntity<Route> addUser(@Valid @RequestBody Route route){
		Route saved = service.addRoute(route);
		return new ResponseEntity(saved, HttpStatus.CREATED);
	}
	
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Route> updateRoute(@PathVariable("id") Long routeid, @Valid @RequestBody Route route){
		Route updated = service.updateRoute(routeid, route);
		return ResponseEntity.ok(updated);
	}
	
	
	@GetMapping("/get/{id}")
	public Route getRouteById(@PathVariable("id") Long routeid) {
		return service.getRouteById(routeid);
	}
	
	
	@GetMapping("/getAllRoutes")
	public List<Route> getAllRoutes(Model model){
		return service.getALlRoutes();
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteRute(@PathVariable("id") Long routeid) {
		service.deleteRoute(routeid);
	}
}
