public class TestData {

    public static void main(String[] args) {

        EmployeeData e1 = new EmployeeData();
        CustomerData c1 = new CustomerData();
        FullnameData f1 = new FullnameData();
        FullnameData f2 = new FullnameData();

        f1.firstname = "Jane";
        f1.lastname = "Smith";

        f2.firstname = "Robert";
        f2.lastname = "Peterson";

        e1.id = 111;
        e1.name = f2;
        e1.salary = 20000;

        c1.id = 101;
        c1.name = f1;
        c1.tel = "0879208767";

        c1.display();
        e1.display();
    }
}