package controller;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.LophocDAO;
import dao.SinhvienDAO;
import model.Lophoc;
import model.Sinhvien;

/**
 * Servlet implementation class SinhvienController
 */
@WebServlet({ "/sinhvien", "/addsv", "/deletesv", "/editsv", "/updatesv" })
public class SinhvienController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private SinhvienDAO daoSV = new SinhvienDAO();
    private LophocDAO daoLH = new LophocDAO();
    
    
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SinhvienController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String path = request.getServletPath();
		try {
			switch (path) {
			case "/sinhvien":
				load(request, response);
				break;
			case "/addsv":
				addSV(request, response);
				break;
			case "/deletesv":
				deleteSV(request, response);
				break;
			case "/editsv":
				showEditSV(request, response);
				break;
			case "/updatesv":
				updateSV(request, response);
				break;
			default:
				break;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void updateSV(HttpServletRequest request, HttpServletResponse response) throws IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		String ten = request.getParameter("ten");
		Date ngaysinh = Date.valueOf(request.getParameter("ngaysinh"));
		float diemtb = Float.parseFloat(request.getParameter("diemtb"));
		boolean gioitinh = Boolean.parseBoolean(request.getParameter("gioitinh"));
		int idLop = Integer.parseInt(request.getParameter("lophoc"));
		Lophoc lh = daoLH.getLophoc(idLop);
		
		Sinhvien sv = new Sinhvien(id, ten, ngaysinh, diemtb, gioitinh, lh);
		daoSV.update(sv);
		response.sendRedirect("sinhvien");
	}

	private void showEditSV(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		Sinhvien sv = daoSV.getSinhvien(id);
		request.setAttribute("sv", sv);
		List<Lophoc> listLH = daoLH.getAllLophoc();
		request.setAttribute("listLH", listLH);
		
		request.getRequestDispatcher("edit.jsp").forward(request, response);
	}

	private void deleteSV(HttpServletRequest request, HttpServletResponse response) throws IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		daoSV.delete(id);
		response.sendRedirect("sinhvien");
	}

	private void addSV(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String ten = request.getParameter("ten");
		Date ngaysinh = Date.valueOf(request.getParameter("ngaysinh"));
		float diemtb = Float.parseFloat(request.getParameter("diemtb"));
		boolean gioitinh = Boolean.parseBoolean(request.getParameter("gioitinh"));
		int idLop = Integer.parseInt(request.getParameter("lophoc"));
		Lophoc lh = daoLH.getLophoc(idLop);
		
		Sinhvien sv = new Sinhvien(ten, ngaysinh, diemtb, gioitinh, lh);
		daoSV.insert(sv);
		response.sendRedirect("sinhvien");
	}

	private void load(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Sinhvien> listSV = daoSV.getAllSinhvien();
		request.setAttribute("listSV", listSV);
		List<Lophoc> listLH = daoLH.getAllLophoc();
		request.setAttribute("listLH", listLH);
		
		request.getRequestDispatcher("index.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
