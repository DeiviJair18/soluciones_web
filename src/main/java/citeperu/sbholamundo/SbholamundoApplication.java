package citeperu.sbholamundo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@SpringBootApplication
@Controller // Permite que esta clase maneje vistas MVC (Thymeleaf)
public class SbholamundoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SbholamundoApplication.class, args);
    }

    // Mapea la ruta raíz / y la ruta /inicio en el navegador a este método
    @GetMapping({"/", "/inicio"})
    public String saludo(@RequestParam(value = "nombre", defaultValue = "Profesor") String nombre, Model model) {
        // Mensaje actualizado con los datos de la Sesión 9
        String mensaje = String.format("¡Hola %s! Bienvenido al Grupo de Soluciones Web. El tema de hoy es: Teoría de Spring Framework, MVC y BOOT. (Actividad 9)", nombre);
        model.addAttribute("mensajeActividad", mensaje);
        model.addAttribute("nombreUsuario", nombre);
        return "inicio"; // Renderiza la plantilla templates/inicio.html
    }
}