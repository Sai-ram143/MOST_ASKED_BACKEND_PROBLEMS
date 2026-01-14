/* package StudentGradeCheckApp;

import java.util.Collection;
import java.util.HashMap;
import java.util.Scanner;

public class student {

	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		HashMap<String,String> hm = new HashMap<>();
	
		System.out.println("Enter the choice");
		
	int choice = s.nextInt();
	
		switch(choice)
		{
		
		case 1:	
		System.out.println("Enter the student name");
		String name = s.nextLine();
		System.out.println("Enter the student Grade");
		String gd= s.nextLine();
		
            hm.put(name, gd);
            
            System.out.println("Student List: " +hm);
		
		case 2:
			
		Collection val	= hm.values();
		
		if(val.isEmpty())
		{
		
			System.out.println("Student list is empty");
		}
		
	System.out.println("enter the student to remove");
	String nm = s.nextLine();
	
	        hm.remove(nm);
	        System.out.println("student removed");
		
		case 3:
			
			System.out.println("exit successfully");
			System.exit(0);
			
			default:
				System.out.println(
						"choice is invalid");
		}
	

		
	}

} */


package StudentGradeCheckApp;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class student {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        HashMap<String, String> hm = new HashMap<>();
        
        while (true) {
            System.out.println("\nStudent Grade Book:");
            if (hm.isEmpty()) {
                System.out.println("(No students and grades to display)");
            } else {
                for (Map.Entry<String, String> entry : hm.entrySet()) {
                    System.out.println(entry.getKey() + ": " + entry.getValue());
                }
            }
            
            System.out.println("\nOptions:");
            System.out.println("1. Add Student Grade");
            System.out.println("2. Remove Student Grade");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = s.nextInt();
            s.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    System.out.print("Enter the student name: ");
                    String name = s.nextLine();
                    System.out.print("Enter the student grade: ");
                    String grade = s.nextLine();
                    hm.put(name, grade);
                    System.out.println("Grade added for " + name);
                    break;
                    
                case 2:
                    if (hm.isEmpty()) {
                        System.out.println("The grade book is empty.");
                    } else {
                        System.out.print("Enter the student name to remove: ");
                        String nm = s.nextLine();
                        if (hm.containsKey(nm)) {
                            hm.remove(nm);
                            System.out.println("Student " + nm + " removed.");
                        } else {
                            System.out.println("Student not found.");
                        }
                    }
                    break;
                    
                case 3:
                    System.out.println("Exiting the program. Goodbye!");
                    s.close();
                    System.exit(0);
                    
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
        }
    }
}

