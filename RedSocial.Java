import java.util.Scanner;

public class RedSocial {
    static ListaDoble[] usuarios = new ListaDoble[26]; 

    // Función para mapear letra inicial a índice 
    public static int letraIndex(char c) {
        c = Character.toUpperCase(c);
        if (c >= 'A' && c <= 'Z') {
            if (c >= 'Ñ') return c - 'A' - 1; 
            return c - 'A';
        }
        return -1;
    }

    public static void main(String[] args) {
        for (int i = 0; i < usuarios.length; i++) {
            usuarios[i] = new ListaDoble();
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("¿Es tu primera vez en el sistema? (SI/NO): ");
        String respuesta = sc.nextLine().trim().toUpperCase();

        if (respuesta.equals("SI")) {
            System.out.print("Ingresa tu nombre completo (Apellidos y Nombres): ");
            String nombre = sc.nextLine().trim().toUpperCase();
            System.out.print("Ingresa tu DNI: ");
            String dni = sc.nextLine().trim().toUpperCase();

            char inicial = nombre.charAt(0);
            int idx = letraIndex(inicial);
            if (idx != -1) {
                usuarios[idx].insertar(nombre, dni);
                System.out.println("Usuario " + nombre + " registrado con éxito.");
            }

        } else if (respuesta.equals("NO")) {
            int intentos = 0;
            boolean encontrado = false;

            while (intentos < 3 && !encontrado) {
                System.out.print("Ingresa tu nombre completo (Apellidos y Nombres): ");
                String nombre = sc.nextLine().trim().toUpperCase();
                System.out.print("Ingresa tu DNI: ");
                String dni = sc.nextLine().trim().toUpperCase();

                char inicial = nombre.charAt(0);
                int idx = letraIndex(inicial);

                if (idx != -1 && usuarios[idx].buscar(nombre, dni)) {
                    System.out.println("¡Bienvenido de nuevo, " + nombre + "!");
                    encontrado = true;
                } else {
                    intentos++;
                    System.out.println("Usuario no encontrado. Intento " + intentos + "/3");
                }
            }
            if (!encontrado) {
                System.out.println("¡Vuelva pronto!");
            }
        } else {
            System.out.println("Respuesta no válida.");
        }

        sc.close();
    }
}

class NodoUsuario {
    String nombre;
    String dni;
    NodoUsuario prev, next;

    public NodoUsuario(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
        this.prev = null;
        this.next = null;
    }
}

class ListaDoble {
    NodoUsuario head, tail;

    public void insertar(String nombre, String dni) {
        NodoUsuario nuevo = new NodoUsuario(nombre, dni);
        if (head == null) {
            head = tail = nuevo;
        } else {
            tail.next = nuevo;
            nuevo.prev = tail;
            tail = nuevo;
        }
    }

    public boolean buscar(String nombre, String dni) {
        NodoUsuario actual = head;
        while (actual != null) {
            if (actual.nombre.equals(nombre) && actual.dni.equals(dni)) {
                return true;
            }
            actual = actual.next;
        }
        return false;
    }
}