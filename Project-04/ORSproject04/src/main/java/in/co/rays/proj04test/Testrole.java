package in.co.rays.proj04test;

import java.sql.Timestamp;

import in.co.rays.proj04.bean.RoleBean;
import in.co.rays.proj04.model.RoleModel;

public class Testrole {
	
	public static void main(String[] args) {
		
		
//		add();
		delete();
		
	}
	
	private static void delete() {
		RoleBean bean = new RoleBean();
		RoleModel md = new RoleModel();
		
			
		md.delete(1);
	}
	
	private static void add() {
		
		RoleBean bean = new RoleBean();
		RoleModel md = new RoleModel();
		
		
		bean.setName("Admin");
		bean.setDescription("Admin");
		
		
		bean.setCreatedBy("admin");
		bean.setModifiedBy("admin");
		
		bean.setCreatedDatetime(new Timestamp(System.currentTimeMillis()));
		bean.setModifiedDatetime(new Timestamp(System.currentTimeMillis()));
		
		
		md.add(bean);
		System.out.println("Add Role Sucessful");
	}

}
