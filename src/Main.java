//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Patient patient1 = new Patient(1001,"Alice Brown",35,"ICU");
        patient1.displayPatientInfo();

        Patient patient2 = new Patient(1002,"Bob Perera",47,"Cardiology");
        patient2.displayPatientInfo();

        Patient patient4 = new Patient(1003,"Bob");
        patient4.setAge(45).setWard("Cardiology").displayPatientInfo();


        Staff.displayHospitalInfo();
        Staff staff1 = new Staff("S001","Dr. Nima Fernando","Cardiology");
        Staff staff2 = new Staff("S002","Nurse Priya Perera","ICU");
        Staff staff3 = new Staff("S003","Dr. Amara Silva","Neurology");

        Staff.displayHospitalInfo();

        System.out.println("========== Staff Info ==========");
        staff1.displayStaffDetails();
        staff2.displayStaffDetails();
        staff3.displayStaffDetails();

        // important //
        MedicalStaff[] medicalStaffs = new MedicalStaff[4];

        medicalStaffs[0] = new Doctor("D001","Dr. Nimal Frenando",5000.0,300,10);
        medicalStaffs[1] = new Doctor("D002","Dr. Priya Silva",5500.0,250,12);
        medicalStaffs[2] = new Nurse("N001","Nurse Ana Mendes",3000.0,40);
        medicalStaffs[3] = new Nurse("N002","Nurse Kumari Perera",2800,35);

        for(MedicalStaff ms : medicalStaffs){
            ms.printPaySlip();
            System.out.print(" ");
        }
        System.out.println(" ");

        Patient patient3 = new Patient(1001,"Alice Brown",35,"ICU");
        patient3.displayPatientInfo();

        patient3.setAge(-10);
        patient3.setAge(150);
        patient3.setWard(" ");
        patient3.setName(" Nimal ");
    }


}