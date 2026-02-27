public class EmployeeData {

    int id;
    FullnameData name;
    double salary;

    public void display() {
        System.out.print(id + " ");
        name.display();
        System.out.println(" " + salary);
    }
}