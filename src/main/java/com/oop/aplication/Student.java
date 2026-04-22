package com.oop.aplication;

import java.util.List;

public class Student {

    // Private fields
    private String name;
    private String nim;
    private String major;
    private String faculty;
    private int semester;
    private double gpa;
    private String email;
    private String university;
    private String profileImageUrl;
    private List<String> hobbies;
    private List<Course> courses;
    private List<Achievement> achievements;

    // Default constructor
    public Student() {
    }

    // Parameterized constructor
    public Student(String name, String nim, String major, String faculty,
                   int semester, double gpa, String email, String university,
                   String profileImageUrl, List<String> hobbies,
                   List<Course> courses, List<Achievement> achievements) {
        this.name = name;
        this.nim = nim;
        this.major = major;
        this.faculty = faculty;
        this.semester = semester;
        this.gpa = gpa;
        this.email = email;
        this.university = university;
        this.profileImageUrl = profileImageUrl;
        this.hobbies = hobbies;
        this.courses = courses;
        this.achievements = achievements;
    }

    // Getters
    public String getName() { 
        return name; 
    }
    
    public String getNim() { return nim; }
    public String getMajor() { return major; }
    public String getFaculty() { return faculty; }
    public int getSemester() { return semester; }
    public double getGpa() { return gpa; }
    public String getEmail() { return email; }
    public String getUniversity() { return university; }
    public String getProfileImageUrl() { return profileImageUrl; }
    public List<String> getHobbies() { return hobbies; }
    public List<Course> getCourses() { return courses; }
    public List<Achievement> getAchievements() { return achievements; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setNim(String nim) { this.nim = nim; }
    public void setMajor(String major) { this.major = major; }
    public void setFaculty(String faculty) { this.faculty = faculty; }
    public void setSemester(int semester) { this.semester = semester; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    public void setEmail(String email) { this.email = email; }
    public void setUniversity(String university) { this.university = university; }
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }
    public void setHobbies(List<String> hobbies) { this.hobbies = hobbies; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
    public void setAchievements(List<Achievement> achievements) { this.achievements = achievements; }

    // Custom methods
    public String getGpaCategory() {
        if (gpa >= 3.75) return "Summa Cum Laude";
        else if (gpa >= 3.50) return "Magna Cum Laude";
        else if (gpa >= 3.00) return "Cum Laude";
        else if (gpa >= 2.00) return "Satisfactory";
        else return "Needs Improvement";
    }

    public String getAcademicYear() {
        int year = Integer.parseInt(nim.substring(0, 4));
        return "Angkatan " + year;
    }

    public String getFormattedGpa() {
        return String.format("%.2f", gpa);
    }

    // Nested Course class
    public static class Course {
        private String code;
        private String name;
        private int credits;
        private String grade;

        public Course(String code, String name, int credits, String grade) {
            this.code = code;
            this.name = name;
            this.credits = credits;
            this.grade = grade;
        }

        public String getCode() { return code; }
        public String getName() { return name; }
        public int getCredits() { return credits; }
        public String getGrade() { return grade; }

        public void setCode(String code) { this.code = code; }
        public void setName(String name) { this.name = name; }
        public void setCredits(int credits) { this.credits = credits; }
        public void setGrade(String grade) { this.grade = grade; }
    }

    // Nested Achievement class
    public static class Achievement {
        private String title;
        private String year;
        private String icon;

        public Achievement(String title, String year, String icon) {
            this.title = title;
            this.year = year;
            this.icon = icon;
        }

        public String getTitle() { return title; }
        public String getYear() { return year; }
        public String getIcon() { return icon; }

        public void setTitle(String title) { this.title = title; }
        public void setYear(String year) { this.year = year; }
        public void setIcon(String icon) { this.icon = icon; }
    }
}
