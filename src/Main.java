import java.util.Scanner;
import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {

		/*
		 * Que el nombre solo contenga letras y espacios (sin números ni símbolos).
		 * 
		 * Que el correo electrónico tenga un formato válido (por ejemplo:
		 * usuario@dominio.com).
		 * 
		 * Que la contraseña cumpla los siguientes criterios:
		 * 
		 * Mínimo 8 caracteres.
		 * 
		 * Contenga al menos una letra mayúscula, una minúscula y un número.
		 * 
		 * El sistema debe permitir ingresar varios usuarios y mostrar la lista final de
		 * registrados. Si un correo ya fue ingresado, el programa debe evitar el
		 * registro duplicado (acá ya preparamos el terreno mental para “clave =
		 * email”).
		 * 
		 * Usar ArrayList<String> para guardar correos o nombres de usuarios.
		 * 
		 * Usar String.matches(regex) para validar.
		 * 
		 * Recordar que equalsIgnoreCase() puede servir para comparar sin importar
		 * mayúsculas/minúsculas.
		 */

		Scanner sc = new Scanner(System.in);
		String nombre = null;
		String email;
		String password;
		ArrayList<Usuarios> listaUsuarios = new ArrayList<>();

		String continuar = "s";

		while (continuar.equalsIgnoreCase("s")) {
			Usuarios usuario = new Usuarios();
			// Ingreso de Nombre

			System.out.println("Ingrese el nombre del usuario (solo letras y espacios):");
			nombre = sc.nextLine();

			while (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
				System.out.println("Entrada inválida. Solo se permiten letras y espacios.");
				System.out.println("Ingrese nuevamente el nombre del usuario:");
				nombre = sc.nextLine();
			}

			usuario.setNombre(nombre);
			System.out.println("Nombre guardado: " + usuario.getNombre());

			// Ingreso de Mail

			System.out.println(
					"Ingrese el mail del usuario. Recuerda que debe tener un formato valido, por ejemplo: usuario@dominio.com");
			email = sc.nextLine();

			while (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$") || emailRepetido(listaUsuarios, email)) {
                if (emailRepetido(listaUsuarios, email)) {
                    System.out.println("Este email ya fue registrado. Ingrese un email diferente:");
                } else {
                    System.out.println("Formato inválido. Ingrese nuevamente el email del usuario:");
                }
                email = sc.nextLine();
            }
            usuario.setEmail(email);
            
			System.out.println("Email guardado: " + usuario.getEmail());

			// Ingreso de contraseña

			System.out.println(
					"Ingrese una contraseña. La misma debe tener minimo 8 caracteres. Contener al menos una mayuscula, una minuscula y un numero ");
			password = sc.nextLine();

			while (!password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$")) {
				System.out.println(
						"Entrada invalida. La contraseña debe tener minimo 8 caracteres. Al menos una mayuscula, una minuscula y un numero");
				System.out.println("Ingrese nuevamente la contraseña del usuario:");
				password = sc.nextLine();
			}

			usuario.setPassword(password);
			System.out.println("Contraseña guardada.");

			// Agregar usuario a la lista
			listaUsuarios.add(usuario);
			System.out.println(" Usuario registrado correctamente.");

			// Preguntar si desea continuar
			System.out.println("¿Desea registrar otro usuario? (s/n):");
			continuar = sc.nextLine();

		} // fin del while integrador.

		System.out.println(" Lista final de usuarios registrados:");
		for (Usuarios u : listaUsuarios) {
			System.out.println("- Nombre: " + u.getNombre() + " | Email: " + u.getEmail());
		}
	}

	// metodo mail repetido.

	public static boolean emailRepetido(ArrayList<Usuarios> lista, String email) {
		for (Usuarios u : lista) {
			if (u.getEmail().equalsIgnoreCase(email)) {
				return true;
			}
		}
		return false;
	}
}