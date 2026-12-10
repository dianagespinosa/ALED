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
@WebServlet("/alta")
public class Alta extends HttpServlet {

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
	    InputStream file = getServletContext().getResourceAsStream("/alta.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);

		//Guarda el contenido del fichero en un String
		String pagina = "", linea;
		while((linea = html.readLine()) != null)
			pagina += linea;

		//Devuelve una respuesta al cliente
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println(pagina);
		out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//1.Recuperar valores de los parámetros guardados
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellidos");
		String dni = request.getParameter("dni");
		
		//Recupera un stream al fichero y guarda el conmtenido del fichero en un String (pagina)
		InputStream file = getServletContext().getResourceAsStream("/alta.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);

		String pagina = "", linea;
		while((linea = html.readLine()) != null)
			pagina += linea;
		
		PacienteRepository pr = (PacienteRepository) getServletContext().getAttribute("repo");
		//2.Comprobar si el paciente ya está guardado
		if(pr.findByDni(dni) != null) { //2.Comprobar si el paciente ya está guardado
			//Si estaba guardado, prepara la respuesta de error
			pagina = pagina.replace("<h2></h2>","<h2>El paciente con DNI:" + dni +" ya existe.</h2>");
		}else {
			//Si no está guardado, guárdalo y preparar la respuesta
			pr.addPaciente(new Paciente(nombre, apellido, dni));
			pagina = pagina.replace("<h2></h2>","<h2>El paciente se ha dado de alta.</h2>");
		}
		
		//3.Enviar la respuesta al cliente
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println(pagina);
		out.close();
	}
}
