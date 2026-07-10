public class Nurse extends MedicalStaff{

    private int overTimeHours;

    Nurse(String staffID,String staffName,double baseSalary,int overTimeHours){
        super(staffID,staffName,baseSalary);
        this.overTimeHours = overTimeHours;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + (overTimeHours * 150);
    }
}
