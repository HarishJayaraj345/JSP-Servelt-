package model;

public class CombinedData {
	private String name;
	private String mobile;
	private String address;

	public CombinedData(String name, String mobile, String address) {
		this.name = name;
		this.mobile = mobile;
		this.address = address;
	}

	public String getName() {
		return name;
	}

	public String getMobile() {
		return mobile;
	}

	public String getAddress() {
		return address;
	}
	
	@Override
	public String toString() {
	    return name + " " + mobile + " " + address;
	}
}


