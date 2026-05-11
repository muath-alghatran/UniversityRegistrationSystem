import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Scanner;

public class DataManager {
    // اسم ملف الحفظ
    private static final String FILE_NAME = "registrations.txt";

    // تحميل التسجيلات السابقة من الملف
    public static void loadRegistrations(List<Student> students, List<Course> courses) {
        File file = new File(FILE_NAME);

        // إذا الملف غير موجود، يعني أول تشغيل للنظام
        if (!file.exists()) {
            return;
        }

        try {
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();

                if (line.isEmpty()) {
                    continue;
                }

                // صيغة التخزين:
                // studentId;courseName
                String[] parts = line.split(";", 2);

                if (parts.length != 2) {
                    continue;
                }

                String studentId = parts[0];
                String courseName = parts[1];

                Student student = findStudentById(students, studentId);
                Course course = findCourseByName(courses, courseName);

                if (student != null && course != null) {
                    student.loadCourse(course);
                }
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("⚠️ لم يتم العثور على ملف الحفظ.");
        }
    }

    // حفظ جميع التسجيلات الحالية في الملف
    public static void saveRegistrations(List<Student> students) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME));

            for (Student s : students) {
                for (Course c : s.getConfirmedCourses()) {
                    writer.println(s.getId() + ";" + c.getName());
                }
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("❌ حدث خطأ أثناء حفظ البيانات.");
        }
    }

    // البحث عن طالب بالرقم الجامعي
    private static Student findStudentById(List<Student> students, String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    // البحث عن مادة بالاسم
    private static Course findCourseByName(List<Course> courses, String name) {
        for (Course c : courses) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }
}
