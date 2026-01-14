package Multilevel__Inheritance;

public class Marks2 extends Marks1 {
    protected int Maths;
    protected int English;
    protected int Sanskrit;

    public Marks2(int studentId, String studentName, String studentAddress, int physics, int chemistry, int english, int sanskrit, int maths) {
        super(studentId, studentName, studentAddress, physics, chemistry);
        this.English = english;
        this.Sanskrit = sanskrit;
        this.Maths = maths;
    }
    
    @Override
    public String toString()
    {
    	return super.toString()+"Marks2 [math=" + Maths + English+ Sanskrit +"]";
    }
}

