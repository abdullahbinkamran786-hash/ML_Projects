package semesterfinalproj;
public class LinkedCustomerBST {
    private CustomerNode root;

    public void insert(String name, int age, String phone,int cnic7,String prov,String gend) {
        CustomerNode node = new CustomerNode(name, age, phone,cnic7,prov,gend);
        root = insertRec(root, node);
    }

    private CustomerNode insertRec(CustomerNode r, CustomerNode node) {
        if (r == null) {
            return node;
        }
        if (node.cnic7 < r.cnic7) {
            r.left = insertRec(r.left, node);
        } else {
            r.right = insertRec(r.right, node);
        }
        return r;
    }
    public CustomerNode searchByCNIC(int cnic) {
        return searchByCNICRec(root, cnic);
    }

    private CustomerNode searchByCNICRec(CustomerNode r, int cnic) {
        if (r == null) {
            return null;
        }
        if (cnic == r.cnic7) {
            return r;
        }
        if (cnic < r.cnic7) {
            return searchByCNICRec(r.left,cnic);
        }
        return searchByCNICRec(r.right,cnic);
    }

    // Search by name requires traversal because key = age
    public CustomerNode searchByName(String name) {
        return searchByNameRec(root, name);
    }

    private CustomerNode searchByNameRec(CustomerNode r, String name) {
        if (r == null) {
            return null;
        }
        if (r.name.equals(name)) {
            return r;
        }
        CustomerNode left = searchByNameRec(r.left, name);
        if (left != null) {
            return left;
        }
        return searchByNameRec(r.right, name);
    }

    public void deleteByCNC(int cnic) {
        root = deleteRec(root, cnic);
    }

    private CustomerNode deleteRec(CustomerNode r, int cnic) {
        if (r == null) {
            return null;
        }
        if (cnic < r.cnic7) {
            r.left = deleteRec(r.left,cnic);
        } else if (cnic > r.cnic7) {
            r.right = deleteRec(r.right,cnic);
        } else {
            if (r.left == null && r.right == null) {
                return null;
            }
            if (r.left == null) {
                return r.right;
            }
            if (r.right == null) {
                return r.left;
            }
            
            CustomerNode succ = minNode(r.right);
            r.name = succ.name;
            r.age = succ.age;
            r.phone = succ.phone;
            r.right = deleteRec(r.right, succ.cnic7);
        }
        return r;
    }
    private CustomerNode minNode(CustomerNode r) {
        while (r.left != null) {
            r = r.left;
        }
        return r;
    }
    public void inorderDisplay() {
        inorderRec(root);
    }
    public String name;
	public int age;
	public String phone;
	public String cnic;
	public int cnic7;
	public CustomerNode left;
	public CustomerNode right;
    private void inorderRec(CustomerNode root2) {
        if (root2 == null) return;
        inorderRec(root2.left);
        System.out.println("Name: " + root2.name + " | Phone: " + root2.phone + " | Cnic: " + root2.cnic + " | Age: " + root2.age);
        inorderRec(root2.right);
    }
 
    public boolean isEmpty() {
        return root == null;
    }
}