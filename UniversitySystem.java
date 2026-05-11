import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UniversitySystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // قائمة المواد
        List<Course> courses = new ArrayList<>();
        courses.add(new Course("جافا", "أحد-ثلاثاء", "08:00 - 09:30"));
        courses.add(new Course("بيانات", "أحد-ثلاثاء", "08:00 - 09:30"));
        courses.add(new Course("شبكات", "أحد-ثلاثاء", "10:00 - 11:30"));
        courses.add(new Course("ذكاء", "اثنين-أربعاء", "08:00 - 09:30"));
        courses.add(new Course("أمن", "اثنين-أربعاء", "10:00 - 11:30"));
        courses.add(new Course("هندسة", "اثنين-أربعاء", "01:00 - 02:30"));
        courses.add(new Course("رياضيات", "أحد-ثلاثاء", "12:00 - 01:30"));
        courses.add(new Course("فيزياء", "خميس", "09:00 - 12:00"));

        // قائمة الطلاب
        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student("صالح الشمري", "20241"));
        studentList.add(new Student("بندر الحربي", "20242"));
        studentList.add(new Student("نواف العنزي", "20243"));
        studentList.add(new Student("عزيم التميمي", "20244"));
        studentList.add(new Student("ماجد الشمري", "20245"));
        studentList.add(new Student("راكان الحربي", "20251"));
        studentList.add(new Student("ثامر العنزي", "20252"));
        studentList.add(new Student("عبدالإله التميمي", "20253"));
        studentList.add(new Student("زياد الشمري", "20254"));
        studentList.add(new Student("سعود الحربي", "20255"));

        // تحميل التسجيلات السابقة من ملف الحفظ
        DataManager.loadRegistrations(studentList, courses);

        while (true) {
            System.out.println("\n==========================================");
            System.out.print("اكتب رقمك الجامعي أو اكتب 'خروج': ");

            if (!input.hasNextLine()) {
                break;
            }

            String loginId = input.nextLine().trim();

            if (loginId.equalsIgnoreCase("خروج")) {
                break;
            }

            if (loginId.isEmpty()) {
                continue;
            }

            // البحث عن الطالب
            Student currentStudent = null;

            for (Student s : studentList) {
                if (s.getId().equals(loginId)) {
                    currentStudent = s;
                    break;
                }
            }

            if (currentStudent == null) {
                System.out.println("❌ الرقم الجامعي غير موجود.");
                continue;
            }

            System.out.println("\nحياك الله يا " + currentStudent.getName());

            while (true) {
                System.out.println("\nالمواد المتاحة للتسجيل:");
                System.out.printf("%-10s | %-15s | %-15s | %-5s\n", "المادة", "الأيام", "الوقت", "المقاعد");

                for (Course c : courses) {
                    System.out.printf(
                        "%-10s | %-15s | %-15s | (%d/4)\n",
                        c.getName(),
                        c.getDays(),
                        c.getTimeSlot(),
                        c.getCurrentEnrolled()
                    );
                }

                System.out.print("\nاكتب اسم المادة أو اكتب 'خروج': ");

                if (!input.hasNextLine()) {
                    break;
                }

                String action = input.nextLine().trim();

                if (action.equalsIgnoreCase("خروج")) {
                    break;
                }

                if (action.isEmpty()) {
                    continue;
                }

                // البحث عن المادة
                Course selected = null;

                for (Course c : courses) {
                    if (c.getName().equalsIgnoreCase(action)) {
                        selected = c;
                        break;
                    }
                }

                if (selected == null) {
                    System.out.println("❌ المادة غير موجودة.");
                    continue;
                }

                System.out.print("هل أنت متأكد أو تود الإضافة أو الخروج؟ (تأكيد / اضافة / خروج): ");

                if (!input.hasNextLine()) {
                    break;
                }

                String choice = input.nextLine().trim();

                if (choice.equalsIgnoreCase("تأكيد")) {
                    boolean success = currentStudent.registerCourse(selected);

                    if (success) {
                        DataManager.saveRegistrations(studentList);
                        System.out.println("✅ تم حفظ التغييرات في ملف registrations.txt");
                        break;
                    }

                } else if (choice.equalsIgnoreCase("اضافة") || choice.equalsIgnoreCase("إضافة")) {
                    boolean success = currentStudent.registerCourse(selected);

                    if (success) {
                        DataManager.saveRegistrations(studentList);
                        System.out.println("✅ تم حفظ التغييرات في ملف registrations.txt");
                    }

                } else if (choice.equalsIgnoreCase("خروج")) {
                    break;

                } else {
                    System.out.println("⚠️ اختيار غير صحيح.");
                }
            }

            currentStudent.showSchedule();
            System.out.println("\nتم تسجيل خروجك.. العودة لشاشة الدخول.");
        }

        input.close();
        System.out.println("\nتم إنهاء النظام.");
    }
}
