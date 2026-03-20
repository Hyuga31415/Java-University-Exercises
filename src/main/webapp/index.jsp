<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:if test="${listSV==null}">
	<c:redirect url="sinhvien"></c:redirect>
</c:if>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SINH VIEN</title>
</head>
<body>
	<fieldset>
		<legend>Thêm Sinh Viên</legend>
		<form action="addsv">
			Tên sinh viên: <br>
			<input type="text" name="ten"> <br>
			Ngày sinh: <br>
			<input type="date" name="ngaysinh"> <br>
			Điểm trung bình: <br>
			<input type="text" name="diemtb"> <br>
			Giới tính: <br>
			<input type="radio" name="gioitinh" value="true"> Nam
			<input type="radio" name="gioitinh" value="false"> Nữ <br>
			Lớp học: <br>
			<select name="lophoc">
				<c:forEach items="${listLH}" var="x">
					<option value="${x.id}">${x.ten}</option>
				</c:forEach>
			</select> <br>
			<br>
			<input type="submit" value="Thêm">
		</form>
	</fieldset>
	<br>
	<table border="1">
		<tr>
			<th>ID</th>
			<th>TÊN SINH VIÊN</th>
			<th>NGÀY SINH</th>
			<th>ĐIỂM TRUNG BÌNH</th>
			<th>GIỚI TÍNH</th>
			<th>LỚP HỌC</th>
			<th>DELETE</th>
			<th>EDIT</th>
		</tr>
		<c:forEach items="${listSV}" var="x">
			<tr align="center">
				<td>${x.id}</td>
				<td>${x.ten}</td>
				<td>${x.ngaysinh}</td>
				<td>${x.diemtb}</td>
				<td>${x.gioitinh?"Nam":"Nữ"}</td>
				<td>${x.lop.ten}</td>
				<td><a href="deletesv?id=${x.id}">Delete</a></td>
				<td><a href="editsv?id=${x.id}">Edit</a></td>
			</tr>
		</c:forEach>
	</table>
</body>
</html>