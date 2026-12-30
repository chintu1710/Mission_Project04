package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.CollegeBean;
import in.co.rays.proj04.model.CollegeModel;
import in.co.rays.proj04.util.DataUtility;
import in.co.rays.proj04.util.DataValidator;
import jakarta.servlet.http.HttpServletRequest;

public class CollegeCtl extends BaseCtl<CollegeBean, CollegeModel> {

	@Override
	public boolean validate(HttpServletRequest request) {
		boolean pass = true;
		if (DataValidator.isNull(request.getParameter("name"))) {
			request.setAttribute("name", "name is required");
			pass = false;
		} else if (DataValidator.isName(request.getParameter("name"))) {
		    request.setAttribute("name", "Name is not in proper format");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("address"))) {
			request.setAttribute("address", "address is required");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("state"))) {
			request.setAttribute("state", "state is required");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("phoneNo"))) {
			request.setAttribute("phoneNo", "phone number is required");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("city"))) {
			request.setAttribute("city", "city is required");
			pass = false;
		}
		return pass;
	}

	@Override
	public CollegeBean populate(HttpServletRequest request) {
		CollegeBean bean = new CollegeBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setName(DataUtility.getString(request.getParameter("name")));
		bean.setAddress(DataUtility.getString(request.getParameter("address")));
		bean.setState(DataUtility.getString(request.getParameter("state")));
		bean.setCity(DataUtility.getString(request.getParameter("city")));
		bean.setPhoneNo(DataUtility.getString(request.getParameter("phoneNo")));
		
		return bean;
	}

	@Override
	public String getView() {
		// TODO Auto-generated method stub
		return ORSView.COLLEGE_VIEW;
	}

	@Override
	public CollegeModel getModel() {
		// TODO Auto-generated method stub
		return new CollegeModel();
	}

}
