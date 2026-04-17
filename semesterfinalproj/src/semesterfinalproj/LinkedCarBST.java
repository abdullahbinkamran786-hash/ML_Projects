package semesterfinalproj;
public class LinkedCarBST {
    private CarNode root;
    public LinkedCarBST() {
        root = null;
    }
    public void insert(String regNo, int model, String name, int costPerKm) {
        CarNode node = new CarNode(regNo, model, name, costPerKm);
        root = insertRec(root, node);
    }

    private CarNode insertRec(CarNode r, CarNode node) {
        if (r == null) return node;
        if (node.model < r.model)
        	r.left = insertRec(r.left, node);
        else 
        	r.right =insertRec(r.right, node);
        return r;
    }
    public CarNode search(int model) {
        return searchRec(root, model);
    }
    private CarNode searchRec(CarNode r, int model) {
        if (r == null) return null;
        if (model == r.model) return r;
        if (model < r.model) return searchRec(r.left, model);
        return searchRec(r.right, model);
    }

    public void delete(int model) {
        root = deleteRec(root, model);
    }

    private CarNode deleteRec(CarNode r, int model) {
        if (r == null) return null;
        if (model < r.model) r.left = deleteRec(r.left, model);
        else if (model > r.model) r.right = deleteRec(r.right, model);
        else {
            if (r.left == null) return r.right;
            if (r.right == null) return r.left;
            CarNode succ = minNode(r.right);
            r.regNo = succ.regNo;
            r.model = succ.model;
            r.name = succ.name;
            r.costPerKm = succ.costPerKm;
            r.right = deleteRec(r.right, succ.model);
        }
        return r;
    }

    private CarNode minNode(CarNode r) {
        while (r.left != null) r = r.left;
        return r;
    }

    public void inorderDisplay() {
        inorderRec(root);
    }

    private void inorderRec(CarNode r) {
        if (r == null) return;
        inorderRec(r.left);
        System.out.println("Model: " + r.model + " | Reg: " + r.regNo + " | Name: " + r.name + " | Cost/km: " + r.costPerKm);
        inorderRec(r.right);
    }

    public boolean isEmpty() {
        return root == null;
    }
}
