package iuh.fit.httt;

public class TestCourse {
    public static void main(String[] args) {
        CourseList courseList = new CourseList(5);

        Course c1 = new Course("C001", "Tieng anh", 9, "Nghe");
        Course c2 = new Course("C002", "Toan", 4, "Toan so");
        Course c3 = new Course("C003", "Toan", 4, "Toan hinh");
        Course c4 = new Course("C004", "Tieng anh", 5, "Viet");
        Course c5 = new Course("C005", "Toan", 5, "Xac xuat");
//        courseList.removeCourse(c1);

        courseList.addCourse(c1);courseList.addCourse(c2);
        courseList.addCourse(c3);courseList.addCourse(c4);
        courseList.addCourse(c5);
        Course[] sx = courseList.sortCourses();
        for (Course c : sx) {
            System.out.println(c.getId() + " - " + c.getTitle());
        }

//        Course[] ta = courseList.searchCourseByDepartment("Tieng anh");
//        Course result = courseList.searchCourseById("C001");
//        if (result != null) {
//            System.out.println(" kq tim kiem cua id: " + result.getId() +"la : "+ result.getTitle());
//        } else {
//            System.out.println("Hong tim thay!");
//        }
//        courseList.removeCourse(c1);

//        Course tin = courseList.findMaxCreditCourse();
//        System.out.println(courseList.addCourse(c1));
//         Sau khi them c1 va c2 -> check c1, c2 , c3
//        System.out.println(courseList.exists(c1));
//        System.out.println(courseList.exists(c2));
//        System.out.println(courseList.exists(c3));
//        System.out.println("Mon co tin chi cao nhat la : " + tin.getDepartment());

//        for (Course c : ta) {
//            System.out.println(c.getId() + " - " + c.getTitle());
//        }
    }
}

