package semesterfinalproj;

public class ArrayCarBST {
    private final int SIZE = 2048;
    private CarNode[] tree;

    public ArrayCarBST() {
        tree = new CarNode[SIZE];
    }

    public void insert(String regNo, int model, String name, int costPerKm) {
        int idx = 1;
        while (idx < SIZE) {
            if (tree[idx] == null) {
                tree[idx] = new CarNode(regNo, model, name, costPerKm);
                return;
            }
            idx = (model < tree[idx].model) ? idx * 2 : idx * 2 + 1;
//            if(model<tree[idx].model)
//            {
//            	idx=idx*2;
//            }
//            else {
//            	idx=idx*2+1;
//            }
        }
        System.out.println("Array BST full or too deep — insert failed");
    }

    public CarNode search(int model) {
        int idx = 1;
        while (idx < SIZE && tree[idx] != null) {
            if (model == tree[idx].model) return tree[idx];
            idx = (model < tree[idx].model) ? idx * 2 : idx * 2 + 1;
        }
        return null;
    }

//    public void delete(int model) {
//        int idx = findIndex(model);
//        if (idx == -1) {
//            System.out.println("Car not found in array tree");
//            return;
//        }
//        deleteAtIndex(idx);
//    }
//
//    private int findIndex(int model) {
//        int idx = 1;
//        while (idx < SIZE && tree[idx] != null) {
//            if (model == tree[idx].model) return idx;
//            idx = (model < tree[idx].model) ? idx * 2 : idx * 2 + 1;
//        }
//        return -1;
//    }
//
//    private int minIndex(int start) {
//        int idx = start;
//        while (idx * 2 < SIZE && tree[idx * 2] != null) idx = idx * 2;
//        return idx;
//    }
//
//    private void deleteAtIndex(int idx) {
//        if (idx >= SIZE || tree[idx] == null) return;
//        boolean left = (idx * 2 < SIZE && tree[idx * 2] != null);
//        boolean right = (idx * 2 + 1 < SIZE && tree[idx * 2 + 1] != null);
//
//        if (!left && !right) { tree[idx] = null; return; }
//
//        if (!left) {
//            int succ = minIndex(idx * 2 + 1);
//            tree[idx] = tree[succ];
//            deleteAtIndex(succ);
//            return;
//        }
//        if (!right) {
//            int succ = idx * 2;
//            while (succ * 2 + 1 < SIZE && tree[succ * 2 + 1] != null) succ = succ * 2 + 1;
//            tree[idx] = tree[succ];
//            deleteAtIndex(succ);
//            return;
//        }
//        int succ = minIndex(idx * 2 + 1);
//        tree[idx] = tree[succ];
//        deleteAtIndex(succ);
//    }
    public void inorderDisplay() {
        inorderRec(1);
    }
    private void inorderRec(int idx) {
        if (idx >= SIZE || tree[idx] == null) return;
        inorderRec(idx * 2);
        System.out.println("Model: " + tree[idx].model + " | Reg: " + tree[idx].regNo + " | Name: " + tree[idx].name + " | Cost/km: " + tree[idx].costPerKm);
        inorderRec(idx * 2 + 1);
    }

    public boolean isEmpty() {
        for (int i = 1; i < SIZE; i++) if (tree[i] != null) return false;
        return true;
    }
    public void delete(int model) {
        int idx = findIndex(model);
        if (idx == -1) {
            System.out.println("Car not found");
            return;
        }
        deleteAtIndex(idx);
    }
    private int findIndex(int model) {
        int idx = 1;
        while (idx < SIZE && tree[idx] != null) {
            if (model == tree[idx].model) {
                return idx;
            }
            if (model < tree[idx].model) {
                idx = idx * 2;
            } else {
                idx = idx * 2 + 1;
            }
        }
        return -1;
    }
    private int minIndex(int idx) {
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
            copyCar(idx, idx * 2 + 1);
            deleteAtIndex(idx * 2 + 1);
            return;
        }

        // Case 3: Has left child OR both children
        int successor = minIndex(idx * 2 + 1);
        copyCar(idx, successor);
        deleteAtIndex(successor);
    }
    private boolean hasLeft(int idx) {
        return idx * 2 < SIZE && tree[idx * 2] != null;
    }
    private boolean hasRight(int idx) {
        return idx * 2 + 1 < SIZE && tree[idx * 2 + 1] != null;
    }
    private boolean isLeaf(int idx) {
        return !hasLeft(idx) && !hasRight(idx);
    }
    private void copyCar(int target, int source) {
        tree[target].regNo = tree[source].regNo;
        tree[target].model = tree[source].model;
        tree[target].name = tree[source].name;
        tree[target].costPerKm = tree[source].costPerKm;
    }
}
