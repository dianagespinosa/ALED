package es.upm.dit.aled.lab7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;


/**
 * Servlet implementation class Alta
 */
@WebServlet("/baja")
public class Baja extends HttpServlet {

    @Override
    public void init() {
    	if(getServletContext().getAttribute("repo") == null )
    		getServletContext().setAttribute("repo", new PacienteRepository(getServletContext()));
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//Recupera un stream al fichero
	    InputStream file = getServletContext().getResourceAsStream("/baja.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);

		//Guarda el contenido del fichero en un String
		String pagina = "", linea;
		while((linea = html.readLine()) != null)
			pagina += linea;
		
		//Modifica formulario con datos registrados
		PacienteRepository pr = (PacienteRepository) getServletContext().getAttribute("repo");
		String opciones = "<option></option>";
		for(Paciente p: pr.getPacientes()) { //Recorre la lista de pacientes y va modificando las opciones
			if(pr.getPacientes().get(pr.getPacientes().size()-1) == p) {
				pagina = pagina.replace(opciones, "<option value='" + p.getDni() + "'>" + p.getNombre() + "  "+ p.getApellido() + "</opciones>");
			}else {
			pagina = pagina.replace(opciones, "<option value='" + p.getDni() + "'>" + p.getNombre() + "  "+ p.getApellido() + "</opciones>" + opciones);
			}
		}

		//Devuelve una respuesta al cliente
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.println(pagina);
		out.close();
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//Recuperar valor del DNI 
		String dni = request.getParameter("paciente");
		
		//Recupera un stream al fichero y guarda el contenido del fichero en un String (pagina)
		InputStream file = getServletContext().getResourceAsStream("/baja.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);

		String pagina = "", linea;
		while((linea = html.readLine()) != null)
			pagina += linea;
		
		PacienteRepository pr = (PacienteRepository) getServletContext().getAttribute("repo");
		//2.Comprobar si el paciente ya está guardado
		if(pr.findByDni(dni) != null) {
			//Si estaba guardado, lo elimina
			pr.removePaciente(dni);
			pagina = pagina.replace("<h2></h2>","<h2 style='color:green;'>El paciente con DNI:" + dni + " ha sido eliminado.</h2>");
		}else {
			pagina = pagina.replace("<h2></h2>","<h2 style='color:red;'>El paciente no ha podido ser eliminado.</h2>");
		}
		
		//3.Enviar la respuesta al cliente
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.println(pagina);
		out.close();
	}
}