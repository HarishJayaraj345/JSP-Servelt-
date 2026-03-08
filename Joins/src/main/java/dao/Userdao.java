package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.CombinedData;
import model.PrimaryData;
import model.Secondorydata;
import util.DBConnection;

public class Userdao {
	
	
	List<PrimaryData> primaryList = new ArrayList<>();
	List<Secondorydata> secondaryList = new ArrayList<>();
	List<CombinedData> combinedList = new ArrayList<>();
	
	public void primarytable() throws SQLException, ClassNotFoundException {
	    String sql = "SELECT * FROM primary_table";

	    try (Connection con = DBConnection.getConnection();
	         Statement st = con.createStatement();
	         ResultSet rs = st.executeQuery(sql)) {

	        while (rs.next()) {
	        	
	            PrimaryData p =new PrimaryData(rs.getString(1), rs.getString(2));
	            primaryList.add(p);
	        }
	    }
	}
	 
	public void sectable() throws SQLException, ClassNotFoundException {
	    String sql = "SELECT * FROM secondary_table";

	    try (Connection con = DBConnection.getConnection();
	         Statement st = con.createStatement();
	         ResultSet rs = st.executeQuery(sql)) {

	        while (rs.next()) {
	            Secondorydata s = new Secondorydata(rs.getString(1), rs.getString(2));
	            secondaryList.add(s);
	        }
	    }
	}
	 
	public List<CombinedData> combinetable() {

	    Map<String, Secondorydata> map = new HashMap<>();

	    for (Secondorydata s : secondaryList) {
	        map.put(s.getMobile(), s);
	    }

	    for (PrimaryData p : primaryList) {
	    	Secondorydata s = map.get(p.getMobile());
	        if (s != null) {
	            combinedList.add(new CombinedData( p.getName(),s.getMobile(),s.getAddress())
	            );
	        }
	    }
	    return combinedList;
	}
	 
	 


}

