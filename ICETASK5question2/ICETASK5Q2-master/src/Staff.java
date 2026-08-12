public abstract class Staff implements IStaff {
    private int StaffNumber;
    private String StaffLocation;
    private String StaffHiringProcess;

    public Staff(StaffModel Model){
        this.StaffNumber = Model.StaffNumber;
        this.StaffLocation = Model.StaffLocation;
        this.StaffHiringProcess = Model.StaffHiringProcess;
    }
    @Override
    public int getStuffNumber() {
        return StaffNumber;
    }

    @Override
    public String getStaffLocation() {
        return StaffLocation;
    }

    @Override
    public String getStaffHiringProcess() {
        return StaffHiringProcess;
    }
}
