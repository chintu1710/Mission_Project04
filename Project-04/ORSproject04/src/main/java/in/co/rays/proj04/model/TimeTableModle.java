package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import in.co.rays.proj04.bean.TimeTableBean;
import in.co.rays.proj04.expetion.ApplicationException;
import in.co.rays.proj04.expetion.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class TimeTableModle extends BaseModel<TimeTableBean> {

	@Override
	public long add(TimeTableBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;

		try {

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO" + getTable() + "VALUES(?,?,?,?,?,?,?,?)");

			pstmt.setLong(1, nextPK());
			pstmt.setString(2, bean.getSemester());
			pstmt.setString(3, bean.getDescription());
			pstmt.setDate(4, new java.sql.Date(bean.getExam_date().getTime()));
			pstmt.setString(5, bean.getExam_time());
			pstmt.setLong(6, bean.getCourse_id());
			pstmt.setString(7, bean.getCourse_name());
			pstmt.setLong(8, bean.getSubject_id());
			pstmt.setString(9, bean.getSubject_name());
			pstmt.setString(10, bean.getCreatedBy());
			pstmt.setString(11, bean.getModifiedBy());
			pstmt.setTimestamp(12, bean.getCreatedDatetime());
			pstmt.setTimestamp(13, bean.getModifiedDatetime());

			pstmt.executeUpdate();

			System.out.println("Record inserted successfully");

		} catch (Exception e) {
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return bean.getId();
	}

	@Override
	public void update(TimeTableBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;

		try {

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("UPDATE " + getTable()
					+ " SET semester=?, description=?, exam_date=?, exam_time=?, course_id=?, course_name=?, subject_id=?, subject_name=?, createdBy=?, modifiedBy=?, createdDatetime=?, modifiedDatetime=? WHERE id=?");

			pstmt.setString(1, bean.getSemester());
			pstmt.setString(2, bean.getDescription());
			pstmt.setDate(3, new java.sql.Date(bean.getExam_date().getTime()));
			pstmt.setString(4, bean.getExam_time());
			pstmt.setLong(5, bean.getCourse_id());
			pstmt.setString(6, bean.getCourse_name());
			pstmt.setLong(7, bean.getSubject_id());
			pstmt.setString(8, bean.getSubject_name());
			pstmt.setString(9, bean.getCreatedBy());
			pstmt.setString(10, bean.getModifiedBy());
			pstmt.setTimestamp(11, bean.getCreatedDatetime());
			pstmt.setTimestamp(12, bean.getModifiedDatetime());
			pstmt.setLong(13, bean.getId());

			pstmt.executeUpdate();

		} catch (Exception e) {
			JDBCDataSource.trnRollBack(conn);
		} finally {

			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public String getTable() {
		// TODO Auto-generated method stub
		return "st_timetable";
	}

	@Override
	public TimeTableBean getBean() {
		// TODO Auto-generated method stub
		return new TimeTableBean();
	}

	@Override
	public String getWhereClause(TimeTableBean bean) {
		
		StringBuffer sql = new StringBuffer();
		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id = " + bean.getId());
			}
		}
		if (bean.getCourse_id() > 0) {
		sql.append(" and course_id = " + bean.getCourse_id());

		}
		return sql.toString();
	}

}
