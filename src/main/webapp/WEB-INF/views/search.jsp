<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Поиск растений</title>
</head>
<body>
    <h1>Поиск растений</h1>

    <form method="GET" action="${pageContext.request.contextPath}/plants/search">
        <input type="text" name="name" value="${query}" placeholder="Введите имя">
        <button type="submit">Найти</button>
    </form>

    <c:if test="${not empty query}">
        <c:choose>
            <c:when test="${empty plants}">
                <p>По запросу «${query}» ничего не найдено.</p>
            </c:when>
            <c:otherwise>
                <p>Найдено растений: ${plants.size()}</p>
                <table border="1" cellpadding="6" cellspacing="0">
                    <thead>
                        <tr>
                            <th>№</th>
                            <th>Имя</th>
                            <th>Вид</th>
                            <th>Последний полив</th>
                            <th>Интервал (дн.)</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="plant" items="${plants}" varStatus="status">
                            <tr>
                                <td>${status.index + 1}</td>
                                <td>${plant.name}</td>
                                <td>${plant.species}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${empty plant.lastWatered}">не полито</c:when>
                                        <c:otherwise>${plant.lastWatered}</c:otherwise>
                                    </c:choose>
                                </td>
                                <td>${plant.wateringIntervalDays}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </c:if>

    <p><a href="${pageContext.request.contextPath}/plants">Назад к списку</a></p>
</body>
</html>