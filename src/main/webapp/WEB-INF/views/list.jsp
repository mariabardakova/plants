<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Мои растения</title>
</head>
<body>
    <c:if test="${not empty error}">
        <p style="color: red;">Ошибка: ${error}</p>
    </c:if>
    <h1>Мои растения</h1>

    <c:choose>
        <c:when test="${empty plants}">
            <p class="empty">Пока нет ни одного растения</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                    <tr>
                        <th>№</th>
                        <th>Имя</th>
                        <th>Вид</th>
                        <th>Последний полив</th>
                        <th>Интервал (дн.)</th>
                        <th>Действия</th>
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
                            <td class="actions">
                                <form method="POST" action="${pageContext.request.contextPath}/plants/water" style="display:inline;">
                                    <input type="hidden" name="id" value="${plant.id}">
                                    <button type="submit">Полить</button>
                                </form>
                                <form method="POST" action="${pageContext.request.contextPath}/plants/delete" style="display:inline;"
                                      onsubmit="return confirm('Удалить растение?');">
                                    <input type="hidden" name="id" value="${plant.id}">
                                    <button type="submit">Удалить</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
    <p>
        <a href="${pageContext.request.contextPath}/plants/new">Добавить растение</a> |
        <a href="${pageContext.request.contextPath}/plants/thirsty">Пора полить</a> |
        <a href="${pageContext.request.contextPath}/plants/search">Поиск</a>
    </p>
</body>
</html>