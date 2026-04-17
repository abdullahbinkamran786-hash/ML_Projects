package semesterfinalproj;
public class ArrayCustomerBST {
    private final int SIZE = 2048;
    private CustomerNode[] tree;

    public ArrayCustomerBST() {
        tree = new CustomerNode[SIZE];
        for (int i = 0; i < SIZE; i++) {
            tree[i] = null;
        }
    }
    public void insert(String name, int age, String phone,int cnic7,String prov,String gend) {
        int idx = 1;
        while (idx < SIZE) {
            if (tree[idx] == null) {
                tree[idx] = new CustomerNode(name, age, phone,cnic7,prov,gend);
                return;
            }
            if (age < tree[idx].age) {
                idx = idx * 2;
            } else {
                idx = idx * 2 + 1;
            }
        }
        System.out.println("Array Customer BST full or too deep  insert failed");
    }
    public CustomerNode searchByCNIC(int cnic) {
        int idx = 1;
        while (idx < SIZE && tree[idx] != null) {
            if (cnic == tree[idx].cnic7) {
                return tree[idx];
            }
            if (cnic < tree[idx].cnic7) {
                idx = idx * 2;
            } else {
                idx = idx * 2 + 1;
            }
        }
        return null;
    }
    public CustomerNode searchByName(String name) 
    {
        for (int i = 1; i < SIZE; i++) {
            if (tree[i] != null && tree[i].name.equals(name)) {
                return tree[i];
            }
        }
        return null;
    }

//    public void deleteByCNIC(int cnic) {
//        int idx = findIndex(cnic);
//        if (idx == -1) {
//            System.out.println("Customer not found in array tree");
//            return;
//        }
//        deleteAtIndex(idx);
//    }
//
//    private int findIndex(int cnic) {
//        int idx = 1;
//        while (idx < SIZE && tree[idx] != null) {
//            if (cnic == tree[idx].cnic7) {
//                return idx;
//            }
//            if (cnic < tree[idx].cnic7) {
//                idx = idx * 2;
//            } else {
//                idx = idx * 2 + 1;
//            }
//        }
//        return -1;
//    }
//
   
//
//    private void deleteAtIndex(int idx) {
//        if (idx >= SIZE || tree[idx] == null) {
//            return;
//        }
//
//        boolean left = (idx * 2 < SIZE && tree[idx * 2] != null);
//        boolean right = (idx * 2 + 1 < SIZE && tree[idx * 2 + 1] != null);
//
//        if (!left && !right) {
//            tree[idx] = null;
//            return;
//        }
//
//        if (!left && right) {
//            int succ = minIndex(idx * 2 + 1);
//            tree[idx].name = tree[succ].name;
//            tree[idx].age = tree[succ].age;
//            tree[idx].phone = tree[succ].phone;
//            tree[idx].cnic = tree[succ].cnic;
//            tree[idx].cnic7 = tree[succ].cnic7;
//            deleteAtIndex(succ);
//            return;
//        }
//        if (left && !right) {
//            int succ = idx * 2;
//            while (succ * 2 + 1 < SIZE && tree[succ * 2 + 1] != null) {
//                succ = succ * 2 + 1;
//            }
//            tree[idx].name = tree[succ].name;
//            tree[idx].age = tree[succ].age;
//            tree[idx].phone = tree[succ].phone;
//            tree[idx].cnic = tree[succ].cnic;
//            tree[idx].cnic7 = tree[succ].cnic7;
//            deleteAtIndex(succ);
//            return;
//        }
//        int succ = minIndex(idx * 2 + 1);
//        tree[idx].name = tree[succ].name;
//        tree[idx].age = tree[succ].age;
//        tree[idx].phone = tree[succ].phone;
//        tree[idx].cnic = tree[succ].cnic;
//        tree[idx].cnic7 = tree[succ].cnic7;
//        deleteAtIndex(succ);
//    }
    public void inorderDisplay() {
        inorderRec(1);
    }
    private void inorderRec(int idx) {
        if (idx >= SIZE) {
            return;
        }
        if (tree[idx] == null) {
            return;
        }
        
        inorderRec(idx * 2);
        System.out.println("Name: " + tree[idx].name + 
                          " | Age: " + tree[idx].age + 
                          " | Phone: " + tree[idx].phone+
                          " | CNIC: " + tree[idx].cnic);
        inorderRec(idx * 2 + 1);
    }
    public boolean isEmpty() {
        for (int i = 1; i < SIZE; i++) {
            if (tree[i] != null) {
                return false;
            }
        }
        return true;
    }
    
    
    
    
    
//    ------------------------------------
    
    
    
    
    
    
    private boolean hasLeft(int idx) {
        return idx * 2 < SIZE && tree[idx * 2] != null;
    }

    private boolean hasRight(int idx) {
        return idx * 2 + 1 < SIZE && tree[idx * 2 + 1] != null;
    }

    private boolean isLeaf(int idx) {
        return !hasLeft(idx) && !hasRight(idx);
    }

    private void copyNode(int target, int source) {
        tree[target].name = tree[source].name;
        tree[target].age = tree[source].age;
        tree[target].phone = tree[source].phone;
        tree[target].cnic = tree[source].cnic;
        tree[target].cnic7 = tree[source].cnic7;
    }
    public void deleteByCNIC(int cnic7) {
        int idx = findIndex(cnic7);
        if (idx == -1) {
            System.out.println("Customer not found");
            return;
        }
        deleteAtIndex(idx);
    }
    private int findIndex(int cnic7) {
        int idx = 1;

        while (idx < SIZE && tree[idx] != null) {
            if (cnic7 == tree[idx].cnic7) {
                return idx;
            }
            if (cnic7 < tree[idx].cnic7) {
                idx = idx * 2;
            } else {
                idx = idx * 2 + 1;
            }
        }
        return -1;
    }
    private int minIndex(int start) {
        int idx = start;
        while (idx * 2 < SIZE && tree[idx * 2] != null) {
            idx = idx * 2;
        }
        return idx;
    }
    private void deleteAtIndex(int idx) {

        // Case 1: Leaf node
        if (isLeaf(idx)) {
            tree[idx] = null;
            return;
        }

        // Case 2: Only right child
        if (hasRight(idx) && !hasLeft(idx)) {
            copyNode(idx, idx * 2 + 1);
            deleteAtIndex(idx * 2 + 1);
            return;
        }

        // Case 3: Has left child (or both children)
        int successor = minIndex(idx * 2 + 1);
        copyNode(idx, successor);
        deleteAtIndex(successor);
    }


}