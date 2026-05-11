import java.util.ArrayList;
import java.util.List;

public class Student {
    // بيانات الطالب
    private String name;
    private String id;

    // قائمة المواد المسجلة للطالب
    private List<Course> confirmedCourses = new ArrayList<>();

    // Constructor لإنشاء طالب
    public Student(String n, String i) {
        name = n;
        id = i;
    }

    // إرجاع اسم الطالب
    public String getName() {
        return name;
    }

    // إرجاع الرقم الجامعي
    public String getId() {
        return id;
    }

    // إرجاع قائمة المواد المسجلة
    public List<Course> getConfirmedCourses() {
        return confirmedCourses;
    }

    // التحقق هل الطالب سجل نفس المادة من قبل
    private boolean alreadyRegistered(Course selectedCourse) {
        for (Course c : confirmedCourses) {
            if (c.getName().equalsIgnoreCase(selectedCourse.getName())) {
                return true;
            }
        }
        return false;
    }

    // تسجيل مادة جديدة للطالب
    public boolean registerCourse(Course selectedCourse) {

        // التحقق من امتلاء المادة
        if (selectedCourse.isFull()) {
            System.out.println("❌ المادة ممتلئة!");
            return false;
        }

        // فحص المواد المسجلة مسبقاً
        for (Course c : confirmedCourses) {

            // منع تسجيل نفس المادة مرتين
            if (c.getName().equalsIgnoreCase(selectedCourse.getName())) {
                System.out.println("⚠️ أنت مسجل بالفعل في مادة: " + selectedCourse.getName());
                return false;
            }

            // منع تعارض الوقت
            if (c.hasConflictWith(selectedCourse)) {
                System.out.println("⚠️ يوجد تعارض وقت مع مادة: " + c.getName());
                return false;
            }
        }

        // إضافة المادة لقائمة الطالب
        confirmedCourses.add(selectedCourse);

        // زيادة عدد المسجلين في المادة
        selectedCourse.enroll();

        System.out.println("✅ تم تسجيل مادة [" + selectedCourse.getName() + "] بنجاح.");
        return true;
    }

    // تحميل مادة محفوظة من الملف عند تشغيل البرنامج
    public void loadCourse(Course c) {
        if (!alreadyRegistered(c) && !c.isFull()) {
            confirmedCourses.add(c);
            c.enroll();
        }
    }

    // عرض جدول الطالب
    public void showSchedule() {
        System.out.println("\n--------------------------------------------------");
        System.out.println("الجدول الرسمي للطالب: " + name + " (" + id + ")");

        if (confirmedCourses.isEmpty()) {
            System.out.println("لا توجد مواد مسجلة حالياً.");
        } else {
            for (Course c : confirmedCourses) {
                System.out.println("- " + c.getName() + " | " + c.getDays() + " | " + c.getTimeSlot());
            }
        }

        System.out.println("--------------------------------------------------");
    }
}
