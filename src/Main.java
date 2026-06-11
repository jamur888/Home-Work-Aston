import java.util.Date;


public class Main {
    public static void main(String[] args) {
        Immutable student = new Immutable(18,"Александр", new Date());
        int a=student.getAge();
        String n=student.getName();
        Date d=student.getDate();
        a = 25;
        n = "Егор";
        d.setTime(0);
        System.out.println(student.getAge());
        System.out.println(student.getName());
        System.out.println(student.getDate());
    }

}