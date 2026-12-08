package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import in.co.rays.proj04.bean.StudentBean;
import in.co.rays.proj04.expetion.ApplicationException;
import in.co.rays.proj04.expetion.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class StudentModel extends BaseModel<StudentBean> {

	@Override
	public long add(StudentBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;

		StudentBean existBean = findByName(bean.getFirstName());

		if (existBean != null) {
			throw new DuplicateRecordException("Student already exists");
		}

		try {

			conn = JDBCDataSource.getConnection();
			
			conn.setAutoCommit(false);


			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO" + getTable() + "VALUES(?,?,?,?,?,?,?,?)");

			pstmt.setLong(1, nextPK());
			pstmt.setString(2, bean.getFirstName());
			pstmt.setString(3, bean.getLastName());
			pstmt.setDate(4, new java.sql.Date(bean.getDob().getTime()));
			pstmt.setString(5, bean.getMobileNo());
			pstmt.setString(6, bean.getEmail());
			pstmt.setLong(7, bean.getCollegeId());
			pstmt.setString(8, bean.getCollegeName());
			pstmt.setString(9, bean.getCreatedBy());
			pstmt.setString(10, bean.getModifiedBy());
			pstmt.setTimestamp(11, bean.getCreatedDatetime());
			pstmt.setTimestamp(12, bean.getModifiedDatetime());

			pstmt.executeUpdate();

			conn.commit();

		} catch (Exception e) {
			JDBCDataSource.getConnection();
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return bean.getId();
	}

	private StudentBean findByName(String firstName) {

		StudentBean bean = findByUniqueColumn("firstName", firstName);
		return bean;
	}

	@Override
	public void update(StudentBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;

		try {

			
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("UPDATE " + getTable()
					+ " SET firstName=?, lastName=?, dob=?, mobileNo=?, email=?, collegeId=?, collegeName=?, createdBy=?, modifiedBy=?, createdDatetime=?, modifiedDatetime=? WHERE id=?");

			pstmt.setString(1, bean.getFirstName());
			pstmt.setString(2, bean.getLastName());
			pstmt.setDate(3, new java.sql.Date(bean.getDob().getTime()));
			pstmt.setString(4, bean.getMobileNo());
			pstmt.setString(5, bean.getEmail());
			pstmt.setLong(6, bean.getCollegeId());
			pstmt.setString(7, bean.getCollegeName());
			pstmt.setString(8, bean.getCreatedBy());
			pstmt.setString(9, bean.getModifiedBy());
			pstmt.setTimestamp(10, bean.getCreatedDatetime());
			pstmt.setTimestamp(11, bean.getModifiedDatetime());
			pstmt.setLong(12, bean.getId());

		} catch (Exception e) {
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

	}

	@Override
	public String getTable() {
		// TODO Auto-generated method stub
		return "st_student";
	}

	@Override
	public StudentBean getBean() {
		// TODO Auto-generated method stub
		return new StudentBean();
	}

	@Override
	public String getWhereClause(StudentBean bean) {
		StringBuffer sql = new StringBuffer("");
		
		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id = " + bean.getId());
			}if (bean.getFirstName() != null && bean.getFirstName().length() > 0) {
				sql.append(" and firstName = '" + bean.getFirstName() + "'");
			}
			
		}

		return sql.toString();
	}
}
