public class Course {
    // بيانات المادة
    private String name;
    private String days;
    private String timeSlot;

    // عدد المقاعد ثابت 4
    private int maxCapacity = 4;

    // عدد الطلاب المسجلين حالياً
    private int currentEnrolled = 0;

    // Constructor لإنشاء مادة جديدة
    public Course(String n, String d, String t) {
        name = n;
        days = d;
        timeSlot = t;
    }

    // إرجاع اسم المادة
    public String getName() {
        return name;
    }

    // إرجاع أيام المادة
    public String getDays() {
        return days;
    }

    // إرجاع وقت المادة
    public String getTimeSlot() {
        return timeSlot;
    }

    // إرجاع عدد المسجلين
    public int getCurrentEnrolled() {
        return currentEnrolled;
    }

    // التحقق هل المادة ممتلئة
    public boolean isFull() {
        return currentEnrolled >= maxCapacity;
    }

    // زيادة عدد الطلاب المسجلين
    public void enroll() {
        currentEnrolled++;
    }

    // التحقق من تعارض الوقت بين مادتين
    public boolean hasConflictWith(Course other) {
        return this.days.equals(other.days) && this.timeSlot.equals(other.timeSlot);
    }
}
