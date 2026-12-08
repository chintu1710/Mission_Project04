package in.co.rays.proj04.bean;

import java.sql.Date;
import java.sql.ResultSet;

public class TimeTableBean extends BaseBean {

	private String semester;
	private String description;
	private Date exam_date;
	private String exam_time;
	private long course_id;
	private String course_name;
	private long subject_id;
	private String subject_name;

	public String getSemester() {
		return semester;
	}

	public void setSemester(String semester) {
		this.semester = semester;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getExam_date() {
		return exam_date;
	}

	public void setExam_date(Date exam_date) {
		this.exam_date = exam_date;
	}

	public String getExam_time() {
		return exam_time;
	}

	public void setExam_time(String exam_time) {
		this.exam_time = exam_time;
	}

	public long getCourse_id() {
		return course_id;
	}

	public void setCourse_id(long course_id) {
		this.course_id = course_id;
	}

	public String getCourse_name() {
		return course_name;
	}

	public void setCourse_name(String course_name) {
		this.course_name = course_name;
	}

	public long getSubject_id() {
		return subject_id;
	}

	public void setSubject_id(long subject_id) {
		this.subject_id = subject_id;
	}

	public String getSubject_name() {
		return subject_name;
	}

	public void setSubject_name(String subject_name) {
		this.subject_name = subject_name;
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
		super.setResultset(rs);
		try {
			this.setSemester(rs.getString("semester"));
			this.setDescription(rs.getString("description"));
			this.setExam_date(rs.getDate("exam_date"));
			this.setExam_time(rs.getString("exam_time"));
			this.setCourse_id(rs.getLong("course_id"));
			this.setCourse_name(rs.getString("course_name"));
			this.setSubject_id(rs.getLong("subject_id"));
			this.setSubject_name(rs.getString("subject_name"));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
