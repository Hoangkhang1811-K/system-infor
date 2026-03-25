<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>System Info Dashboard</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-7">
            <div class="card shadow-lg border-0 rounded-4">
                <div class="card-body p-5 text-center">
                    <h1 class="mb-3 text-primary">
                        <i class="bi bi-pc-display"></i> System Info Dashboard
                    </h1>
                    <p class="text-muted mb-4">
                        Nhấn nút bên dưới để xem thông tin trình duyệt, ngôn ngữ và thời gian hệ thống của Server.
                    </p>

                    <form action="system-info" method="get">
                        <button type="submit" class="btn btn-primary btn-lg px-4 rounded-pill">
                            <i class="bi bi-search"></i> Xem thông tin hệ thống
                        </button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>