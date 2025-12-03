package org.services;

import java.lang.reflect.AccessFlag.Location;
import java.util.List;

import org.model.CityLocation;
import org.model.CityModel;
import org.model.LocationModel;
import org.model.PropCategoryModel;

public interface AdminService {
	public boolean addCity(CityModel model);
	public List<CityModel>getAllCity();
	public boolean deleteCityById(int id);
	public boolean updateCityById(CityModel model);
	public List<CityModel> getAllDetails(CityModel model);
	public CityModel getCity(CityModel city);
	public boolean addNewLocation(LocationModel model);
	public List<LocationModel> viewCityWiseLocation( String model);
	public boolean deleteLocation(int id);
	public boolean updateLocation(LocationModel model);
	List<CityLocation> getAllLocationsCityWise();
	public boolean addCategory(PropCategoryModel model);
	List<PropCategoryModel>viewAllCategories();

}
