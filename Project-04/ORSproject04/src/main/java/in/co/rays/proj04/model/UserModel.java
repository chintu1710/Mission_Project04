package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import in.co.rays.proj04.bean.UserBean;
import in.co.rays.proj04.expetion.ApplicationException;
import in.co.rays.proj04.expetion.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class UserModel  extends BaseModel<UserBean>{

	@Override
	public long add(UserBean bean) throws ApplicationException, DuplicateRecordException {
		
		
		Connection conn = null;
		UserBean existBean = findByLogin(bean.getLogin());
		
		if (existBean != bean) {
			throw new DuplicateRecordException("Login already Exists");
		}
		
		try {
			
			
			
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			
			String sql = "insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
			
			PreparedStatement pstmt = conn.prepareStatement(sql);
			
			System.out.println(sql);
			
			pstmt.setLong(1, nextPK());
			pstmt.setString(2, bean.getFirstName());
			pstmt.setString(3, bean.getLastName());
			pstmt.setString(4, bean.getLogin());
			pstmt.setString(5, bean.getPassword());
			pstmt.setDate(6, new java.sql.Date(bean.getDob().getTime()));
			pstmt.setString(7, bean.getMobileNo());
			pstmt.setLong(8, bean.getRoleId());
			pstmt.setString(9, bean.getGender());
			pstmt.setString(10, bean.getCreatedBy());
			pstmt.setString(11, bean.getModifiedBy());
			pstmt.setTimestamp(12, bean.getCreatedDatetime());
			pstmt.setTimestamp(13, bean.getModifiedDatetime());
			int i = pstmt.executeUpdate();
			
			
			System.out.println("Recored insert sucessfully" + i);
			
			conn.commit();
			
			
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		}finally {
			JDBCDataSource.closeConnection(conn);
		}
		return bean.getRoleId();
	}

	private UserBean findByLogin(String login) {
		
		UserBean bean = findByUniqueColumn("login", login);
		return bean;	
	}

	@Override
	public void update(UserBean bean) throws ApplicationException, DuplicateRecordException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String getTable() {
		// TODO Auto-generated method stub
		return "st_user";
	}

	@Override
	public UserBean getBean() {
		// TODO Auto-generated method stub
		return new UserBean();
	}

	@Override
	public String getWhereClause(UserBean bean) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	public long registerUser(UserBean bean) {
		
		long id = add(bean);
		System.out.println("userRegister Sucessfully");
		
		return id;
	}
	
	public UserBean authenticate(String login, String password) {
		
		UserBean bean = findByLogin(login);
		
		if (bean != null && bean.getPassword().equals(password)) {
			return bean;
		}else {
			
			return null;
		}
	}

	
}
