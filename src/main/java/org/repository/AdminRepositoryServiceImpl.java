package org.repository;
import java.util.*;
import java.sql.ResultSet;

import org.model.CityLocation;
import org.model.CityModel;
import org.model.LocationModel;
import org.model.PropCategoryModel;

import dbconfig.DBInitilize;

public class AdminRepositoryServiceImpl  extends DBInitilize implements AdminRepositoryService{

	@Override
	public boolean addCity(CityModel model) {
//		System.out.println(model.getCityName());
		try {
			Scanner sc = new Scanner(System.in);
			CityModel cm = new CityModel();
			
			stmt = conn.prepareStatement("insert into city(cid,Name) values(?,?)");
			stmt.setInt(1,model.getCid());
			stmt.setString(2,model.getName());
			int value = stmt.executeUpdate();
			return value>0 ? true : false;
			}
		catch(Exception e) {
			System.out.println(e);
		}
		return false;
	}


	@Override
	public List<CityModel> getAllCity() {
		List<CityModel> list = new ArrayList<>();
		try {
			stmt = conn.prepareStatement("select Name from city");
			ResultSet rs = stmt.executeQuery();
			while(rs.next()) {
				CityModel model = new CityModel();
				model.setName(rs.getString("Name"));
				list.add(model);
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return list;
}

	@Override
	public boolean deteleCityById(int id) {
		try {
			stmt = conn.prepareStatement("delete from city where cid=?");
			stmt.setInt(1,id);
			int value = stmt.executeUpdate();
			return value>0 ? true:false;
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return false;
	}


	@Override
	public boolean updateCityById(CityModel model) {
		try {
			stmt = conn.prepareStatement("update city set Name=? where cid=?");
			stmt.setString(1, model.getName());
			stmt.setInt(2, model.getCid());
			int value = stmt.executeUpdate();
			return value>0 ? true : false;
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return false;
	}


	@Override
	public List<CityModel> getAllDetails(CityModel model) {
	    List<CityModel> list = new ArrayList<>();
	    try {
	        stmt = conn.prepareStatement("select * from city");
	        ResultSet rs = stmt.executeQuery();

	        while (rs.next()) {
	            CityModel city = new CityModel();
	            city.setCid(rs.getInt(1));
	            city.setName(rs.getString(2));
	            list.add(city);
	        }
	    } catch (Exception e) {
	        System.out.println(e);
	    }
	    return list; 

	}


	@Override
	public boolean addNewLocation(LocationModel model) {
		 try {
			 stmt =conn.prepareStatement("insert into location(locname,cid) values(?,?)");
			 stmt.setString(1, model.getLocname());
			 stmt.setInt(2, model.getCid());
			 int value =stmt.executeUpdate();
			 return value>0 ? true:false;
			 
		 }
		 catch (Exception e) {
			 System.out.println("Error is"+e);
		}
		 
		return false;
	}


	@Override
	public CityModel getCity(CityModel city) {
		try {
			stmt =conn.prepareStatement("select cid ,name from city where name=?");
			stmt.setString(1, city.getName());
			ResultSet rs= stmt.executeQuery();
			if(rs.next())
			{
			
				CityModel c =new CityModel();
				c.setCid(rs.getInt(1));
				c.setName(rs.getString(2));
				return c;
	
		}
		}catch (Exception e) {
			System.out.println("Error is"+e);
		}
		
		
		return null;
	}


	@Override
	public List<LocationModel> viewCityWiseLocation(String model) {
		List<LocationModel> list=new ArrayList<LocationModel>();
		try {
			stmt =conn.prepareStatement("select l.locname as location from location l inner join city c on c.cid=l.cid where c.name=?");
			stmt.setString(1, model);
			ResultSet rs = stmt.executeQuery();
			while(rs.next()) {
				LocationModel lm =new LocationModel();
				lm.setLocname(rs.getString(1));
				list.add(lm);
				
				
			}
			
			
		}catch (Exception e) {
			System.out.println("Error is"+e);
		}
  		return list;
	}


	@Override
	public boolean deleteLocation(int id) {
		try {
			stmt =conn.prepareStatement("delete from location where locid=?");
			stmt.setInt(1, id);
			int value =stmt.executeUpdate();
			return value>0 ? true: false;
			
		}
		catch (Exception e) {
			 System.out.println("Error is"+e);
		}
		return false;
	}


	@Override
	public boolean updateLocation(LocationModel model) {
		try {
			stmt=conn.prepareStatement("Update location set locname=? where locid =?");
		
			stmt.setString(1, model.getLocname());
			stmt.setInt(2, model.getLocid());
			int value=stmt.executeUpdate();
			return value>0? true:false;
		}catch (Exception e) {
			System.out.println("Error is"+e);
		}
		return false;
	}




	@Override
	public List<CityLocation> getAllLocationsCityWise() {
		List<CityLocation>lis=new ArrayList<CityLocation>();
		try {
			stmt=conn.prepareStatement("SELECT c.cid, c.Name AS cityName, l.locid, l.locname FROM city c LEFT JOIN location l ON l.cid = c.cid ORDER BY c.Name, l.locname");
			ResultSet rs =stmt.executeQuery();
			CityLocation ctl=null;
			int prevCid=-1;
			while(rs.next()) {
				int cid=rs.getInt("cid");
				if(cid!=prevCid) {
					ctl=new CityLocation();
					ctl.setCid(cid);
					ctl.setName(rs.getString("cityName"));
					ctl.setLocation(new ArrayList<LocationModel>());
					lis.add(ctl);
					prevCid=cid;
				}
				 int locid = rs.getInt("locid");
		            String locname = rs.getString("locname");

		            if (locid > 0) {
		                LocationModel lm = new LocationModel();
		                lm.setLocid(locid);
		                lm.setLocname(locname);
		                lm.setCid(cid);
		                ctl.getLocation().add(lm);
		            }
		        
			}
		}catch (Exception e) {
			System.out.println("Error is "+e);
			
		}
		return lis;
	}


	@Override
	public boolean addCategory(PropCategoryModel model) {
		try {
			stmt=conn.prepareStatement("Insert into propcategory(Catid,Catname) values(?,?)");
			stmt.setInt(1, model.getCatid());
			stmt.setString(2, model.getCatname());
			int value =stmt.executeUpdate();
			return value>0? true:false;
		}
		catch (Exception e) {
			System.out.println("Error is"+e);
		}
		return false;
	}


	@Override
	public List<PropCategoryModel> viewAllCategories() {
		List<CityLocation> citylocation = new ArrayList<CityLocation>();
		try {
			stmt = conn.prepareStatement("select *from propcategory");
		    ResultSet rs=stmt.executeQuery();
		    while(rs.next()) {
		    	
		    }
		}
		return null;
	}


	
}
