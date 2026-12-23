package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


import in.co.rays.proj04.bean.MarksheetBean;
import in.co.rays.proj04.expetion.ApplicationException;
import in.co.rays.proj04.expetion.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;


public class MarksheetModel extends BaseModel<MarksheetBean> {
	private static final String TABLE = "st_marksheet";

	@Override
	public long add(MarksheetBean bean) throws ApplicationException, DuplicateRecordException {
		if (bean == null)
			throw new IllegalArgumentException("bean must not be null");
		if (bean.getRollNo() != null && findByRollNo(bean.getRollNo()) != null) {
			throw new DuplicateRecordException("Roll number already exists");
		}
		long id = nextPK();
		String sql = "INSERT INTO " + getTable()
				+ " (id, roll_no, student_id, name, physics, chemistry, maths, created_by, modified_by, created_datetime, modified_datetime) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			try (PreparedStatement stmt = conn.prepareStatement(sql)) {
				stmt.setLong(1, id);
				stmt.setString(2, bean.getRollNo());
				stmt.setLong(3, bean.getStudentId());
				stmt.setString(4, bean.getName());
				stmt.setObject(5, bean.getPhysics());
				stmt.setObject(6, bean.getChemistry());
				stmt.setObject(7, bean.getMaths());
				stmt.setString(8, bean.getCreatedBy());
				stmt.setString(9, bean.getModifiedBy());
				stmt.setTimestamp(10, bean.getCreatedDatetime());
				stmt.setTimestamp(11, bean.getModifiedDatetime());
				stmt.executeUpdate();
			}
			conn.commit();
			bean.setId(id);
			return id;
		} catch (SQLException e) {
			JDBCDataSource.trnRollBack(conn);
			throw new ApplicationException("Unable to add marksheet: " + e.getMessage());
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public void update(MarksheetBean bean) throws ApplicationException, DuplicateRecordException {
		if (bean == null)
			throw new IllegalArgumentException("bean must not be null");
		String sql = "UPDATE " + getTable()
				+ " SET roll_no=?, student_id=?, name=?, physics=?, chemistry=?, maths=?, created_by=?, modified_by=?, created_datetime=?, modified_datetime=? WHERE id=?";
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			try (PreparedStatement stmt = conn.prepareStatement(sql)) {
				stmt.setString(1, bean.getRollNo());
				stmt.setLong(2, bean.getStudentId());
				stmt.setString(3, bean.getName());
				stmt.setObject(4, bean.getPhysics());
				stmt.setObject(5, bean.getChemistry());
				stmt.setObject(6, bean.getMaths());
				stmt.setString(7, bean.getCreatedBy());
				stmt.setString(8, bean.getModifiedBy());
				stmt.setTimestamp(9, bean.getCreatedDatetime());
				stmt.setTimestamp(10, bean.getModifiedDatetime());
				stmt.setLong(11, bean.getId());
				stmt.executeUpdate();
			}
			conn.commit();
		} catch (SQLException e) {
			JDBCDataSource.trnRollBack(conn);
			throw new ApplicationException("Unable to update marksheet: " + e.getMessage());
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	public MarksheetBean findByRollNo(String rollNo) throws ApplicationException {
		String sql = "SELECT * FROM " + getTable()+ " WHERE roll_no = ?";
		try (Connection conn = JDBCDataSource.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, rollNo);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					MarksheetBean bean = getBean();
					bean.setResultset(rs);
					return bean;
				}
				return null;
			}
		} catch (SQLException e) {
			throw new ApplicationException("Unable to find marksheet by roll number: " + e.getMessage());
		}
	}

	@Override
	public String getTable() {
		return TABLE;
	}

	@Override
	public MarksheetBean getBean() {
		return new MarksheetBean();
	}

	@Override
	public String getWhereClause(MarksheetBean bean) {
		if (bean == null)
			return "";
		StringBuilder where = new StringBuilder();
		if (bean.getId() > 0)
			where.append(" and id = ").append(bean.getId());
		if (bean.getStudentId() > 0)
			where.append(" and student_id = ").append(bean.getStudentId());
		if (bean.getRollNo() != null && !bean.getRollNo().isBlank()) {
			where.append(" and roll_no = '").append(bean.getRollNo().replace("'", "''")).append("'");
		}
		return where.toString();
	}
}
