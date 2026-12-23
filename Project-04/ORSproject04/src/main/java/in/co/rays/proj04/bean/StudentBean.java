package in.co.rays.proj04.bean;

import java.util.Date;
import java.sql.ResultSet;

public class StudentBean extends BaseBean {
	
	private String firstName;
	private String lastName;
	private Date dob;
	private String mobileNo;
	private String email;
	private long collegeId;
	private String collegeName;

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public long getCollegeId() {
		return collegeId;
	}

	public void setCollegeId(long collegeId) {
		this.collegeId = collegeId;
	}

	public String getCollegeName() {
		return collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	@Override
	public String getkey() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getValue() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public void setResultset(ResultSet rs) {
		try {
			
			super.setResultset(rs);
			this.setFirstName(rs.getString(2));
			this.setLastName(rs.getString(3));
			this.setDob(rs.getDate(4));
			this.setMobileNo(rs.getString(5));
			this.setEmail(rs.getString(6));
			this.setCollegeId(rs.getLong(7));
			this.setCollegeName(rs.getString(8));

		} catch (Exception e) {
			e.printStackTrace();
		} 
	}

}
