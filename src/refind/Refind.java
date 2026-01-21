
package refind;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Refind extends IOException 
{
    static Scanner scanner = new Scanner(System.in);
    
    //Objeto a reportar y sus atributos
    static class Item
    {
        String itemName = "";
        String color = "";
        String owner = "";
        String place = "";
        String classroom = "";
        String specific = "";
        
        public Item(String itemName, String color, String owner, String place, String classroom, String specific)
        {
            this.owner = owner;
            this.itemName = itemName;
            this.color = color;
            this.place = place;
            this.classroom = classroom;
            this.specific = specific;
        }
    }
    
    //Lista para guardar objetos
    static ArrayList<Item> stock = new ArrayList<Item>();
    
    //Listas para el guardado de cuentas
    static ArrayList<String> usedPass = new ArrayList<String>();
    static ArrayList<String> usedUser = new ArrayList<String>();
    static ArrayList<String> usedName = new ArrayList<String>();
    
    //Arreglo para las preguntas
    static String[] questions = {"Que es el objeto? | Escribe el nombre", "Cual es el color predominante del objeto?", "Donde lo extraviaste?", "Tiene alguna caracteristica a destacar? | Describelo", "A que grupo perteneces?"};
    
    //Input de opciones
    static int option = 0;

    public static void main(String[] args) 
    {
        usedPass.add("root");
        usedUser.add("root");
        usedName.add("root");
        
        String name = "";
        
        while(true)
        {
            while(option != 1)
            {
                System.out.println("Ya tienes una cuenta? | Elige una opcion\n1)Iniciar Sesion\n2)Registrarse");
                option = scanner.nextInt();
                scanner.nextLine();
                if(option == 1)
                {
                    name = Login();
                }
                else if(option == 2)
                {
                    createAnAccount();
                }
                else
                {
                    System.out.println("Opcion no reconocida, por favor introduce una opcion valida");
                }
            }
            
            menu(name);
            

            
        }      
    }
    
    private static void createAnAccount()
    {
        String user = "";
        String name = "";
        String password = "";
        String isOk = "no";
        
        while(isOk.equalsIgnoreCase("no"))
        {
            System.out.println("Registro\nIntroduce tu nombre");
            name = scanner.nextLine();
            
            System.out.println("Introduce tu numero de boleta (Este sera tu usuario)");
            user = scanner.nextLine();
            
            System.out.println("Introduce una contrase\u00f1a");
            password = scanner.nextLine();
        
            System.out.printf("Nombre: %s | Usuario: %s | Contrase\u00f1a: %s - Es correcto?\n", name, user, password);
            isOk = scanner.next();
            
            if(isOk.equalsIgnoreCase("si") && usedUser.indexOf(user) == -1)
            {
                usedUser.add(user);
                usedName.add(name);
                usedPass.add(password);
                System.out.println("Felicidades, has sido registrado!");
            }
            else
            {
                if(usedUser.indexOf(user) != -1)
                {
                    System.out.println("Usuario ya registrado, Desea salir?");
                    isOk = scanner.next();
                    
                }
                else
                {
                    isOk = "no";
                    System.out.println("Nuevamente");
                }
                
            }
        }
        
        
    }
    
    private static String Login()
    {
        String user = "";
        String password = "";
        String name = "";
        String opt = "si";
        
        while(opt.equalsIgnoreCase("si"))
        {
            System.out.println("Introduce tu usuario (Boleta)");
            user = scanner.next();
        
            System.out.println("Introduce tu contrase\u00f1a");
            password = scanner.next();
        
            int pos = usedUser.indexOf(user);
            if(pos != -1)
            {
                pos = usedPass.indexOf(password);
            
                if(pos != -1)
                {
                    name = usedName.get(pos);
                    opt = "no";
                }
                else
                {
                    System.out.println("Contrase\u00f1a incorrecta");
                    System.out.println("Deseas volver a intentar");
                    opt = scanner.next();
                    if(!opt.equalsIgnoreCase("si"))
                    {
                        option = 0;
                    }
                }
            }
            else
            {
                System.out.println("Usuario no existente");
                System.out.println("Deseas volver a intentar? si/no");
                opt = scanner.next();
                if(!opt.equalsIgnoreCase("si"))
                {
                    option = 0;
                }
            }
            
            
        } 
        
        return name;
    }
    
    private static void menu(String name_)
    {
        option = 0;
        System.out.printf("Bienvenido a 'ReFind', %s\n", name_ );
        while(option == 0)
        {
            System.out.println("Introduce la opcion deseada\n1)Que es ReFind?\n2)Registrar un objeto\n3)Buscar un objeto\n4)Cerrar sesion");
            option = scanner.nextInt();
            scanner.nextLine();
            switch(option)
            {
                case 1:
                    
                    WhatsReFind();
                    option = 0;
                    break;
                    
                case 2:
                    
                    report(name_);
                    option = 0;
                    break;
                    
                case 3:
                    
                    search(name_);
                    option = 0;
                    break;
                    
                case 4:
                    
                    System.out.printf("Hasta luego %s, vuelve pronto!\n", name_);
                    
                    break;
                    
                default:
                    
                    System.out.println("Opcion no reconocida, por favor introduce una opcion valida");
                    option = 0;
                        
                    break;
            }
        }
            
        
    }
    
    private static void report(String name_)
    {
        String[] answers = new String[5]; 
        int index = 0;
        
        System.out.println("--------------Registro de objetos--------------");
        
        //For each para listas
        for (String question : questions) 
        {
            
            System.out.println(question);
            answers[index] = scanner.nextLine();
            index++;
            
        }
        
        
        stock.add(new Item(answers[0], answers[1], name_, answers[2], answers[4], answers[3]));
        
        System.out.println("Objeto guardado con exito!");
        
    }
    
    private static void search(String name_)
    {
        int number = 1;
        
        System.out.println("--------------Busqueda de objetos--------------");
        
        if(!stock.isEmpty())
        {
            //Creación de la tabla de objetos
                System.out.printf("%-10s %-10s %-15s %-10s %-15s %-25s %-10s\n", 
                "ID", "Due\u00f1o", "Nombre", "Color", "Lugar", "Caracteristica", "Grupo");   
            for (Item item : stock) 
            {
                System.out.printf("%-10d %-10s %-15s %-10s %-15s %-25s %-10s\n",
                number,
                item.owner, 
                item.itemName, 
                item.color, 
                item.place, 
                item.specific, 
                item.classroom);  
                number++;
            }
                System.out.println("Haz encontrado algun objeto para devolver? si/no");
                String input = scanner.next();
            if(input.equalsIgnoreCase("si"))
            {
                System.out.println("Qué objeto has encontrado? | Introduce el ID del objeto");
                number = scanner.nextInt();
                if(number <= stock.size())
                {
                    stock.remove(number - 1);
                    System.out.printf("Gracias %s! Por favor regresa el objeto al propietario!\n", name_);
                }
                else
                {
                    System.out.printf("El objeto con ID '%d' no existe!\n", number);
                }
                
            }
            else
            {
            System.out.println("Okey, Hasta luego!");
            }
        }
        else
        {
            System.out.println("No hay objetos registrados!");
        }    
        
    }
    
    private static void WhatsReFind()
    {
        String dYBack = "no";
        System.out.println("\n============================================================\n" +
                           "                      ¿QUÉ ES REFIND?                       \n" +
                           "============================================================\n" +
                           "ReFind es una herramienta de gestión de objetos extraviados\n" +
                           "diseñada para facilitar la recuperación de pertenencias\n" +
                           "dentro de la comunidad estudiantil del CECyT 9.\n\n" +
                           "OBJETIVOS:\n" +
                           "1. Gestionar los reportes de objetos perdidos.\n" +
                           "2. Permitir la búsqueda rápida mediante ID y características.\n" +
                           "3. Fomentar la honestidad y el apoyo entre compañeros.\n" +
                           "============================================================");
        while(dYBack.equalsIgnoreCase("no"))
        {
            System.out.println("Deseas volver al menu?");
            dYBack = scanner.nextLine();
        }
        
    }
    
    
    
}
