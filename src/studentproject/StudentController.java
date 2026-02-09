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
public class StudentController 
{
   private Student model;
   private StudentView view;

   public StudentController(Student model, StudentView view){
      this.model = model;
      this.view = view;
   }

   public void setStudentName(RollNo name){
      model.setName(name);		
   }

   public RollNo getStudentName(){
      return model.getName();		
   }

   public void setStudentRollNo(RollNo rollNo){
      model.setRollNo(rollNo);		
   }

   public RollNo getStudentRollNo(){
      return model.getRollNo();		
   }

   public void updateView()
   {				
      view.printStudentDetails(model.getName(), model.getRollNo());
   }	
}
