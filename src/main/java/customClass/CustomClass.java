package customClass;

class Employee{
    String name;
    String address;
    int id;

    public Employee(String name, String address, int id){
        this.name = name;
        this.address = address;
        this.id = id;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class CustomClass {
    public static void main(String[] args) {
        Employee emp = new Employee("Shivam", "Noida, Uttar Pradesh", 012345);
        System.out.println(emp.getName());
    }
}
