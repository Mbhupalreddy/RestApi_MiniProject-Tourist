package com.nt.service;

import java.util.List;

import com.nt.entity.Tourist;
import com.nt.exception.TouristNotFoundException;

public interface ITouristMgmtService {

	public String registerTourist(Tourist tourist);
	
	//findAll records which are presented in the Tourist object
	public List<Tourist> fetchAllTourist();
	public List<Tourist> showAllTourist();
	
	//performing the operation by findingById
	public Tourist fetchTouristById(Integer tid) throws TouristNotFoundException;
	
	//performing  update 
	public String updateTouristDetails(Tourist tourist)throws TouristNotFoundException;
	
	//using name
	public List<Tourist> findAllTouristsByName(String name);

	//performing the partial modifications using the support of patch method request
	
	public String updateTouristBudgetById(Integer tid,double hikePercentage) throws TouristNotFoundException;
	
	//by finding names using city names
	public List<Tourist> showAllTourist(String city1,String city2,String city3);
	
	//delete operations by id
	public String removeTouristById(int id)throws TouristNotFoundException;
	
	
	//delete tourist on budget
	public String removeTouristByBudgetRange(double start,double end);

}
