/**
 * TD8 - Displays the tuition fees of each type of student, using polymorphism.
 */
public class TestTD8 {
    public static void main(String[] args) {

        Major mechanical = new Industrial("Mechanical Engineering", 5000, 0.10); // industrial
        Major business   = new Office("Business Administration", 4000);          // administrative

        // One array of Student: each element is a different kind of student
        Student[] students = {
            new Foreign("John (foreign)", mechanical),
            new Foreign("Anna (foreign)", business),
            new Domiciled("Karim (domiciled)", mechanical),
            new Domiciled("Rita (domiciled)", business),
            new Citizen("Bahaa (citizen)", mechanical),
            new Citizen("Layla (citizen)", business)
        };

        System.out.println("Tuition fees per student");
        System.out.println("------------------------");
        for (Student s : students) {
            // polymorphism: calculateFees() runs the version of the real type
            System.out.println(s.getName() + " | major: " + s.getMajor().getName()
                    + " | fees = " + s.calculateFees() + "$");
        }
    }
}
