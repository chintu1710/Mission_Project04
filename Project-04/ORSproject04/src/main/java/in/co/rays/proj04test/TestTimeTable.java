package in.co.rays.proj04test;

import in.co.rays.proj04.bean.TimeTableBean;
import in.co.rays.proj04.model.TimeTableModle;

public class TestTimeTable {
    public static void main(String[] args) {
        TimeTableModle model = new TimeTableModle();
        TestSupport.equal("st_timetable", model.getTable(), "table name");
        TestSupport.instanceOf(TimeTableBean.class, model.getBean(), "bean type");
        TimeTableBean bean = new TimeTableBean();
        bean.setId(7);
        TestSupport.contains("id = 7", model.getWhereClause(bean), "ID search filter");
        TestSupport.passed("TestTimeTable");
    }
}
