import java.util.*;
import java.text.*;
import java.util.stream.Stream;

class Student {
    private int roll_num;
    private Date dose_one;
    private Date dose_two;

    public int getRollNo() {
        return roll_num;
    }

    public Student(int roll_num, String dd_str) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        this.roll_num = roll_num;
        try {
            dose_one = sdf.parse(dd_str);
            dose_two = sdf.parse("30/03/2022");
        } catch (ParseException e) {
            System.out.println("Incorrect Date Format");
        }
    }

    public boolean isEligible() {
        long diff = dose_two.getTime() - dose_one.getTime();
        long diff_days = diff / (1000 * 60 * 60 * 24);
        return diff_days >= 28;
    }
}

class StudentList {
    public Stream<Student> getEligibleList(List<Student> students) {
        return students.stream().filter(s -> s.isEligible());
    }

    public boolean isEmpty(Stream<Student> studentStream) {
        return studentStream.count() == 0;
    }
}

public class Stream2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> full_list = new ArrayList<>();

        int num = sc.nextInt();
        for (int i = 0; i < num; i++) {
            int roll = sc.nextInt();
            String date = sc.next();
            full_list.add(new Student(roll, date));
        }

        StudentList list = new StudentList();
        Stream<Student> eligible_list = list.getEligibleList(full_list);

        if (!list.isEmpty(eligible_list)) {
            System.out.println("The list of eligible students are: ");
            eligible_list = list.getEligibleList(full_list);
            eligible_list.forEach(s -> System.out.println(s.getRollNo()));
        } else {
            System.out.println("There are no eligible students.");
        }

        sc.close();
    }
}
