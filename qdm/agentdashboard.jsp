<%@ page contentType="text/html;charset=UTF‑8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="header.jsp"/>
<div class="container mt‑4">
  <h2>Agent Dashboard</h2>
  <div class="row">
    <div class="col-md‑6">
      <h4>Unassigned Tickets</h4>
      <table class="table">
        <tr><th>ID</th><th>Title</th><th>Category</th><th>Created</th><th>Action</th></tr>
        <c:forEach var="t" items="${openTickets}">
          <tr>
            <td>${t.ticketId}</td>
            <td>${t.title}</td>
            <td>${t.categoryName}</td>
            <td>${t.createdAt}</td>
            <td>
              <form action="taketicket.do" method="post">
                <input type="hidden" name="ticketId" value="${t.ticketId}"/>
                <button class="btn btn-sm btn-primary">Take</button>
              </form>
            </td>
          </tr>
        </c:forEach>
      </table>
    </div>
    <div class="col-md‑6">
      <h4>My Tickets</h4>
      <table class="table">
        <tr><th>ID</th><th>Title</th><th>Status</th><th>Updated</th></tr>
        <c:forEach var="t" items="${myTickets}">
          <tr onclick="location.href='ticketdetail.do?id=${t.ticketId}'" style="cursor:pointer">
            <td>${t.ticketId}</td>
            <td>${t.title}</td>
            <td>${t.statusName}</td>
            <td>${t.updatedAt}</td>
          </tr>
        </c:forEach>
      </table>
    </div>
  </div>
</div>
<jsp:include page="footer.jsp"/>
