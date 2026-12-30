package in.co.rays.proj04.ctl;

import java.io.IOException;

import in.co.rays.proj04.bean.BaseBean;
import in.co.rays.proj04.expetion.DuplicateRecordException;
import in.co.rays.proj04.model.BaseModel;
import in.co.rays.proj04.util.ServletUtility;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Generic operation
// Default operation
// Generic work flow
// Constant buttons and keys
public abstract class BaseCtl<B extends BaseBean, M extends BaseModel> extends HttpServlet {

	public static final String OP_SAVE = "Save";
	public static final String OP_CANCEL = "Cancel";
	public static final String OP_DELETE = "Delete";
	public static final String OP_LIST = "List";
	public static final String OP_SEARCH = "Search";
	public static final String OP_VIEW = "View";
	public static final String OP_NEXT = "Next";
	public static final String OP_PREVIOUS = "Previous";
	public static final String OP_NEW = "New";
	public static final String OP_GO = "Go";
	public static final String OP_BACK = "Back";
	public static final String OP_LOG_OUT = "Logout";

	public static final String HAS_ERROR = "haserror";
	public static final String MESSAGE = "message";

	public static final String MSG_SUCCESS = "success";
	public static final String MSG_ERROR = "error";

	public void preload() {
	}

	public boolean validate(HttpServletRequest request) {
		boolean pass = true;
		return pass;
	}

	public B populate(HttpServletRequest request) {
		return null;
	}

	public B populateDto(HttpServletRequest request) {
		return null;
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		ServletUtility.forward(getView(), request, response);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		M model = getModel();
		B bean = populate(request);

		try {
			if (bean.getId() > 0) {
				model.update(bean);
				request.setAttribute(MSG_SUCCESS, "record updated successfully");
			} else {
				model.add(bean);
				request.setAttribute(MSG_SUCCESS, "record saved successfully");

			}
		} catch (DuplicateRecordException e) {
			request.setAttribute(MSG_ERROR, "record already exist");
		}

		ServletUtility.forward(getView(), request, response);

	}

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		if (request.getMethod().equals("POST") && validate(request) == false) {
			ServletUtility.forward(getView(), request, response);
			return;
		}

		super.service(request, response);

	}

	public abstract String getView();

	public abstract M getModel();

}
