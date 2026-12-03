
    import java.util.Scanner;
    public class EmployeeOvertime {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int hours = sc.nextInt();

        int regularPay = 200;
        int overtimePay = 300;
        int regularHours = 40;

        int salary;

        if (hours <= regularHours) {
            salary = hours * regularPay;
        } else {
            int overtimeHours = hours - regularHours;

            salary = (regularHours * regularPay) +
                     (overtimeHours * overtimePay);
        }

        System.out.println("Total Salary = Rs." + salary);
    }
}

