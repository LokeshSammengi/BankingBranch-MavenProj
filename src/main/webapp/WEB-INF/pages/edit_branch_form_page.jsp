<%@ page isELIgnored="false"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"  %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="frm"%>

<h1 style="color:white;background-color: darkblue;text-align: center;">BRANCH RECORD INSERTION PAGE</h1>
<br>
<frm:form modelAttribute="bankvodetails" method="Post" action="edit">

<table align="center" border="1" color="darkblue" bgcolor="white">

	<tr>
	<td>Branch id </td>
	<td><frm:input path="branchId" type="text" readonly="true"/></td>
	</tr>

	<tr>
	<td>Branch Name </td>
	<td><frm:input path="branchName" type="text"/></td>
	</tr>

	<tr>
	<td>Branch code </td>
	<td><frm:input path="branchCode" type="text"/></td>
	</tr>
	
		<tr>
	<td>Branch Address </td>
	<td><frm:input path="branchAddrs" type="text"/></td>
	</tr>
	
		<tr>
	<td>Manager Name </td>
	<td><frm:input path="managerName" type="text"/></td>
	</tr>
	
	<tr>
	<td>Contact Number </td>
	<td><frm:input path="contactNumber" type="text" /></td>
	</tr>

	
	<tr>
	<td>
	<input type="submit" value="Register">
	</td>
	<td>
	<input type="reset" value="Cancel">
	</td>
	</tr>


</table>
<center>
<a href="./">Home Page<img alt="homepage" src="images/home.png" width="150px" height="150px"></a>
</center>
</frm:form>
