package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Tourist;
import com.nt.exception.TouristNotFoundException;
import com.nt.repository.ITouristRepo;
@Service("touristService")
public class TouristMgmtServiceImpl implements ITouristMgmtService {
	@Autowired
	private ITouristRepo touristRepo;
	
	@Override
	public String registerTourist(Tourist tourist) {
		// TODO Auto-generated method stub
		int idval=touristRepo.save(tourist).getTid();
		return  "Torist is registered having the isd value::"+idval;
	}

	@Override
	public List<Tourist> fetchAllTourist() {
		List<Tourist> list = touristRepo.findAll();
		list.sort((t1,t2)->t1.getTid().compareTo(t2.getTid()));
		return list;
	}

	@Override
	public List<Tourist> showAllTourist() {
		
		return touristRepo.findAll().stream().sorted((t1,t2)->t1.getTid()<t2.getTid()?1:-1).toList();
	}

	@Override
	public Tourist fetchTouristById(Integer tid) throws TouristNotFoundException {
		// TODO Auto-generated method stub
		return touristRepo.findById(tid).orElseThrow(()->new TouristNotFoundException("tourist u have Enter id:  "+tid+"  not found!"));
		
	}

	@Override
	public String updateTouristDetails(Tourist tourist) throws TouristNotFoundException {
		// TODO Auto-generated method stub
		Optional<Tourist> optional = touristRepo.findById(tourist.getTid());
		if(optional.isPresent()) {
			touristRepo.save(tourist);//save(-)performs  either save obj or update obj operations
			return tourist.getTid()+"Tourist is Updated!";
		}
		else {
			throw new TouristNotFoundException(tourist.getTid()+"Tourist not found!!");
		}
		
		
	}

	@Override
	public List<Tourist> findAllTouristsByName(String name) {
		// TODO Auto-generated method stub
		 return touristRepo.getTouristByName(name);
		
	}

	@Override
	public String updateTouristBudgetById(Integer tid, double hikePercentage) throws TouristNotFoundException {
		Optional<Tourist> opt = touristRepo.findById(tid);
		if(opt.isPresent()) {
			//get the existing budget of the tourist
			
			Tourist tourist=opt.get();
			
			double budget = tourist.getBudget();
			double newBudget=budget+(budget*hikePercentage/100.0);
			//update Tourist with new Budget
			tourist.setBudget(newBudget);
			//save in the repository
			touristRepo.save(tourist);
			return "Tourist  Budget is Hiked... and the new budjget is  "+ newBudget;
		}else {
			throw new TouristNotFoundException(tid+"  tid tourist id is not found for updation");
		}
		
	}
	@Override
	public List<Tourist> showAllTourist(String city1, String city2, String city3) {
		
		return touristRepo.findTouristByCities(city1, city2, city3);
	}
	
	//delete operation on tourist by id
	@Override
	public String removeTouristById(int id) throws TouristNotFoundException {
		//get tourist by id
		Optional<Tourist> opt = touristRepo.findById(id);
		//check is present
		if(opt.isPresent()) {
			//use repo
			touristRepo.deleteById(id);
			return id+" Tid tourist is found and deleted!";
			
			
		}else
			throw new TouristNotFoundException(id+" Tid is not found for deletion!");
		
		
	}
	
	//delete the tourist by budget range
	@Override
	public String removeTouristByBudgetRange(double start, double end) {
		//use repo
		int count = touristRepo.removeTouristByBudgetRange(start, end);
		return count==0?"Tourist not found for deletion":"no .of Tourists are found and deleted!";
	}
	

}
