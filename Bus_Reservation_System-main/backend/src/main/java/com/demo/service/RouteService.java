package com.demo.service;

import java.util.List;

import com.demo.model.Route;


public interface RouteService {
	
	Route addRoute(Route route);
	
	Route getRouteById(Long routeid);
	
	List<Route> getALlRoutes();
	
	void deleteRoute(Long routeid);

	Route updateRoute(Long routeid, Route route); 
}
