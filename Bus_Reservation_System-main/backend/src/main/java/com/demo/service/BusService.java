package com.demo.service;

import java.util.List;

import com.demo.model.Bus;


public interface BusService {
	
	Bus addBus(Bus bus);
	
	Bus updateBus(Long busid, Bus bus);
	
	Bus getBusById(Long busid);
	
	List<Bus> getAllBuses();
	
	void deleteBus(Long busid);
}
