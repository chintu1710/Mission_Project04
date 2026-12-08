package in.co.rays.proj04.bean;

import java.sql.ResultSet;

public class MarksheetBean extends BaseBean {

	private String rollNo;
	private long studentId;
	private String name;
	private Integer physics;
	private Integer chemistry;
	private Integer maths;

	public String getRollNo() {
		return rollNo;
	}

	public void setRollNo(String rollNo) {
		this.rollNo = rollNo;
	}

	public long getStudentId() {
		return studentId;
	}

	public void setStudentId(long studentId) {
		this.studentId = studentId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getPhysics() {
		return physics;
	}

	public void setPhysics(Integer physics) {
		this.physics = physics;
	}

	public Integer getChemistry() {
		return chemistry;
	}

	public void setChemistry(Integer chemistry) {
		this.chemistry = chemistry;
	}

	public Integer getMaths() {
		return maths;
	}

	public void setMaths(Integer maths) {
		this.maths = maths;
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
			this.setRollNo(rs.getString(2));
			this.setStudentId(rs.getLong(3));
			this.setName(rs.getString(4));
			this.setPhysics(rs.getInt(5));
			this.setChemistry(rs.getInt(6));
			this.setMaths(rs.getInt(7));
			this.setCreatedBy(rs.getString(8));
			this.setModifiedBy(rs.getString(9));
			this.setCreatedDatetime(rs.getTimestamp(10));
			this.setModifiedDatetime(rs.getTimestamp(11));
			this.setId(rs.getLong(1));
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
