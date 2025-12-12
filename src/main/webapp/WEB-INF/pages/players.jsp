player page.........show the list of player.

<%@page import="com.tka.entity.Player"%>
<%@page import="java.util.ArrayList"%>
<% 
ArrayList<Player> players=(ArrayList<Player>) request.getAttribute("listOfPlayer");
%>
<table border="2">
  <tr>
  <th>Player Id</th>
  <th>Player Name</th>
  <th>Player Age</th>
  </tr>
  <%for(Player p:players){ %>
  <tr>
  <th><%=p.getPid() %></th>
  <th><%=p.getPlayerName()%></th>
  <th><%=p.getPlayerAge()%></th>
  </tr>
  <%
  }
  %>
</table>


	