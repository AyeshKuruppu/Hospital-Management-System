public class Staff {


    public static final String HOSPITAL_NAME = "City General Hospital";
    public static final int MAX_WARD_CAPACITY = 30;

    private static int staffCount = 0;

    String staffID;
    String staffName;
    String department;

    public Staff(String staffID,String staffName,String department){
        this.staffID = staffID;
        this.staffName = staffName;
        this.department = department;
        staffCount ++;
    }

    public static void displayHospitalInfo(){
        System.out.println("========== Hospital Info ==========");
        System.out.println("Hospital        : "  + HOSPITAL_NAME);
        System.out.println("Max Capacity    : "  + MAX_WARD_CAPACITY + " per ward");
        System.out.println("Staff on Record : "  + staffCount);
    }

    public void displayStaffDetails(){
        System.out.println("[" + staffID + "]" + " " + staffName + " - " + department);
    }
}
