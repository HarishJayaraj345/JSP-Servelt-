package controller;

import java.util.List;

import model.CombinedData;
import service.UserService;

public class Main {
 
	public static void main(String[] args) {
	
		UserService service = new UserService();

	    try {
	    	service.primarytable();
	    	service.secondarytable();
	    	 List<CombinedData> list = service.combinetable();
	            for (CombinedData c : list) {
	                System.out.println(
	                    c.getName() + " | " + c.getMobile() + " | " + c.getAddress()
	                );
	            }
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	   


	}

}
