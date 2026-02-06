<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Danh sách nhân viên</title>
    <style>
        table { border-collapse: collapse; width: 70%; }
        th, td { border: 1px solid #333; padding: 8px; text-align: center; }
        .high-salary { background-color: #ffcccc; }
    </style>
</head>
<body>
<h2>📋 Danh sách nhân viên</h2>

<table>
    <tr>
        <th>ID</th>
        <th>Họ tên</th>
        <th>Lương ($)</th>
        <th>Xếp loại</th>
    </tr>

    <c:forEach var="emp" items="${employees}">
        <tr class="${emp.salary > 1000 ? 'high-salary' : ''}">
            <td>${emp.id}</td>
            <td>${emp.name}</td>
            <td>${emp.salary}</td>
            <td>
                <c:choose>
                    <c:when test="${emp.salary > 1000}">Giỏi</c:when>
                    <c:otherwise>Khá</c:otherwise>
                </c:choose>
            </td>
        </tr>
    </c:forEach>

</table>
</body>
</html>
