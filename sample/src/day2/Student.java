package day2;

public record Student(int regno, String stdname) {
	public int regno() {
		return regno;
	}
	
	public String stdname() {
		return stdname;
	}
}
