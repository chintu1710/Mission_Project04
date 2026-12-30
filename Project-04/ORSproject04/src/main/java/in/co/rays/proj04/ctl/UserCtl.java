package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.RoleBean;
import in.co.rays.proj04.bean.UserBean;
import in.co.rays.proj04.model.UserModel;
import in.co.rays.proj04.util.DataUtility;
import in.co.rays.proj04.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/UserCtl")
public class UserCtl extends BaseCtl<UserBean, UserModel> {

	@Override
	public boolean validate(HttpServletRequest request) {
		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("firstName"))) {
			request.setAttribute("firstName", "First name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("firstName"))) {
			request.setAttribute("firstName", "First name contains Alphabates only");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("lastName"))) {
			request.setAttribute("lastName", "Last name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("firstName"))) {
			request.setAttribute("lastName", "Last name contains Alphabates only");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("login"))) {
			request.setAttribute("login", "Login is required");
			pass = false;
		} else if (!DataValidator.isEmail(request.getParameter("login"))) {
			request.setAttribute("login", "login is required in proper format");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("password"))) {
			request.setAttribute("password", "password is required");
			pass = false;
		} else if (!DataValidator.isPassword(request.getParameter("login"))) {
			request.setAttribute("password", "Strong password is required");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("dob"))) {
			request.setAttribute("dob", "Dob is required");
			pass = false;
		} else if (!DataValidator.isDate(request.getParameter("dob"))) {
			request.setAttribute("dob", "Date of birth is in proper format");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("mobileNo"))) {
			request.setAttribute("mobileNo", "Mobile No is required");
			pass = false;
		} else if (!DataValidator.isMobileNo("mobileNo")) {
			request.setAttribute("mobileNo", "nvalid Mobile No");
			pass = false;
		}

		return super.validate(request);
	}

	@Override
	public UserBean populate(HttpServletRequest request) {
		UserBean bean = new UserBean();

		bean.setFirstName(request.getParameter("firstName"));
		bean.setLastName(request.getParameter("lastName"));
		bean.setLogin(request.getParameter("login"));
		bean.setPassword(request.getParameter("password"));
		bean.setDob(DataUtility.getDate(request.getParameter("dob")));
		bean.setMobileNo(request.getParameter("mobileNo"));
		bean.setRoleId(DataUtility.getLong(request.getParameter("roleId")));
		bean.setGender(request.getParameter("gender"));

		return bean;
	}

	@Override
	public String getView() {
		// TODO Auto-generated method stub
		return ORSView.USER_VIEW;
	}

	@Override
	public UserModel getModel() {
		// TODO Auto-generated method stub
		return new UserModel();
	}

}
