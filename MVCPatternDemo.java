public class MVCPatternDemo {

    public static void main(String[] args) {

        Employee model = new Employee(20242051, "Alamir Kamil Lobbos", "alamir@email.com");
        EmployeeView view = new EmployeeView();
        EmployeeController controller = new EmployeeController(model, view);

        controller.updateView();

        controller.setEmployeeName("Alamir Updated");
        controller.setEmployeeEmail("new@email.com");

        System.out.println("\nAfter Update:");
        controller.updateView();
    }
}
