package model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "lophoc")
public class Lophoc {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_lop")
	private int id;
	@Column(name = "ten_lop")
	private String ten;
	
	@OneToMany(mappedBy = "lop")
	private List<Sinhvien> sinhviens;

	public Lophoc(int id, String ten, List<Sinhvien> sinhviens) {
		super();
		this.id = id;
		this.ten = ten;
		this.sinhviens = sinhviens;
	}

	public Lophoc(String ten) {
		super();
		this.ten = ten;
	}

	public Lophoc() {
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

	public List<Sinhvien> getSinhviens() {
		return sinhviens;
	}

	public void setSinhviens(List<Sinhvien> sinhviens) {
		this.sinhviens = sinhviens;
	}
	
	
}
