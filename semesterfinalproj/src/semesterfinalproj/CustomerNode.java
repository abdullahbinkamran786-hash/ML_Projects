package semesterfinalproj;
public class CustomerNode {
	public String name;
	public int age;
	public String phone;
	public String cnic;
	public int cnic7;
	public CustomerNode left;
	public CustomerNode right;


	public CustomerNode(String name, int age, String phone,int cnic7,String prov,String gend) {
		this.name = name;
		this.age = age;
		this.phone = phone;
		this.cnic7=cnic7;
		this.cnic=prov+"-"+cnic7+"-"+gend;
		this.left = null;
		this.right = null;
	}
}