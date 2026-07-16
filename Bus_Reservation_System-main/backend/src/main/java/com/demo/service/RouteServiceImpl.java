package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.RouteDao;
import com.demo.exceptions.ResourceNotFoundException;
import com.demo.model.Route;
import com.demo.model.User;

@Service
public class RouteServiceImpl implements RouteService{
	
	private RouteDao dao;
	
	@Autowired
	public RouteServiceImpl(RouteDao routeDao) {
		this.dao= routeDao;
	}

	@Override
	public Route addRoute(Route route) {
		return dao.save(route);
	}

	@Override
	public Route updateRoute(Long routeid, Route route) {
		Route exist = dao.findById(routeid).orElseThrow(
				() -> new ResourceNotFoundException("Route not found"+routeid)
				);
		exist.setRoutefrom(route.getRoutefrom());
		exist.setRouteto(route.getRouteto());
		exist.setDistance(route.getDistance());
		exist.setBuses(route.getBuses());
		
		return dao.save(exist);
	}

	@Override
	public Route getRouteById(Long routeid) {
		return dao.findById(routeid).get();
	}

	@Override
	public List<Route> getALlRoutes() {
		return dao.findAll();
	}

	@Override
	public void deleteRoute(Long routeid) {
		dao.deleteById(routeid);
		System.out.println("Route deleted"+ routeid);
	}

}
