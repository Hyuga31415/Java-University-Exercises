<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>EDIT SINH VIEN</title>
</head>
<body>
	<fieldset>
		<legend>Edit Sinh Viên</legend>
		<form action="updatesv">
			<input type="hidden" name="id" value="${sv.id}"> <br>
			Tên sinh viên: <br>
			<input type="text" name="ten" value="${sv.ten}"> <br>
			Ngày sinh: <br>
			<input type="date" name="ngaysinh" value="${sv.ngaysinh}"> <br>
			Điểm trung bình: <br>
			<input type="text" name="diemtb" value="${sv.diemtb}"> <br>
			Giới tính: <br>
			<input type="radio" name="gioitinh" value="true" 
				<c:if test="${sv.gioitinh}">checked="checked"</c:if>> Nam
			<input type="radio" name="gioitinh" value="false"
				<c:if test="${!sv.gioitinh}">checked="checked"</c:if>> Nữ <br>
			Lớp học: <br>
			<select name="lophoc">
				<c:forEach items="${listLH}" var="x">
					<option value="${x.id}" 
						<c:if test="${x.id==sv.lop.id}">selected="selected"</c:if>>${x.ten}</option>
				</c:forEach>
			</select> <br>
			<br>
			<input type="submit" value="Sửa">
		</form>
	</fieldset>
</body>
</html>