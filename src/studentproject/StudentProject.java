/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package studentproject;

/**
 *
 * @author sivagamasrinivasan
 */
public class StudentProject {

    public static void main(String[] args) {

        StudentView view = new StudentView();

        Student s1 = new Student();
        StudentController c1 = new StudentController(s1, view);
        c1.setStudentName(RollNo.ONE);
        c1.setStudentRollNo(RollNo.ONE);
        c1.updateView();

        Student s2 = new Student();
        StudentController c2 = new StudentController(s2, view);
        c2.setStudentName(RollNo.TWO);
        c2.setStudentRollNo(RollNo.TWO);
        c2.updateView();

        Student s3 = new Student();
        StudentController c3 = new StudentController(s3, view);
        c3.setStudentName(RollNo.THREE);
        c3.setStudentRollNo(RollNo.THREE);
        c3.updateView();

        Student s4 = new Student();
        StudentController c4 = new StudentController(s4, view);
        c4.setStudentName(RollNo.FOUR);
        c4.setStudentRollNo(RollNo.FOUR);
        c4.updateView();
    }
}
