<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Trang chủ</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr" crossorigin="anonymous">
    </head>
    <body class="container">
        <a class="btn btn-primary" href="/MDB">Gửi bằng message driven bean</a>
        <h1>Phản hồi</h1>
        <form action="/" method="POST">
            <div class="form-group">
                <label for="hoTen">Họ tên:</label>
                <input class="form-control" name="hoTen" type="text" placeholder="Họ tên" required />
            </div>
            <div class="form-group">
                <label for="email">Email:</label>
                <input class="form-control" name="email" type="email" placeholder="Email" required />
            </div>
            <div class="form-group">
                <label for="noiDung">Nội dung:</label>
                <input class="form-control" name="noiDung" type="text" placeholder="Nội dung" required />
            </div>
            <div>
                <span style="text: red">${message}</span>
            </div>
            <button type="submit" class="btn btn-success">Submit</button>
        </form>
        <table class="table table-striped">
            <thead>
                <tr>
                    <th>Mã phản hồi</th>
                    <th>Họ tên</th>
                    <th>Email</th>
                    <th>Nội dung</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="item" items="${phanHoi}">
                    <tr>
                        <td>${item.maPhanHoi}</td>
                        <td>${item.hoTen}</td>
                        <td>${item.email}</td>
                        <td>${item.noiDung}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js" integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q" crossorigin="anonymous"></script>
    </body>
</html>
