package in.co.rays.proj04.ctl;

import java.io.IOException;

import in.co.rays.proj04.model.BaseModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/UserCtl")
public class UserCtl extends BaseCtl {

	@Override
	protected BaseModel getModel() {

		return null;
	}

	@Override
	protected String getView() {

		return ORSView.WELCOME_VIEW;
	}

}
