package org.model;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;
@Setter
@Getter
public class CityLocation {
	private int cid;
	private String Name;
	private List<LocationModel> location=new ArrayList<LocationModel>();

}
