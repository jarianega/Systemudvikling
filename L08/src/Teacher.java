public class Teacher extends Person {

    private double salary;
    private String teacherId;

    public Teacher(String name, String address, String qualification, double salary, String teacherId) {
        super(name, address, qualification);
        this.salary = salary;
        this.teacherId = teacherId;
    }

    public double getSalary(){
        return salary;
    }

    public void setSalary(double salary){
        this.salary = salary;
    }

    public void udskrivPerson(){
        super.udskrivPerson();
        System.out.println("Løn: " + salary);
        System.out.println("ID: " + teacherId);
    }

    public double yearlySalary(){
        double yearlySalaray = (salary*12)*1.125;
        return yearlySalaray;
    }

    public boolean betalerTopSkat(){
        boolean betalerTopSkat = false;
        if(salary > 50000){
            betalerTopSkat = true;
        }
        return betalerTopSkat;
    }
}
