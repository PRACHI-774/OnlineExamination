package repository;

import java.util.*;
import model.AddSubjectModel;

public class AddSubjectRepoImpl extends  DBconfig implements  AddSubjectRepo {

		
		List<AddSubjectModel> addsubjectList;
		@Override
		public boolean isAddSubject(AddSubjectModel model) {
			try {

				pstmt=super.con.prepareStatement("insert into subject values('0',?)");
                pstmt.setString(1, model.getSubject_name());				


				int value=pstmt.executeUpdate();
				return value>0?true:false;
			}
			catch(Exception ex)
			{
				System.out.println("Error" +ex);
				return false;
			}
		} 
		
		public Optional<List<AddSubjectModel>> getAllSubject() {
			 try
			 {
				 addsubjectList=new ArrayList<AddSubjectModel>();
				pstmt=con.prepareStatement("select *from subject");
				rs=pstmt.executeQuery();
				while(rs.next())
				{
					AddSubjectModel model=new AddSubjectModel();
					model.setSubject_id(rs.getInt(1));
					model.setSubject_name(rs.getString(2));
					addsubjectList.add(model);
				}
				return Optional.ofNullable(addsubjectList);
			 }
			 catch(Exception ex)
			 {
				 System.out.println("Error" +ex);
				 return null;
			 }
		

		}

		@Override
		public boolean isDeleteSubject(int subject_id) {
			try 
			{
				pstmt=con.prepareStatement("delete from subject where subject_id=?");
				pstmt.setInt(1, subject_id);
				return pstmt.executeUpdate()>0?true:false;
			}
			catch(Exception ex)
			{
				return false;
			}
			
			
		}

		@Override
		public boolean isUpdateSubject(AddSubjectModel model) {
			try {
				pstmt = con.prepareStatement("update subject set subject_name = ? where subject_id = ?");
				pstmt.setString(1, model.getSubject_name());
				pstmt.setInt(2, model.getSubject_id());
				int value = pstmt.executeUpdate();
				if(value > 0) {
					return true;
				}
				else{
					return false;
				}
			} 
			catch (Exception ex) {
				System.out.println("Error is "+ex);
				return false;
			}
			
		}

		

	}
