public class Student {
    private int id;
    private String name;
    private String surname;
    private double gpa;



    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getSur(){
        return surname;
    }

    public double getGPA(){
        return gpa;
    }
    public void setGPA(double Gpa){
        gpa = Gpa;
    }

    public void setName(String name){
        this.name = name;
    }

}
