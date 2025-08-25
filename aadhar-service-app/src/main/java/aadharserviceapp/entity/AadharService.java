package aadharserviceapp.entity;

public class AadharService {
	private int aadharNo;
	private String name;
	private String address;
	public int getAadharNo() {
		return aadharNo;
	}
	public void setAadharNo(int aadharNo) {
		this.aadharNo = aadharNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "AadharService [aadharNo=" + aadharNo + ", name=" + name + ", address=" + address + "]";
	}
	
}
