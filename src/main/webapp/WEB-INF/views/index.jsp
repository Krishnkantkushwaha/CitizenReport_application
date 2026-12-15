
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ taglib prefix="form"
    uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Citizen Plan Report</title>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
    rel="stylesheet">

</head>

<body>

<div class="container mt-4">

    <h3>Report Application</h3>

    <!-- Search Form -->

    <form:form action="${pageContext.request.contextPath}/search"
        modelAttribute="search"
        method="GET"
        id="searchForm">

        <table class="table">

            <tr>

                <td>
                    Plan Name:
                    <form:select path="planName" 
                    			cssClass="form-select filter"
                    			onchange="this.form.submit()">

                        <form:option value="">- All Plans -</form:option>

                        <form:options items="${planNames}"/>

                    </form:select>
                </td>

                <td>
                    Plan Status:
                    <form:select path="planStatus" 
                    			cssClass="form-select filter"
                    			onchange="this.form.submit()">

                        <form:option value="">- All Status -</form:option>

                        <form:options items="${planStatuses}"/>

                    </form:select>
                </td>

                <td>
                    Gender:
                    <form:select path="gender" 
			                    cssClass="form-select filter"
			                    onchange="this.form.submit()">

                        <form:option value="">- Gender -</form:option>

                        <form:option value="Male">Male</form:option>

                        <form:option value="Female">Female</form:option>

                    </form:select>
                </td>

            </tr>

            <tr>

                <td>
                    Start Date:
                    <form:input path="startDate"
                        type="date"
                        cssClass="form-control"
                         onchange="this.form.submit()"/>
                </td>

                <td>
                    End Date:
                    <form:input path="endDate"
                        type="date"
                        cssClass="form-control"
                         onchange="this.form.submit()"/>
                </td>

                <td>
                    <a href="${pageContext.request.contextPath}/"
                     class="btn btn-primary">
                        Reset Filters
                    </a>
                </td>

            </tr>

        </table>

    </form:form>


    <!-- Search Results -->

    <c:if test="${not empty plans}">

        <h4>Citizen plan Details</h4>

        <table class="table table-bordered">

            <thead>
                <tr>
                    <th>Citizen ID</th>
                    <th>Citizen Name</th>
                    <th>Gender</th>
                    <th>Plan Name</th>
                    <th>Plan Status</th>
                    <th>Start Date</th>
                    <th>End Date</th>
                    <th>Benefit Amount</th>
                </tr>
            </thead>

            <tbody>

                <c:forEach items="${plans}" var="p">

                    <tr>
                        <td>${p.citizenId}</td>
                        <td>${p.citizenName}</td>
                        <td>${p.gender}</td>
                        <td>${p.planName}</td>
                        <td>${p.planStatus}</td>
                        <td>${p.planStartDate}</td>
                        <td>${p.planEndDate}</td>
                        <td>${p.benefitAmt}</td>
                    </tr>

                </c:forEach>

            </tbody>

        </table>

    </c:if>

    <c:if test="${searched and empty plans}">
        <p>No Records Found</p>
    </c:if>


    <!-- Export -->

    <div>
<p>
        Export :
        

        <a href="${pageContext.request.contextPath}/export/excel">
            Excel 
        </a>
			 /
        <a href="${pageContext.request.contextPath}/export/pdf">
            PDF
        </a></p>

    </div>

</div>

<!-- Bootstrap JS -->

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js">
</script>

</body>
</html>
