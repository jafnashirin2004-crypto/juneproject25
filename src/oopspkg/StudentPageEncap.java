
package oopspkg;

public class StudentPageEncap {
	//data
	String name;
	int regid;

	//code or method
	public void setName(String name) {
		this.name=name;
	}
	public void setRegid(int regid) {
		this.regid=regid;
	}
	
	public String getName() {
		return name;
	}
	public int getRegid() {
		return regid;
	}
}
