package semesterfinalproj;
public class CarNode {
	public String regNo;
	public int model;
	public String name;
	public int costPerKm;


	// linked BST pointers
	public CarNode left;
	public CarNode right;


	public CarNode(String regNo, int model, String name, int costPerKm) {
		this.regNo = regNo;
		this.model = model;
		this.name = name;
		this.costPerKm = costPerKm;
		this.left = null;
		this.right = null;
	}
}