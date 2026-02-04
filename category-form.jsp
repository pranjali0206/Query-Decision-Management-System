<%@ page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<jsp:include page="/WEB-INF/includes/header.jsp"/>

<div class="container my-5">
  <h2>${category != null ? "Edit Category" : "Add New Category"}</h2>

  <form method="post" action="category-form">
    <input type="hidden" name="categoryId" value="${category.categoryId}" />

    <div class="mb-3">
      <label class="form-label">Name</label>
      <input name="name" class="form-control" required
             value="${category != null ? category.name : ''}"/>
    </div>

    <div class="mb-3">
      <label class="form-label">Description</label>
      <textarea name="description" class="form-control" rows="4">${category != null ? category.description : ''}</textarea>
    </div>

    <button class="btn btn-primary">Save</button>
    <a href="categories" class="btn btn-secondary ms-2">Cancel</a>
  </form>

  <c:if test="${not empty errorMessage}">
    <div class="alert alert-danger mt-3">${errorMessage}</div>
  </c:if>
</div>

<jsp:include page="/WEB-INF/includes/footer.jsp"/>
