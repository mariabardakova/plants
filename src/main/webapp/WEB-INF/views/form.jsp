<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Добавить растение</title>
</head>
<body>
    <h1>Добавить растение</h1>

    <c:if test="${not empty error}">
        <p style="color: red;">Ошибка: ${error}</p>
    </c:if>

    <form method="POST" action="${pageContext.request.contextPath}/plants/new">
        <p>
            <label>Имя:<br>
                <input type="text" name="name" value="${name}" required>
            </label>
        </p>
        <p>
            <label>Вид:<br>
                <input type="text" name="species" value="${species}" required>
            </label>
        </p>
        <p>
            <label>Интервал полива (дней):<br>
                <input type="number" name="wateringIntervalDays" value="${wateringIntervalDays}" min="1" required>
            </label>
        </p>
        <p>
            <button type="submit">Добавить</button>
            <a href="${pageContext.request.contextPath}/plants">Отмена</a>
        </p>
    </form>
</body>
</html>