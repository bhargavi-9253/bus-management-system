package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.BusDao;
import com.demo.exceptions.ResourceNotFoundException;
import com.demo.model.Bus;

@Service
public class BusServiceImpl implements BusService{
	
	private BusDao dao;
	
	@Autowired
	public BusServiceImpl(BusDao busdao) {
		this.dao = busdao;
	}

	@Override
	public Bus addBus(Bus bus) {
		return dao.save(bus);
	}

	@Override
	public Bus updateBus(Long busid, Bus bus) {
		Bus exist = dao.findById(busid).orElseThrow(
				() -> new ResourceNotFoundException("Bus not found "+busid)
				);
		exist.setBusname(bus.getBusname());
		exist.setBustype(bus.getBustype());
		exist.setSeats(bus.getSeats());
		exist.setPrice(bus.getPrice());
		exist.setDrivername(bus.getDrivername());
		exist.setAvailableseats(bus.getAvailableseats());
		exist.setRoute(bus.getRoute());
		
		return dao.save(exist);
		
	}

	@Override
	public Bus getBusById(Long busid) {
		return dao.findById(busid).get();
	}

	@Override
	public List<Bus> getAllBuses() {
		return dao.findAll();
	}

	@Override
	public void deleteBus(Long busid) {
		dao.deleteById(busid);
		
	}

}
