<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<html>
<head>
    <title>Thêm nhân viên</title>
</head>
<body>

<h2>➕ Thêm nhân viên</h2>

<form:form method="post" modelAttribute="employee">

    Họ tên:
    <form:input path="name"/> <br><br>

    Giới tính:
    <form:radiobutton path="gender" value="Nam"/> Nam
    <form:radiobutton path="gender" value="Nữ"/> Nữ
    <br><br>

    Phòng ban:
    <form:select path="department" items="${departments}"/>
    <br><br>

    Kỹ năng:
    <form:checkbox path="skills" value="Java"/> Java
    <form:checkbox path="skills" value="C#"/> C#
    <form:checkbox path="skills" value="Python"/> Python
    <br><br>

    <input type="submit" value="Gửi"/>
</form:form>

</body>
</html>
