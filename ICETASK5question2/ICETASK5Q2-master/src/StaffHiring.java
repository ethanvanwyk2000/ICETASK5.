public class StaffHiring extends Staff{
    public StaffHiring(StaffModel Model) {
        super(Model);
    }

    public String StaffHiringProcess(){
        if (getStuffNumber() < 20){
            return "Yes";
        }
        else {
            return "No";
        }
    }
    public void printStaffHiring(){
        System.out.println("STAFF HIRING REPORT");
        System.out.println("******************************");
        System.out.println("LOCATION: " +getStaffLocation());
        System.out.println("STAFF NUMBER: " + getStuffNumber());
        System.out.println("HIRE STAFF: " + StaffHiringProcess());
    }
}
