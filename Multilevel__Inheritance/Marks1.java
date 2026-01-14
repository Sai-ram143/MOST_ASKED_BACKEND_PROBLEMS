
package Multilevel__Inheritance;

public class Marks1 extends Student {
    protected int physics;
    protected int chemistry;

    public Marks1(int studentId, String studentName, String studentAddress, int physics, int chemistry) {
        super(studentId, studentName, studentAddress);
        this.physics = physics;
        this.chemistry = chemistry;
    }
    
    @Override
	public String toString() {
		return super.toString()+"Marks1 [physics=" + physics + ", chemistry=" + chemistry + "]";
	}
	
}

