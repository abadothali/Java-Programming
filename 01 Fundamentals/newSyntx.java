// JAVA NEW SYNTAX AFTER 2025
// Variables | datatypes & Input | Output:

void main(){

    /* 
    // Variables define -
    String name;
    int age;
    double height;
    float cgpa;
    char section;
    boolean isStudent;

    // varibles assigne and take inputs from the user -
    name = IO.readln("Enter your name: ");
    age = Integer.parseInt(IO.readln("Enter your age: "));
    height = Double.parseDouble(IO.readln("Enter your height: "));
    cgpa = Float.parseFloat(IO.readln("Enter your cgpa: "));
    section = IO.readln("Enter your section: ").charAt(0);
    isStudent = Boolean.parseBoolean(IO.readln("You are student?? true | false: "));
    */

    // Variables define and variables assign - 
    String name = IO.readln("Enter your name: ");
    int age = Integer.parseInt(IO.readln("Enter your age: "));
    double height = Double.parseDouble(IO.readln("Enter your height: "));
    float cgpa = Float.parseFloat(IO.readln("Enter your cgpa: "));
    char section = IO.readln("Enter your section: ").charAt(0);
    boolean isStudent = Boolean.parseBoolean(IO.readln("You are student?? true | false: "));

    // Show output -
    IO.println(name);
    IO.println(age);
    IO.println(height);
    IO.println(cgpa);
    IO.println(section);
    IO.println(isStudent);

    // we can do usinf .formated()
    IO.readln("Name: %s\nage: %d\nheight: %f\ncgpa: %2f\nsectio: %c\nisStudent: %b".formatted(name,age,height,cgpa,section,isStudent));

}
