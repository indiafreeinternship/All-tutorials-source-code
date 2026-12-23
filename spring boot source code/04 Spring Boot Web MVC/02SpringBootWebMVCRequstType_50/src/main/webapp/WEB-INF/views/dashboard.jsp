<!DOCTYPE html>
<html>

<head>
	<title>EmpPage</title>
</head>

<body>
	<table width="100%" bgcolor="navy" cellpadding="15">
		<tr>
			<td>
				<font color="white" size="5">
					<b>Employee Dashboard</b>
				</font>
			</td>
			<td align="right">
				<font color="white">Home</font>
			</td>
			<td align="right">
				<font color="white">Profile</font>
			</td>
			<td align="right">
							<font color="white">Logout</font>
						</td>
			

		</tr>
	</table>
	
	<center>
		<h2>Welcome to Employee Dashboard</h2>
		<p>This is Employee DashBoard Page</p>
	</center>
	
	
	<form method="post" action="/save">
		<font color="green">
			Name:
		</font>
		<input type="text" name="name">
		<br><br>
		<font color="gree">
					password:
				</font>
				<input type="text" name="name">
				<br><br>
		<input type="submit" value="SUBMIT">
		
	</form>
	
	

</body>

</html>