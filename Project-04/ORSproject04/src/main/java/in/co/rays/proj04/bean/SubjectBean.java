package in.co.rays.proj04.bean;

import java.sql.ResultSet;

public class SubjectBean extends BaseBean {
	
	
	private String name;
	private String description;
	private long courseId;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public long getCourseId() {
		return courseId;
	}

	public void setCourseId(long courseId) {
		this.courseId = courseId;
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
			this.setName(rs.getString("NAME"));
			this.setDescription(rs.getString("DESCRIPTION"));
			this.setCourseId(rs.getLong("COURSE_ID"));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
