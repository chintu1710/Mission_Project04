package in.co.rays.proj04test;

import java.util.List;

import in.co.rays.proj04.bean.CollegeBean;
import in.co.rays.proj04.model.CollegeModel;

public class TestCollege {
	
	public static void main(String[] args) {
		
		
//		add();
		
		serch();
		
		
	}

	private static void add() {
		
		
		CollegeModel model = new CollegeModel();
		CollegeBean bean = new CollegeBean();
		
		
		bean.setName("Rays");
		bean.setAddress("Bhopal");
		bean.setState("M.P");
		bean.setCity("Bhopal");
		bean.setPhoneNo("1234567890");
		bean.setCreatedBy("Admin");
		bean.setModifiedBy("Admin");
		bean.setCreatedDatetime(null);
		bean.setModifiedDatetime(null);
		
		model.add(bean);
		
		System.out.println("Data Added");
	
	}
	
	private static void serch() {
		CollegeModel model = new CollegeModel();
		CollegeBean bean = new CollegeBean();
		
		List<CollegeBean>  list = model.list(1,5);
		
		for (CollegeBean college : list) {
			
			System.out.println(college.getName());
			System.out.println(college.getAddress());
			System.out.println(college.getCity());
			System.out.println(college.getPhoneNo());
			
			System.out.println("-----------------------------------");
			
		}
		
	}
	
}
