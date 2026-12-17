import java.io.PrintWriter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/buscar")

public class Buscar extends HttpServlet {
	
protected void doGet(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {
	
	//Prepara la página html y la envía
	String html = getPlantilla("buscar.html");
	response.setContentType("text/html");
	PrintWriter out = response.getWriter();
	out.prinln(html);
	out.flush();
	
}

protected void doPost(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {
	
	String pagina = getPlantilla("buscar.html");
	
	//Recuperar repositorio
	PacienteRepository repo = (PacienteRepository)getServletContext().getAttribute("repo");
	//Recuperar texto recibido
	String t = request.getParameter("t");
	booelan encontrados = false;
	String mensaje= "";
	
	for(Paciente p : repo.getPacientes()) {
		if(p.getNombre().contains(t)) {
			encontrados = true;
			mensaje += "<tr> <td>" + p.getNombre() + "  " + p.getApellido + "</td></tr>";
		}
	}
	
	if(!encontrados) {
		pagina = pagina.replace("<tr></tr>", "<tr style='color:red;'><td>No se han encontrado pacientes con el término '" + t + "'.</td></tr>")
	}else {
		pagina = pagina.replace("<tr></tr>", mensaje);
	}
	
	response.setContentType("text/html; charset=UTF-8");
	PrintWriter out = response.getWriter();
	out.println(pagina);
	out.flush();
}



}