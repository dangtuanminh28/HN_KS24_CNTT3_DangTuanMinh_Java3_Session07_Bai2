<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Bài2</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">
<div class="card p-5 shadow text-center">

  <div class="list-group w-50 mx-auto">
    <h5 class="mb-3">Bài 2</h5>

    <a href="${pageContext.request.contextPath}/merchant/dish/add" class="list-group-item list-group-item-action">
      Thêm món mới
    </a>
    <a href="${pageContext.request.contextPath}/merchant/dish/edit" class="list-group-item list-group-item-action">
      Chỉnh sửa món ăn
    </a>
    <a href="${pageContext.request.contextPath}/merchant/dish/search" class="list-group-item list-group-item-action">
      Tìm kiếm món ăn
    </a>
  </div>
</div>
</body>
</html>