package model;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "sinhvien")
public class Sinhvien {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_sinhvien")
	private int id;
	@Column(name = "ten_sinhvien")
	private String ten;
	@Column(name = "ngaysinh_sinhvien")
	private Date ngaysinh;
	@Column(name = "diemtb_sinhvien")
	private float diemtb;
	@Column(name = "gioitinh_sinhvien")
	private boolean gioitinh;
	
	@ManyToOne
	@JoinColumn(name = "id_lop")
	private Lophoc lop;

	public Sinhvien(int id, String ten, Date ngaysinh, float diemtb, boolean gioitinh, Lophoc lop) {
		super();
		this.id = id;
		this.ten = ten;
		this.ngaysinh = ngaysinh;
		this.diemtb = diemtb;
		this.gioitinh = gioitinh;
		this.lop = lop;
	}

	public Sinhvien(String ten, Date ngaysinh, float diemtb, boolean gioitinh, Lophoc lop) {
		super();
		this.ten = ten;
		this.ngaysinh = ngaysinh;
		this.diemtb = diemtb;
		this.gioitinh = gioitinh;
		this.lop = lop;
	}

	public Sinhvien() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTen() {
		return ten;
	}

	public void setTen(String ten) {
		this.ten = ten;
	}

	public Date getNgaysinh() {
		return ngaysinh;
	}

	public void setNgaysinh(Date ngaysinh) {
		this.ngaysinh = ngaysinh;
	}

	public float getDiemtb() {
		return diemtb;
	}

	public void setDiemtb(float diemtb) {
		this.diemtb = diemtb;
	}

	public boolean isGioitinh() {
		return gioitinh;
	}

	public void setGioitinh(boolean gioitinh) {
		this.gioitinh = gioitinh;
	}

	public Lophoc getLop() {
		return lop;
	}

	public void setLop(Lophoc lop) {
		this.lop = lop;
	}
	
	
}
