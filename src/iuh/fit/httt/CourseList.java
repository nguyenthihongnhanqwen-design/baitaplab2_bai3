package iuh.fit.httt;

import java.util.Arrays;

public class CourseList {
    private int count = 0;
    private Course[] courses;

    public CourseList(int size) {
        if (size <= 0)
            throw new IllegalArgumentException("Length of the array must be greater than 0");
        courses = new Course[size];
    }
    public boolean addCourse(Course c) {
        if (exists(c) || count >= courses.length) return false;
        courses[count++] = c;
        return true;
    }

    public boolean exists(Course c) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equals(c.getId())) return true;
        }
        return false;
    }

    public String findDepartmentWithMostCourses() {
        if (count == 0) return null;
        java.util.HashMap<String, Integer> map = new java.util.HashMap<>();
        for (int i = 0; i < count; i++) {
            map.put(courses[i].getDepartment(), map.getOrDefault(courses[i].getDepartment(), 0) + 1);
        }
        String maxDept = null;
        int maxCount = 0;
        for (String dept : map.keySet()) {
            if (map.get(dept) > maxCount) {
                maxDept = dept;
                maxCount = map.get(dept);
            }
        }
        return maxDept;
    }

    public Course findMaxCreditCourse() {
        if (count == 0) return null;
        Course max = courses[0];
        for (int i = 1; i < count; i++) {
            if (courses[i].getCredit() > max.getCredit()) {
                max = courses[i];
            }
        }
        return max;
    }

    public boolean removeCourse(Course c) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equals(c.getId())) {
                courses[i] = courses[count - 1];
                courses[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public Course searchCourse(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equals(id)) return courses[i];
        }
        return null;
    }

    public Course[] searchCourseByDepartment(String dept) {
        Course[] result = new Course[count];
        int index = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getDepartment().equals(dept)) result[index++] = courses[i];
        }
        return Arrays.copyOf(result, index);
    }

    public Course searchCourseById(String id) {
        return searchCourse(id);
    }

    public Course[] sortCourses() {
        Course[] sorted = Arrays.copyOf(courses, count);
        Arrays.sort(sorted, (a, b) -> a.getId().compareTo(b.getId()));
        return sorted;
    }

    public Course[] getCourses() {
        return Arrays.copyOf(courses, count);
    }
}

