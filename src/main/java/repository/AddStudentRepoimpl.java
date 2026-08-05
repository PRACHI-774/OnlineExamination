package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.AddStudentModel;

public class AddStudentRepoimpl extends DBconfig implements AddStudentRepo{

	   List<AddStudentModel>addstudentlist;

	   @Override
	   public boolean isAddStudent(AddStudentModel model)
	   {
	   	try
	   	{
	   		pstmt = con.prepareStatement(
	   		"insert into student(student_name,email,password,course,contact,subject_id) values(?,?,?,?,?,?)"
	   		);

	   		pstmt.setString(1, model.getStudent_name());
	   		pstmt.setString(2, model.getEmail());
	   		pstmt.setString(3, model.getPassword());
	   		pstmt.setString(4, model.getCourse());
	   		pstmt.setString(5, model.getContact());
	   		pstmt.setInt(6, model.getSubject_id());

	   		return pstmt.executeUpdate() > 0;
	   	}
	   	catch(Exception e)
	   	{
	   		System.out.println(e);
	   		return false;
	   	}
	   }


	   @Override
	   public Optional<List<AddStudentModel>> getAllStudents()
	   {
	   	try
	   	{
	   		addstudentlist = new ArrayList<>();

	   		pstmt = con.prepareStatement(
	   		"select s.*, sub.subject_name from student s join subject sub on s.subject_id=sub.subject_id"
	   		);

	   		rs = pstmt.executeQuery();

	   		while(rs.next())
	   		{
	   			AddStudentModel model = new AddStudentModel();

	   			model.setStudent_id(rs.getInt("student_id"));
	   			model.setStudent_name(rs.getString("student_name"));
	   			model.setEmail(rs.getString("email"));
	   			model.setPassword(rs.getString("password"));
	   			model.setCourse(rs.getString("course"));
	   			model.setContact(rs.getString("contact"));
	   			model.setSubject_id(rs.getInt("subject_id"));
	   			model.setSubject_name(rs.getString("subject_name"));

	   			addstudentlist.add(model);
	   		}

	   		return Optional.of(addstudentlist);
	   	}
	   	catch(Exception e)
	   	{
	   		System.out.println(e);
	   		return Optional.empty();
	   	}
	   }

	   @Override
	   public boolean isDeleteStudent(int student_id) {
		   try
			{
				pstmt=con.prepareStatement("delete from student where student_id=?");
				pstmt.setInt(1, student_id);
				return pstmt.executeUpdate()>0?true:false;
			}
			catch(Exception ex)
			{
				return false;
			}

	   }


	   @Override
	   public boolean isUpdateStudent(AddStudentModel model)
	   {
	   	try
	   	{
	   		pstmt = con.prepareStatement(
	   			"update student set student_name=?, email=?, password=?, course=?, contact=?,subject_id=? where student_id=?"
	   		);

	   		pstmt.setString(1, model.getStudent_name());
	   		pstmt.setString(2, model.getEmail());
	   		pstmt.setString(3, model.getPassword());
	   		pstmt.setString(4, model.getCourse());
	   		pstmt.setString(5, model.getContact());
	   		pstmt.setInt(6, model.getSubject_id());
	   		pstmt.setInt(7, model.getStudent_id());

	   		int value = pstmt.executeUpdate();

	   		if(value > 0)
	   		{
	   			return true;
	   		}
	   		else
	   		{
	   			return false;
	   		}
	   	}
	   	catch (Exception ex)
	   	{
	   		System.out.println("Error is " + ex);
	   		return false;
	   	}
	   }
	   @Override
	   public Optional<List<AddStudentModel>> getAllSubjects()
	   {
	   	try
	   	{
	   		addstudentlist = new ArrayList<>();

	   		pstmt = con.prepareStatement("select * from subject");

	   		rs = pstmt.executeQuery();

	   		while(rs.next())
	   		{
	   			AddStudentModel model = new AddStudentModel();

	   			model.setSubject_id(rs.getInt("subject_id"));
	   			model.setSubject_name(rs.getString("subject_name"));

	   			addstudentlist.add(model);
	   		}

	   		return Optional.of(addstudentlist);
	   	}
	   	catch(Exception e)
	   	{
	   		System.out.println(e);
	   		return Optional.empty();
	   	}
	   }
}
