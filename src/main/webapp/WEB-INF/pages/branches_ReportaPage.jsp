<%@ page isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"  %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="frm"%>

<h1 style="text-align: center;color:white;background-color: blue">SBI BANK BRANCHES REPORT LIST</h1>
<br>


<c:choose>

<c:when test="${!empty listbankvo}">

<table align="center" bgcolor="#82C8E5" border="1" >
	
	<tr>
	<th>Branch ID</th>
	<th>Branch Name</th>
	<th>Branch Code</th>
	<th>Branch Address</th>
	<th>Branch Manager</th>
	<th>Contact Number</th>
	<th>Operations</th>
	</tr>
	
	<c:forEach var="vo" items="${listbankvo}">
	<tr>
	<td>${vo.branchId}</td>
	<td>${vo.branchName}</td>
	<td>${vo.branchCode}</td>
	<td>${vo.branchAddrs}</td>
	<td>${vo.managerName}</td>
	<td>${vo.contactNumber}</td>
	<td>
	<a href=edit?branchno=${vo.branchId}><img src="images/edit.png" alt="edit" width="30px" height="30px"></a>&nbsp;&nbsp;&nbsp;
	<a href=delete?branchno=${vo.branchId} onclick="return confirm ('do u really want to delete the record?')"><img alt="delete" src="images/remove-user.png" width="30px" height="30px"></a>&nbsp;&nbsp;&nbsp;
	</td>
	</tr>
	</c:forEach>
	

</table>
<center>${resultMsg}</center>

</c:when>

<c:otherwise>
	<center style="color:red">NO BRANCH RECORDS FOUND</center>
</c:otherwise>

</c:choose>

<br><br>
<center>
<a href="add"><h1>Add Branch<img alt="addactor" src="images/add.png" width="150px" height="150px"></h1></a>
<a href="./"><h1>Home Page<img alt="homepage" src="images/home.png" width="150px" height="150px"></h1></a>
</center>



