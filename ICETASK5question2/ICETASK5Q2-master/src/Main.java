void main() {
    StaffModel model = new StaffModel();
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter current stuff number: ");
    model.StaffNumber = scanner.nextInt();

    scanner.nextLine();

    System.out.print("Enter current stuff location: ");
    model.StaffLocation = scanner.nextLine();


    StaffHiring staffHiring = new StaffHiring(model);
    staffHiring.printStaffHiring();
}
