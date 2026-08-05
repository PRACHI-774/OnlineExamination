package repository;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.Optional;

import model.AddStudentModel;
public class DBconfig
{

	  protected Connection con;
	  protected PreparedStatement pstmt;
	  protected ResultSet rs;
	  public DBconfig()
	  {
		  try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/onlineexam", "root","Prachi@12");
		  }
		  catch(Exception ex)
		  {
			 System.out.println("Error: " +ex);
		  }
	  }
	  public boolean isAddStudent(AddStudentModel model) {
		// TODO Auto-generated method stub
		return false;
	  }
	  public Optional<List<AddStudentModel>> getAllStudents() {
		// TODO Auto-generated method stub
		return null;
	  }


}

