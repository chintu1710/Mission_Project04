package in.co.rays.proj04.ctl;

import java.io.IOException;
import java.util.List;

import in.co.rays.proj04.bean.BaseBean;
import in.co.rays.proj04.model.BaseModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public abstract class BaseListCtl<B extends BaseBean, M extends BaseModel> extends BaseCtl<B, M> {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		M model = getModel();
		B bean = populate(request);
		int pageNo = 1;
		int pageSize = 10;

		List<B> list = model.search(bean, pageNo, pageSize);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

	}

}
