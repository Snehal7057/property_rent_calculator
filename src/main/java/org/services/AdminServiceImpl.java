package org.services;

import java.util.List;

import org.model.CityLocation;
import org.model.CityModel;
import org.model.LocationModel;
import org.model.PropCategoryModel;
import org.repository.AdminRepositoryService;
import org.repository.AdminRepositoryServiceImpl;

public class AdminServiceImpl implements AdminService {
	
	AdminRepositoryService propRepo = new AdminRepositoryServiceImpl();

	@Override
	public boolean addCity(CityModel model) {
		return propRepo.addCity(model);
	}

	@Override
	public List<CityModel> getAllCity() {
		return propRepo.getAllCity();
	}

	@Override
	public boolean deleteCityById(int id) {
		return propRepo.deteleCityById(id);
	}

	@Override
	public boolean updateCityById(CityModel model) {
		return propRepo.updateCityById(model);
	}

	@Override
	public List<CityModel> getAllDetails(CityModel model) {
		return propRepo.getAllDetails(model);
	}

	@Override
	public boolean addNewLocation(LocationModel model) {
		
		
   		return propRepo.addNewLocation(model);
	}

	@Override
	public CityModel getCity(CityModel city) {
		return propRepo.getCity(city);
	}

	@Override
	public List<LocationModel> viewCityWiseLocation(String model) {
		return propRepo.viewCityWiseLocation(model);
	}

	@Override
	public boolean deleteLocation(int id) {
		return propRepo.deleteLocation(id);
	}

	

	@Override
	public boolean updateLocation(LocationModel model) {
		return propRepo.updateLocation(model);
	}

	

	@Override
	public List<CityLocation> getAllLocationsCityWise() {
		return propRepo.getAllLocationsCityWise();
	}

	@Override
	public boolean addCategory(PropCategoryModel model) {
		return propRepo.addCategory(model);
	}

	@Override
	public List<PropCategoryModel> viewAllCategories() {
		// TODO Auto-generated method stub
		return null;
	}

	
	

}
