<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Пора полить</title>
</head>
<body>
    <h1>Пора полить</h1>

    <c:choose>
        <c:when test="${empty plants}">
            <p>Все растения политы</p>
        </c:when>
        <c:otherwise>
            <table border="1" cellpadding="6" cellspacing="0">
                <thead>
                    <tr>
                        <th>№</th>
                        <th>Имя</th>
                        <th>Вид</th>
                        <th>Последний полив</th>
                        <th>Интервал (дн.)</th>
                        <th>Действие</th>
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
                            <td>
                                <form method="POST" action="${pageContext.request.contextPath}/plants/water">
                                    <input type="hidden" name="id" value="${plant.id}">
                                    <input type="hidden" name="returnTo" value="thirsty">
                                    <button type="submit">Полить</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

    <p><a href="${pageContext.request.contextPath}/plants">Назад к списку</a></p>
</body>
</html>