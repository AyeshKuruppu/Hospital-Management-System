abstract public class MedicalStaff {

    protected String staffID;
    protected String staffName;
    protected double baseSalary;

    public MedicalStaff(String staffID,String staffName,double baseSalary){
        this.staffID = staffID;
        this.staffName = staffName;
        this.baseSalary  = baseSalary;
    }

    abstract public double calculateSalary();

    public void printPaySlip(){
        System.out.println("========== Pay Slip " + staffName + " ==========");
        System.out.println("StaffID     : " + staffID);
        System.out.println("Base Salary : " + baseSalary);
        System.out.println("Total       : " + calculateSalary());
    }
}
