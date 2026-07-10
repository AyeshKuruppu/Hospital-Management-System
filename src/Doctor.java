public class Doctor extends MedicalStaff{

    public double consultationFee;
    public int noOfConsultation;

    Doctor(String staffID,String staffName,double baseSalary,double consultationFee,int noOfConsultation){
        super(staffID,staffName,baseSalary);
        this.consultationFee = consultationFee;
        this.noOfConsultation = noOfConsultation;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + (consultationFee * noOfConsultation);
    }
}
