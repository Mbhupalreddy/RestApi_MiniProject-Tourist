package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.nt.entity.Tourist;
import com.nt.service.ITouristMgmtService;

@Controller
@RequestMapping("/tourist")
public class TouristOperationsController {
	
	@Autowired
	ITouristMgmtService service;
	
	@PostMapping("/register")
	public ResponseEntity<String> enrollTourist(@RequestBody Tourist tourist){
		try {
			//use service
			String resultMsg = service.registerTourist(tourist);
			return new ResponseEntity<String>(resultMsg,HttpStatus.CREATED);//201 content created successfully
		}
		catch(Exception e) {
			return new ResponseEntity<String>("problem in tourrist enrollment",
							HttpStatus.INTERNAL_SERVER_ERROR);//500 error
		}
	}
	@GetMapping("/findAll")
	public ResponseEntity<?> displayTourist(){
	
	try {
		List<Tourist> list = service.fetchAllTourist();	
		return new ResponseEntity<List<Tourist>>(list,HttpStatus.OK);
		
	}catch(Exception e) {
		e.printStackTrace();
		return new ResponseEntity<String>("problem in fetching Tourists",
					HttpStatus.INTERNAL_SERVER_ERROR);//500 error
		
	}
	}
	
	@GetMapping("/showAll")
	public ResponseEntity<?> showAllTourist(){
	
	try {
		List<Tourist> list = service.showAllTourist();	
		return new ResponseEntity<List<Tourist>>(list,HttpStatus.OK);
		
	}catch(Exception e) {
		e.printStackTrace();
		return new ResponseEntity<String>("problem in fetching Tourists",
					HttpStatus.INTERNAL_SERVER_ERROR);//500 error
		
	}
	}
	
	@GetMapping("/find/{id}")
	public ResponseEntity<?> displayToristById(@PathVariable Integer id){
		try {
			Tourist tourist = service.fetchTouristById(id);
			return new ResponseEntity<Tourist>(tourist,HttpStatus.OK);
			
		}catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
			
		}
		
	}
	
	@PutMapping("/modify")
	public ResponseEntity<String> modifyTourist(@RequestBody Tourist tourist){
		try {
			String msg = service.updateTouristDetails(tourist);
			return new  ResponseEntity<String>(msg,HttpStatus.OK);
		}catch(Exception e) {
			e.printStackTrace();
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	@GetMapping("/findWithName/{name}")
	public ResponseEntity<?> findTouristsByName( @PathVariable("name")String name){
		
		try {
			List<Tourist> tourist = service.findAllTouristsByName(name);
			return new ResponseEntity<List<Tourist>>(tourist,HttpStatus.OK);
		
		
		}catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	//partial update on the budget 
	@PatchMapping("/pupdate/{id}/{percentage}")
	public ResponseEntity<?> modifyTouristBudgetById(@PathVariable("id") int id,
														@PathVariable("percentage")double percentage){
		
		try {
			String resultMsg = service.updateTouristBudgetById(id, percentage);
			return new ResponseEntity<String>(resultMsg,HttpStatus.OK);
		}catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		
	}
	
	//get the tourist details on per city names
	@GetMapping("/findAll/{city1}/{city2}/{city3}")
	public ResponseEntity<?> fetchTouristByCitiesNames(@PathVariable(required = false)String city1,
														@PathVariable(required = false)String city2,
														@PathVariable(required = false)String city3
														){
		try {
			List<Tourist> list = service.showAllTourist(city1, city2, city3);
			return new ResponseEntity<List<Tourist>>(list,HttpStatus.OK);
		}catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		
		
	}
	
	//delete by id of Tourist
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteTouristById(@PathVariable int id){
		try {
			String res = service.removeTouristById(id);
			return new ResponseEntity<String>(res,HttpStatus.OK);
		}catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
			
		}
	}
	
	//delete Tourist by BudgetRange
		@DeleteMapping("/delete/{start}/{end}")
		public ResponseEntity<?> deleteTouristByBudgetRange(@PathVariable double start,
															@PathVariable double end){
			try {
				String res = service.removeTouristByBudgetRange(start, end);
				return new ResponseEntity<String>(res,HttpStatus.OK);
			}catch(Exception e) {
				return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
				
			}
		}

}
