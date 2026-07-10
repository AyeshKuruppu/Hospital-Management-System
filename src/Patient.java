public class Patient {

    private int patientID;
    private String name;
    private int age;
    private String ward;
    private boolean isAdmitted ;

    public Patient(int patientID,String name,int age,String ward){
        this.patientID = patientID;
        this.name = name;
        this.age = age;
        this.ward = ward;
        this.isAdmitted = true;
        setName(name);
    }

    public void setName(String name){
        if(name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Name Cannot be Blank");
        }
        this.name = name;
    }

    // constructure change
    public Patient(int patientID, String name){
        this(patientID,name,0,"General");
    }

    public Patient setAge(int age){
        this.age = age;
        return this;
    }

    public Patient setWard(String ward){
        this.ward =  ward;
        return this;
    }

    public void displayPatientInfo(){
        System.out.println("========== Display Patient Info ==========");
        System.out.println("Patient ID : " + this.patientID + " | " +  " Patient Name : " + this.name
        + " | \n" +       "Patient Age : " + this.age +  " | " + "Patient Ward : " + this.ward +  " | " + "Is Admitted : " + this.isAdmitted);
        System.out.println();
    }
}
