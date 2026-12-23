package in.co.rays.proj04test;

import in.co.rays.proj04.bean.UserBean;
import in.co.rays.proj04.model.UserModel;

public class TestUser {
    public static void main(String[] args) {
        UserModel model = new UserModel();
        TestSupport.equal("st_user", model.getTable(), "table name");
        TestSupport.instanceOf(UserBean.class, model.getBean(), "bean type");
        UserBean bean = new UserBean();
        bean.setId(7);
        TestSupport.contains("id = 7", model.getWhereClause(bean), "ID search filter");
        TestSupport.passed("TestUser");
    }
}
