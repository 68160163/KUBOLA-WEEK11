public class CustomerData {

    int id;
    FullnameData name;
    String tel;

    public void display() {
        System.out.print(id + " ");
        name.display();
        System.out.println(" " + tel);
    }
}