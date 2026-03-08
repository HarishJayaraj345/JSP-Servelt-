package service;

import java.sql.SQLException;
import java.util.List;

import dao.Userdao;
import model.CombinedData;

public class UserService {
	
	Userdao d = new Userdao();
	
	public void primarytable() throws SQLException, ClassNotFoundException {
		d.primarytable();
	}
	
	public void secondarytable() throws SQLException, ClassNotFoundException {
		d.sectable();
	}
	
	public List<CombinedData> combinetable(){
		return d.combinetable();
	}

}
