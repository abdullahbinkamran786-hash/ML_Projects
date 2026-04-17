package semesterfinalproj;
public class TreeSelector {
    // 1 = linked, 2 = array
    private int selected;
    public LinkedCarBST linkedCar;
    public LinkedCustomerBST linkedCustomer;
    public ArrayCarBST arrayCar;
    public ArrayCustomerBST arrayCustomer;

    public TreeSelector() {
        selected = 1;
        linkedCar = new LinkedCarBST();
        linkedCustomer = new LinkedCustomerBST();
        arrayCar = new ArrayCarBST();
        arrayCustomer = new ArrayCustomerBST();
    }

    public void setSelected(int s) {
        if (s == 1 || s == 2) {
            selected = s;
        }
    }

    public int getSelected() {
        return selected;
    }
    public void insertCar(String reg,int model, String name, int cost) {
        if (selected == 1) {
            linkedCar.insert(reg, model, name, cost);
        } else {
            arrayCar.insert(reg, model, name, cost);
        }
    }

    public CarNode searchCar(int model) {
        if (selected == 1) {
            return linkedCar.search(model);
        } else {
            return arrayCar.search(model);
        }
    }

    public void deleteCar(int model) {
        if (selected == 1) {
            linkedCar.delete(model);
        } else {
            arrayCar.delete(model);
        }
    }

    public void displayCars() {
        if (selected == 1) {
            linkedCar.inorderDisplay();
        } else {
            arrayCar.inorderDisplay();
        }
    }

    public boolean isCarEmpty() {
        if (selected == 1) {
            return linkedCar.isEmpty();
        } else {
            return arrayCar.isEmpty();
        }
    }

    public void insertCustomer(String name, int age, String phone,int cnic7,String prov,String gend) {
        if (selected == 1) {
            linkedCustomer.insert(name, age, phone,cnic7,prov,gend);
        } else {
            arrayCustomer.insert(name, age, phone,cnic7,prov,gend);
        }
    }

    public CustomerNode searchCustomerByCNIC(int cnic) {
        if (selected == 1) {
            return linkedCustomer.searchByCNIC(cnic);
        } else {
            return arrayCustomer.searchByCNIC(cnic);
        }
    }

    public CustomerNode searchCustomerByName(String name) {
        if (selected == 1) {
            return linkedCustomer.searchByName(name);
        } else {
            return arrayCustomer.searchByName(name);
        }
    }

    public void deleteCustomerByCNIC(int cnic) {
        if (selected == 1) {
            linkedCustomer.deleteByCNC(cnic);
        } else {
            arrayCustomer.deleteByCNIC(cnic);
        }
    }

    public void displayCustomers() {
        if (selected == 1) {
            linkedCustomer.inorderDisplay();
        } else {
            arrayCustomer.inorderDisplay();
        }
    }

    public boolean isCustomerEmpty() {
        if (selected == 1) {
            return linkedCustomer.isEmpty();
        } else {
            return arrayCustomer.isEmpty();
        }
    }
}