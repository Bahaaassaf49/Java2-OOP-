package TD_ALL;
import java.time.LocalDate;
public class Employee {
    public final int employmentYear=2016 ;
    public String empName ;
    public LocalDate empBirthDate ;
    public char empGender ;
    public double empSalary ;
    public String toString(){
        return "Employee Name: " + empName + "\n" +
               "Birth Date: " + empBirthDate + "\n" +
               "Gender: " + empGender + "\n" +
               "Salary: " + empSalary ;
    }
        this.empName=empName ;
        if(empGender != 'M' && empGender != 'F') {
            throw new InvalidGenderException("Gender must be 'M' or 'F'");
        }
        this.empGender=empGender ;
        if(empSalary<0) {
            throw new IllegalSalaryException("Salary must be non-negative");
        }
        this.empSalary=empSalary ;
    }
    if(currentYear-empBirthDate.getYear()<21)
        throw new IllegalAgeException("Employee must be at least 18 years old");
    else{ 
        this.empBirthDate=empBirthDate ;
    }

}
