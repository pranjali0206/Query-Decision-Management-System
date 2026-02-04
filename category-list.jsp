<%@ page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<jsp:include page="/WEB-INF/includes/header.jsp"/>

<div class="container my-5">
  <h2>Manage Categories</h2>
  <a href="category-form" class="btn btn-success mb-3">+ Add Category</a>

  <table class="table table-hover">
    <thead class="table-light">
      <tr><th>Name</th><th>Description</th><th>Created</th><th>Actions</th></tr>
    </thead>
    <tbody>
      <c:forEach var="c" items="${categories}">
        <tr>
          <td><c:out value="${c.name}"/></td>
          <td>
            <c:choose>
              <c:when test="${fn:length(c.description) > 50}">
                <c:out value="${fn:substring(c.description, 0, 50)}..."/>
              </c:when>
              <c:otherwise><c:out value="${c.description}"/></c:otherwise>
            </c:choose>
          </td>
          <td><fmt:formatDate value="${c.createdAt}" pattern="yyyy-MM-dd"/></td>
          <td>
            <a href="category-form?id=${c.categoryId}" class="btn btn-sm btn-primary">Edit</a>
            <a href="category-delete?id=${c.categoryId}" class="btn btn-sm btn-danger"
               onclick="return confirm('Delete this category?')">Delete</a>
          </td>
        </tr>
      </c:forEach>
      <c:if test="${fn:length(categories) == 0}">
        <tr><td colspan="4" class="text-center py-4">No categories found</td></tr>
      </c:if>
    </tbody>
  </table>
</div>

<jsp:include page="/WEB-INF/includes/footer.jsp"/>
