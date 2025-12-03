package org.clientApplication;

import java.lang.classfile.instruction.SwitchCase;
import java.util.List;
import java.util.Scanner;

import javax.swing.plaf.basic.BasicLookAndFeel;

import org.helper.AdminServiceHelper;
import org.model.CityLocation;
import org.model.CityModel;
import org.model.LocationModel;
import org.model.PropCategoryModel;

public class ClientApp {
	public static void main(String[] args)  throws ClassNotFoundException{
		Scanner sc =new Scanner(System.in);
		boolean b;
		do {
			System.out.println("1. Add new City");
			System.out.println("2. View All city");
			System.out.println("3. Delete city by id");
			System.out.println("4. Update city by id");
			System.out.println("5. Show all details");
			System.out.println("6. get city");
			System.out.println("7. Add new location under specified city");
			System.out.println("8. Delete location by using ID");
			System.out.println("9. update location by using id ");
			System.out.println("10. view all locations according to city");
			System.out.println("11. Add category");
			System.out.println("12. view property category ");
			System.out.println("---------------------------");
			System.out.println("Enter your choice");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				   System.out.println("Enter new City");
				   String newCity =sc.next();
				   CityModel model = new CityModel();
				   model.setName(newCity);
				   b=AdminServiceHelper.addPropService.addCity(model);
				   if(b) {
					   System.out.println("City added succefully....");
				   }
				   else {
					   System.out.println("city not added");
				   }
				break;
			case 2:
				  System.out.println("list of all cities....");
				  List<CityModel> mo = AdminServiceHelper.addPropService.getAllCity();
				 for(CityModel m:mo) {
					System.out.println(m.getName());
				  }
				  break;
			case 3:
				   System.out.println("Enter id for delete");
                   int id =sc.nextInt();
                   b = AdminServiceHelper.addPropService.deleteCityById(id);
                  if(b) {
                 	System.out.println("City name is deleted succefully");
                   }
                   else {
                	System.out.println("Id not found");
                    }
                    break;
			case 4:
				    CityModel cityModel = new CityModel();
				    System.out.println("Enter id");
				    int updateId =sc.nextInt();
				    System.out.println("Enter name ");
				    String updateName = sc.next();
				
				    cityModel.setCid(updateId);
				    cityModel.setName(updateName);
				    b=AdminServiceHelper.addPropService.updateCityById(cityModel);
				    if(b) {
				     	System.out.println("data update");
				     }
				   else {
				      	System.out.println("data not update");
				     }
				    break;
				    
			case 5:
				System.out.println("__________________________________");
				CityModel city = new CityModel();
				List<CityModel> citymod =AdminServiceHelper.addPropService.getAllDetails(city);
				for(CityModel m : citymod) {
					System.out.println(m.getCid()+"\t"+m.getName());
				}
				break;
        
			case 6:
				  CityModel c =new CityModel();
				  System.out.println("Enter any city");
				  String cname =sc.next();
				  c.setName(cname);
				CityModel c1 = AdminServiceHelper.addPropService.getCity(c);
				if(c1!=null) {
					System.out.println("city found"+c1.getName());
				}
				else {
					System.out.println("City not found");
				}
				
		
				System.out.println("Enter location for adding");
				String location = sc.next();
				LocationModel model2=new LocationModel();
				model2.setLocname(location);
				model2.setCid(c1.getCid());
				b=AdminServiceHelper.addPropService.addNewLocation(model2);
				if(b) {
					System.out.println("location added");
				}
				else {
					System.out.println("Not added");
				}
				break;
  
			default:
				break;
			case 7:
				CityModel c3 =new CityModel();
				  System.out.println("Enter any city");
				  String name =sc.next();
				  c3.setName(name);
				CityModel cn = AdminServiceHelper.addPropService.getCity(c3);
				if(cn!=null) {
					System.out.println("city found"+c3.getName());
				}
				else {
					System.out.println("City not found");
				}
				LocationModel li =new LocationModel();
				List<LocationModel> list = AdminServiceHelper.addPropService.viewCityWiseLocation(name);
				for(LocationModel m: list) {
					System.out.println(m.getLocname());
				}
				
			
				  break;
			case 8:
				System.out.println("Enter the id for dlt location");
				int id1 =sc.nextInt();
				LocationModel loc =new LocationModel();
				loc.setLocid(id1);
				b=AdminServiceHelper.addPropService.deleteCityById(id1);
				if(b) {
					System.out.println("Location deleted successfully");
				}
				else {
					System.out.println("Something went wrong");
				}
				break;
			case 9:
				  System.out.println("Enter id for update location");
				  int id2=sc.nextInt();
				  System.out.println("Enter the name for update location");
				  String newloc =sc.next();
				  LocationModel loca = new LocationModel();
				  loca.setLocid(id2);
				  loca.setLocname(newloc);
				  b = AdminServiceHelper.addPropService.updateLocation(loca);
				  if(b) {
					  System.out.println("Location updated succefully");
				  }
				  else {
					  System.out.println("Something went wrong");
				  }
				  break;
			case 10:
				System.out.println("all location with city");
			   List<CityLocation> data=AdminServiceHelper.addPropService.getAllLocationsCityWise();
			   for(CityLocation ctl: data) {
				   System.out.println(ctl.getName());
				   if(ctl.getLocation().isEmpty()) {
					   System.out.println("No location added");
				   }
				   else {
					   for (LocationModel lm : ctl.getLocation()) {
						    System.out.println(lm.getLocname());
						}

				   }
				   
			   }
				 break;
			case 11:
				System.out.println("Enter category id and name");
				int catid=sc.nextInt();
				String catname=sc.next();
				PropCategoryModel cat=new PropCategoryModel();
				cat.setCatid(catid);
				cat.setCatname(catname);
				b=AdminServiceHelper.addPropService.addCategory(cat);
				if(b) {
					System.out.println("Category added succefully");
				}
				else {
					System.out.println("Something went wrong");
				}
			}
			
	
				
			
		}while(true);
		
	}

}
