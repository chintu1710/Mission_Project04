package in.co.rays.proj04test;

import in.co.rays.proj04.bean.SubjectBean;
import in.co.rays.proj04.model.SubjectModel;

public class TestSubject {
    public static void main(String[] args) {
        SubjectModel model = new SubjectModel();
        TestSupport.equal("st_subject", model.getTable(), "table name");
        TestSupport.instanceOf(SubjectBean.class, model.getBean(), "bean type");
        SubjectBean bean = new SubjectBean();
        bean.setId(7);
        TestSupport.contains("id = 7", model.getWhereClause(bean), "ID search filter");
        TestSupport.passed("TestSubject");
    }
}
