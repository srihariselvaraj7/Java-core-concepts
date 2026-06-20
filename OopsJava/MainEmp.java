public class MainEmp {

    static class Employee {
        int id = 1;
        String name = "hari";
    }

    static class demo1 {
        public Employee getDetails() {
            return new Employee();
        }
    }

    public static void main(String[] args) {

        demo1 d = new demo1();
        Employee e = d.getDetails();

        System.out.println(e.id);
        System.out.println(e.name);
    }
}