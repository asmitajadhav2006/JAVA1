package Object;

public class Student {
    

    // Attributes
    String name;
    String teamname;
    int rollNo;

    // Methods
    void study() {
        System.out.println(name + " is studying.");
    }

    void play() {
        System.out.println(teamname + " is playing.");
    }

    void attendance() {
        System.out.println(rollNo + " is attending class.");
    }

    // Main method
    public static void main(String args[]) {

        // Creating an object
        Student s1 = new Student();

        // Assigning values
        s1.name = "Asmita";
        s1.teamname = "India";
        s1.rollNo = 101;

        // Displaying information
        System.out.println("Name: " + s1.name);
        System.out.println("Team Name: " + s1.teamname);
        System.out.println("Roll No: " + s1.rollNo);
        System.out.println();

        // Calling methods
        s1.study();
        s1.play();
        s1.attendance();
    }
}
/*An object is an instance of a class.

In simple words:
- Class = Blueprint or design.
- Object = Real thing created using that blueprint.*/

    
