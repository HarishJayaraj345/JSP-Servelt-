package model;

public class Secondorydata {
	
	private String mobile;
	private String address;
	
	public Secondorydata(String mobile, String address) {
		this.mobile = mobile;
		this.address = address;
	}

	@Override
	public String toString() {
		return "Secondorydata [mobile=" + mobile + ", address=" + address + "]";
	}

	public String getMobile() {
		return mobile;
	}

	public String getAddress() {
		return address;
	}
	

}

