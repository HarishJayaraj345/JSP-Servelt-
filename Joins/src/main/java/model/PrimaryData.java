package model;

public class PrimaryData {
	
	private String name;
	private String mobile;
	
	public PrimaryData(String name, String mobile) {
		this.name = name;
		this.mobile = mobile;
	}

	@Override
	public String toString() {
		return "PrimaryDate [name=" + name + ", mobile=" + mobile + "]";
	}

	public String getName() {
		return name;
	}

	public String getMobile() {
		return mobile;
	}
	
	

}
