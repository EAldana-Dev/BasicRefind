package refind;

import java.io.*;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Scanner;

public class Refind extends IOException 
{
    static Scanner scanner = new Scanner(System.in);
    
    //Clase del objeto a reportar y sus atributos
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
    

    //Clase para cambiar color
    static class Color
    {
        public static final String normalized = "\033[0m";
        public static final String black = "\033[30m";
        public static final String red = "\033[31m";
        public static final String green = "\033[32m";
        public static final String yellow = "\033[33m";
        public static final String blue = "\033[34m";
        public static final String purple = "\033[35m";
        public static final String cyan = "\033[36m";
        public static final String white = "\033[37m";
        public static final String bold = "\033[1m";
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
        // Cargar datos
        chargeUsers();
        chargeItems();

        String name = "";
        
        while(true)
        {
            while(option != 1)
            {
                System.out.println(Color.bold + "Ya tienes una cuenta? | Elige una opcion\n1)Iniciar Sesion\n2)Registrarse" + Color.normalized);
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
                    System.out.println(Color.red + "Opcion no reconocida, por favor introduce una opcion valida" + Color.normalized);
                    wait(2);
                    clear();
                }
            }
            
            clear();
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
            System.out.println(Color.purple + "Registro" + Color.normalized + "\nIntroduce tu nombre");
            name = scanner.nextLine();
            
            System.out.println("Introduce tu numero de boleta (Este sera tu usuario)");
            user = scanner.nextLine();
            
            System.out.println("Introduce una contrase\u00f1a");
            password = scanner.nextLine();
        
            System.out.printf(Color.cyan + "Nombre: %s | Usuario: %s | Contrase\u00f1a: %s" + Color.black + "- Es correcto?\n" + Color.normalized, name, user, password);
            isOk = scanner.nextLine();
            
            if(isOk.equalsIgnoreCase("si") && usedUser.indexOf(user) == -1)
            {
                usedUser.add(user);
                usedName.add(name);
                usedPass.add(password);
                
                //Guardar el usuario
                try(BufferedWriter userWriter = new BufferedWriter(new FileWriter("usersFile.txt", true)))
                {
                    Base64.Encoder encoder = Base64.getEncoder();
                    String encodedName = new String (encoder.encode(name.getBytes()));
                    String encodedUser = new String (encoder.encode(user.getBytes()));
                    String encodedPass = new String (encoder.encode(password.getBytes()));
                    
                    userWriter.write(encodedName + "|" + encodedUser + "|" + encodedPass);
                    userWriter.newLine();
                } catch(IOException e) {}

                System.out.println(Color.green + "Felicidades, has sido registrado!" + Color.normalized);
                wait(2);
                clear();
            }
            else
            {
                if(usedUser.indexOf(user) != -1)
                {
                    System.out.println(Color.yellow + "Usuario ya registrado, Desea salir?" + Color.normalized);
                    isOk = scanner.next();
                    clear();
                    
                }
                else
                {
                    isOk = "no";
                    System.out.println(Color.black + "Nuevamente" + Color.normalized);
                    wait(2);
                    clear();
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
                    System.out.println(Color.red + "Contrase\u00f1a incorrecta" + Color.normalized);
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
                System.out.println(Color.yellow + "Usuario no existente" + Color.normalized);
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
        System.out.printf(Color.bold + "Bienvenido a 'ReFind', %s\n" + Color.normalized, name_ );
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
                    
                    System.out.printf(Color.bold + "Hasta luego %s, vuelve pronto!\n" + Color.normalized, name_);
                    wait(2);
                    clear();
                    break;
                    
                default:
                    
                    System.out.println(Color.red + "Opcion no reconocida, por favor introduce una opcion valida" + Color.normalized);
                    option = 0;
                    wait(2);
                    clear();
                    break;
            }
        }
            
        
    }
    
    private static void report(String name_)
    {
        String[] answers = new String[5]; 
        int index = 0;
        
        clear();
        System.out.println("--------------Registro de objetos--------------");
        
        //For each para listas
        for (String question : questions) 
        {
            
            System.out.println(question);
            answers[index] = scanner.nextLine();
            index++;
            
        }
        
        
        stock.add(new Item(answers[0], answers[1], name_, answers[2], answers[4], answers[3]));
        
        //Guardar el item
        try(BufferedWriter itemWriter = new BufferedWriter(new FileWriter("itemsFile.txt", true)))
        {
            Base64.Encoder encoder = Base64.getEncoder();
            
            //Encriptar el item
            String eName = new String(encoder.encode(answers[0].getBytes()));
            String eColor = new String(encoder.encode(answers[1].getBytes()));
            String eOwner = new String(encoder.encode(name_.getBytes()));
            String ePlace = new String(encoder.encode(answers[2].getBytes()));
            String eClass = new String(encoder.encode(answers[4].getBytes()));
            String eSpec = new String(encoder.encode(answers[3].getBytes()));
            
            itemWriter.write(eName + "|" + eColor + "|" + eOwner + "|" + ePlace + "|" + eClass + "|" + eSpec);
            itemWriter.newLine();
        } catch(IOException e) {}
        
        System.out.println(Color.green + "Objeto guardado con exito!" + Color.normalized);
        wait(2);
        clear();
        
    }
    
    private static void search(String name_)
    {
        int number = 1;
        
        clear();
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
                if(number <= stock.size() && number > 0)
                {
                    stock.remove(number - 1);
                    
                    //Borrar items en el archivo
                    try(BufferedWriter writer = new BufferedWriter(new FileWriter("itemsFile.txt", false)))
                    {
                        Base64.Encoder encoder = Base64.getEncoder();
                        for(Item i : stock) {
                            String eName = new String(encoder.encode(i.itemName.getBytes()));
                            String eColor = new String(encoder.encode(i.color.getBytes()));
                            String eOwner = new String(encoder.encode(i.owner.getBytes()));
                            String ePlace = new String(encoder.encode(i.place.getBytes()));
                            String eClass = new String(encoder.encode(i.classroom.getBytes()));
                            String eSpec = new String(encoder.encode(i.specific.getBytes()));
                            
                            writer.write(eName + "|" + eColor + "|" + eOwner + "|" + ePlace + "|" + eClass + "|" + eSpec);
                            writer.newLine();
                        }
                    } catch(IOException e) {}

                    System.out.printf(Color.bold + "Gracias %s! Por favor regresa el objeto al propietario!\n" + Color.normalized, name_);
                    wait(2);
                    clear();
                }
                else
                {
                    System.out.printf(Color.red + "El objeto con ID '%d' no existe!\n" + Color.normalized, number);
                    wait(2);
                    clear();
                }
                
            }
            else
            {
                System.out.println("Okey, Hasta luego!");
                wait(2);
                clear();
            }
        }
        else
        {
            System.out.println( Color.yellow + "No hay objetos registrados!" + Color.normalized);
            wait(2);
            clear();
        }    
        
    }
    
    private static void WhatsReFind()
    {
        String dYBack = "no";
        System.out.println("\n============================================================\n" +
                           "                      ¿QUÉ ES REFIND?                        \n" +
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
        clear();
        
    }
    
    private static void clear() 
    {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    
    //Congelamiento de procesos con Thread.sleep
    public static void wait(int segundos) 
    {
        try 
        {
            Thread.sleep(segundos * 1000);
        } catch (InterruptedException e) 
        {        
            e.printStackTrace();
        }
    }
    
    //Cargar datos
    private static void chargeUsers() {
        try(BufferedReader reader = new BufferedReader(new FileReader("usersFile.txt"))) {
            String line;
            Base64.Decoder decoder = Base64.getDecoder();
            while((line = reader.readLine()) != null) 
            {
                String[] parts = line.split("\\|");
                if(parts.length == 3) {
                    usedName.add(new String(decoder.decode(parts[0])));
                    usedUser.add(new String(decoder.decode(parts[1])));
                    usedPass.add(new String(decoder.decode(parts[2])));
                }
            }
        } catch(IOException e) {}
    }

    private static void chargeItems() {
        try(BufferedReader reader = new BufferedReader(new FileReader("itemsFile.txt"))) 
        {
            String line;
            Base64.Decoder decoder = Base64.getDecoder();
            while((line = reader.readLine()) != null) 
            {
                String[] parts = line.split("\\|");
                if(parts.length == 6) 
                {
                    stock.add(new Item(
                        new String(decoder.decode(parts[0])),
                        new String(decoder.decode(parts[1])),
                        new String(decoder.decode(parts[2])),
                        new String(decoder.decode(parts[3])),
                        new String(decoder.decode(parts[4])),
                        new String(decoder.decode(parts[5]))
                    ));
                }
            }
        } catch(IOException e) {}
    }
}