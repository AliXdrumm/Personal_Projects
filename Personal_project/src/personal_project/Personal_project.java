/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package personal_project;
import java.util.Scanner;
/**
 *
 * @author licce
 */
public class Personal_project {
   
    public static String PWD = "12345";
    public static String USU = "MARLENE";
    public static String PAS = "54321";
    public static String INV = "INVITADO";
    final static Scanner input = new Scanner (System.in);
    public static double Ventdolarapeso = 17.95;
    public static double Ventdolaraeuro = 0.85;
    public static double Venteuroapeso = 21.11;
    public static double Venteuroadolar = 1.18;
    public static double Ventpesoadolar = 0.056;
    public static double Ventpesoaeuro = 0.047;
    public static double Compdolarapeso = 17.95;
    public static double Compdolaraeuro = 0.85;
    public static double Compeuroapeso = 21.11;
    public static double Compeuroadolar = 1.18;
    public static double Comppesoadolar = 0.056;
    public static double Comppesoaeuro = 0.047;  
     public static int Compras = 0;
     public static int Compraspesos = 0;
     public static int Comprasdolares = 0;
     public static int Compraseuros = 0;
     public static int Ventas = 0;
     public static int Ventaspesos = 0;
     public static int Ventasdolares = 0;
     public static int Ventaseuros = 0;
     public static double Pesos = 1000;
     public static double Dolares = 1000;
     public static double Euros = 1000;
    public static void main(String[] args) {
        int seleccion;
        menuInicio();
        
      do{
      menuPrincipal();
      seleccion = input.nextInt();
      
      if(seleccion == 1){
      costosActualizados();
      
      }if(seleccion == 2){
      comprasDe();
          
      }if(seleccion == 3){
      ventasDe();
          
      }if(seleccion == 4){
      contarBilletes();
          
      }if(seleccion == 5){
      verInventario();
      
      }if(seleccion == 6){
      verCostos();
      
      }if(seleccion == 7){
      modificarInventario();
      
      }
      }while(seleccion != -1);
      System.out.println("-------------Hasta luego!!---------------");
        
        }
    public static void menuInicio(){
    String usuario, contra;
        System.out.println("-------------SISTEMA DE ADMINISTRACIÓN DE EURODOLAR------------");
        do{
            System.out.println("Introduce el usuario:");
            usuario = input.nextLine();
            System.out.println("Introduce la contraseña: ");
            contra = input.nextLine();
    if(usuario.equals(USU) && contra.equals(PWD)){
        System.out.println("--------------Acceso concedido------------");
        System.out.println("--------------Bienvenido " + USU + "--------------");
        
    }
    }while(!(usuario.equals(USU) && contra.equals(PWD)));
    }
    public static void menuPrincipal(){
        System.out.println("----------------------------------------------------");
        System.out.println("Seleccione una de las opciones:");
        System.out.println("1.Actualizar el costo");
        System.out.println("2.Compras");
        System.out.println("3.Ventas");
        System.out.println("4.Contar billetes");
        System.out.println("5.Ver inventario");
        System.out.println("6.Ver costos");
        System.out.println("7.Modificar inventario");
        System.out.println("-1.Salir");
        System.out.println("----------------------------------------------------");
    }
    public static void costosActualizados(){
        int billes, dato;
        
        do{
        System.out.println("-----------ACTUALIZAR COSTOS--------------------");
        System.out.println("Qué costos vas a actualizar?");
        System.out.println("1.Compra de dinero");
        System.out.println("2.Venta de dinero");
        System.out.println("-1.Salir");
        dato = input.nextInt();
        
        if(dato == 1){
        do{
        System.out.println("-----------ACTUALIZAR COSTOS--------------------");
        System.out.println("Que tipo de dinero estas usando?");
        System.out.println("1.Pesos");
        System.out.println("2.Dólar");
        System.out.println("3.Euro");
        System.out.println("-1.Salir");
        System.out.println("----------------------------------------------------");
        billes = input.nextInt();
        
        if(billes == 1){
             pesoS();   
                
        }if(billes == 2){
             dolareS();   
            
        }if(billes == 3){
             euroS();   
        
      }
        }while(billes != -1);
        
        }if(dato == 2){       
        do{
        System.out.println("-----------ACTUALIZAR COSTOS--------------------");
        System.out.println("Que tipo de dinero estas usando?");
        System.out.println("1.Pesos");
        System.out.println("2.Dólar");
        System.out.println("3.Euro");
        System.out.println("-1.Salir");
        System.out.println("----------------------------------------------------");
        billes = input.nextInt();
        
        if(billes == 1){
                pesosA();
                
        }if(billes == 2){
                dolarA();
                
        }if(billes == 3){
                euroA();
        
      }
        }while(billes != -1);
      }
        }while(dato != -1);
    }
    public static void pesosA(){
        int peso;
        do{
      System.out.println("----------------------------------------------------");
      System.out.println("A que lo vas a actualizar?");
        System.out.println("1.Dolares");
        System.out.println("2.Euros");
        System.out.println("-1.Salir");
        peso = input.nextInt();
        if(peso == 1){
        pesoDolar();
        
        }if(peso == 2){
        pesoEuro();
        
        }
        }while(peso != -1);
    }
    public static void pesoDolar(){
        
        int aceptar;
        do{
    System.out.println("----------------------------------------------------");
        System.out.println("Introduzca el nuevo precio del dolar:");
        Ventpesoadolar = input.nextDouble();
        System.out.println("----------------------------------------------------");
        System.out.println("Precio actualizado exitosamente!!");
        System.out.println("Quiere volver a actualizar? 1= si/ 2= no");
        aceptar = input.nextInt();
        }while(aceptar != 2);
    }
    public static void pesoEuro(){
        
        int aceptar;
        do{
    System.out.println("----------------------------------------------------");
        System.out.println("Introduzca el nuevo precio del dolar:");
        Ventpesoaeuro = input.nextDouble();
        System.out.println("----------------------------------------------------");
        System.out.println("Precio actualizado exitosamente!!");
        System.out.println("Quiere volver a actualizar? 1= si/ 2= no");
        aceptar = input.nextInt();
        }while(aceptar != 2);
    }
    public static void dolarA(){
        int dolar;
        do{
      System.out.println("----------------------------------------------------");
      System.out.println("A que lo vas a actualizar?");
        System.out.println("1.Pesos");
        System.out.println("2.Euros");
        System.out.println("-1.Salir");
        dolar = input.nextInt();
        if(dolar == 1){
       dolarPeso();
        
        }if(dolar == 2){
        dolarEuro();
            
        }
        }while(dolar != -1);
    }
    public static void dolarPeso(){
        int aceptar;
        do{
    System.out.println("----------------------------------------------------");
        System.out.println("Introduzca el nuevo precio del dolar:");
        Ventdolarapeso = input.nextDouble();
        System.out.println("----------------------------------------------------");
        System.out.println("Precio actualizado exitosamente!!");
        System.out.println("Quiere volver a actualizar? 1= si/ 2= no");
        aceptar = input.nextInt();
        }while(aceptar != 2);
    }
    public static void dolarEuro(){
        int aceptar;
        do{
    System.out.println("----------------------------------------------------");
        System.out.println("Introduzca el nuevo precio del dolar:");
        Ventdolaraeuro = input.nextDouble();
        System.out.println("----------------------------------------------------");
        System.out.println("Precio actualizado exitosamente!!");
        System.out.println("Quiere volver a actualizar? 1= si/ 2= no");
        aceptar = input.nextInt();
        }while(aceptar != 2);
    }
    public static void euroA(){
        int euro;
        do{
      System.out.println("----------------------------------------------------");
      System.out.println("A que lo vas a actualizar?");
        System.out.println("1.Pesos");
        System.out.println("2.Dolares");
        System.out.println("-1.Salir");
        euro = input.nextInt();
        if(euro == 1){
            euroPeso();
        
        }if(euro == 2){
            euroDolar();
            
        }
        }while(euro != -1);
    }
    public static void euroPeso(){
        int aceptar;
        do{
    System.out.println("----------------------------------------------------");
        System.out.println("Introduzca el nuevo precio del dolar:");
        Venteuroapeso = input.nextDouble();
        System.out.println("----------------------------------------------------");
        System.out.println("Precio actualizado exitosamente!!");
        System.out.println("Quiere volver a actualizar? 1= si/ 2= no");
        aceptar = input.nextInt();
        }while(aceptar != 2);
    }
    public static void euroDolar(){
        int aceptar;
        do{
    System.out.println("----------------------------------------------------");
        System.out.println("Introduzca el nuevo precio del dolar:");
        Venteuroadolar = input.nextDouble();
        System.out.println("----------------------------------------------------");
        System.out.println("Precio actualizado exitosamente!!");
        System.out.println("Quiere volver a actualizar? 1= si/ 2= no");
        aceptar = input.nextInt();
        }while(aceptar != 2);
    }
        public static void pesoS(){
        int peso;
        do{
      System.out.println("----------------------------------------------------");
      System.out.println("A que lo vas a actualizar?");
        System.out.println("1.Dolares");
        System.out.println("2.Euros");
        System.out.println("-1.Salir");
        peso = input.nextInt();
        if(peso == 1){
        pesoDolar2();
        
        }if(peso == 2){
        pesoEuro2();
        
        }
        }while(peso != -1);
    }
    public static void pesoDolar2(){
        
        int aceptar;
        do{
    System.out.println("----------------------------------------------------");
        System.out.println("Introduzca el nuevo precio del dolar:");
        Comppesoadolar = input.nextDouble();
        System.out.println("----------------------------------------------------");
        System.out.println("Precio actualizado exitosamente!!");
        System.out.println("Quiere volver a actualizar? 1= si/ 2= no");
        aceptar = input.nextInt();
        }while(aceptar != 2);
    }
    public static void pesoEuro2(){
        
        int aceptar;
        do{
    System.out.println("----------------------------------------------------");
        System.out.println("Introduzca el nuevo precio del dolar:");
        Comppesoaeuro = input.nextDouble();
        System.out.println("----------------------------------------------------");
        System.out.println("Precio actualizado exitosamente!!");
        System.out.println("Quiere volver a actualizar? 1= si/ 2= no");
        aceptar = input.nextInt();
        }while(aceptar != 2);
    }
    public static void dolareS(){
        int dolar;
        do{
      System.out.println("----------------------------------------------------");
      System.out.println("A que lo vas a actualizar?");
        System.out.println("1.Pesos");
        System.out.println("2.Euros");
        System.out.println("-1.Salir");
        dolar = input.nextInt();
        if(dolar == 1){
       dolarPeso2();
        
        }if(dolar == 2){
        dolarEuro2();
            
        }
        }while(dolar != -1);
    }
    public static void dolarPeso2(){
        int aceptar;
        do{
    System.out.println("----------------------------------------------------");
        System.out.println("Introduzca el nuevo precio del dolar:");
        Compdolarapeso = input.nextDouble();
        System.out.println("----------------------------------------------------");
        System.out.println("Precio actualizado exitosamente!!");
        System.out.println("Quiere volver a actualizar? 1= si/ 2= no");
        aceptar = input.nextInt();
        }while(aceptar != 2);
    }
    public static void dolarEuro2(){
        int aceptar;
        do{
    System.out.println("----------------------------------------------------");
        System.out.println("Introduzca el nuevo precio del dolar:");
        Compdolaraeuro = input.nextDouble();
        System.out.println("----------------------------------------------------");
        System.out.println("Precio actualizado exitosamente!!");
        System.out.println("Quiere volver a actualizar? 1= si/ 2= no");
        aceptar = input.nextInt();
        }while(aceptar != 2);
    }
    public static void euroS(){
        int euro;
        do{
      System.out.println("----------------------------------------------------");
      System.out.println("A que lo vas a actualizar?");
        System.out.println("1.Pesos");
        System.out.println("2.Dolares");
        System.out.println("-1.Salir");
        euro = input.nextInt();
        if(euro == 1){
            euroPeso2();
        
        }if(euro == 2){
            euroDolar2();
            
        }
        }while(euro != -1);
    }
    public static void euroPeso2(){
        int aceptar;
        do{
    System.out.println("----------------------------------------------------");
        System.out.println("Introduzca el nuevo precio del dolar:");
        Compeuroapeso = input.nextDouble();
        System.out.println("----------------------------------------------------");
        System.out.println("Precio actualizado exitosamente!!");
        System.out.println("Quiere volver a actualizar? 1= si/ 2= no");
        aceptar = input.nextInt();
        }while(aceptar != 2);
    }
    public static void euroDolar2(){
        int aceptar;
        do{
    System.out.println("----------------------------------------------------");
        System.out.println("Introduzca el nuevo precio del dolar:");
        Compeuroadolar = input.nextDouble();
        System.out.println("----------------------------------------------------");
        System.out.println("Precio actualizado exitosamente!!");
        System.out.println("Quiere volver a actualizar? 1= si/ 2= no");
        aceptar = input.nextInt();
        }while(aceptar != 2);
    }
    public static void comprasDe(){
        int seleccion, inicio;
        do{
        System.out.println("------------COMPRAS---------------");
            System.out.println("Qué acción vas a realizar?");
            System.out.println("1.Ver compras");
            System.out.println("2.Realizar una compra");
            System.out.println("-1.Salir");
            inicio = input.nextInt();
            
            if(inicio == 1){
            compraDe();
            
            }if(inicio == 2){
            do{
        System.out.println("------------COMPRAS---------------");
        System.out.println("Desde que moneda estas realizando la compra?");
        System.out.println("1.Pesos");
        System.out.println("2.Dólares");
        System.out.println("3.Éuros");
        System.out.println("-1.Salir");
            System.out.println("---------------------------------------");
        seleccion = input.nextInt();
        
        if(seleccion == 1){
        pesoA();
        
        }if(seleccion == 2){
        dolaresA();
        
        }if(seleccion == 3){
        eurosA();
        
        }else
                System.out.println("Introduzca un numero válido por favor");
        System.out.println("---------------------------------------");
        }while(seleccion != -1);
            }
        }while(inicio != -1);       
    }
    public static void pesoA(){
        int aceptar;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Que compra vas a realizar?");
            System.out.println("1.Dólares");
            System.out.println("2.Euros");
            System.out.println("-1.Salir");
            aceptar = input.nextInt();
        if(aceptar == 1){
        pesoaDolar();
        
        }if(aceptar == 2){
        pesoaEuro();
        
        }
        }while(aceptar != -1);
    }
    public static void compraDe(){
    int selec, dato;
    do{
    System.out.println("-------------------------------------------");    
    System.out.println("En este momento se han realizado: " + Compras + " compras en general");
        System.out.println("Quieres consultar las compras por separado? 1= si/ 2= n0");
        selec = input.nextInt();
        System.out.println("-------------------------------------------");
        if(selec == 1){
            System.out.println("Seleccione el tipo de dinero");
            System.out.println("1.Pesos");
            System.out.println("2.Dólares");
            System.out.println("3.Éuros");
            dato = input.nextInt();
            
            if(dato == 1){
                System.out.println("---------------------------------------");
                System.out.println("Se han realizado: " + Compraspesos + " compras de pesos");
                
            }if(dato == 2){
                System.out.println("---------------------------------------");
            System.out.println("Se han realizado: " + Comprasdolares + " compras de dólares");
            
            }if(dato == 3){
                System.out.println("---------------------------------------");
            System.out.println("Se han realizado: " + Compraseuros + " compras de éuros");
            
            }
        }
           }while(selec != 2);
    }
    public static void pesoaDolar(){
    int volver;
    double moneda, compras;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Introduce la cantidad de dinero a cambiar");
            moneda = input.nextDouble();
            compras = moneda *Comppesoadolar;
            Compras += 1;
            Pesos = Pesos + moneda;
            Dolares = Dolares - compras;
            Compraspesos += 1;
            System.out.println("Compra realizada con éxito!!!!!");
            System.out.println("La cantidad de dinero que salió fue de: " + "$" + compras + " dólares");
            System.out.println("-------------------------------------------");
            System.out.println("Deseas volver a comprar? 1= si/2= no");
            volver = input.nextInt();
        }while(volver != 2);
    }
    public static void pesoaEuro(){
    int volver;
    double moneda, compras;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Introduce la cantidad de dinero a cambiar");
            moneda = input.nextDouble();
            compras = moneda *Comppesoaeuro;
            Pesos = Pesos + moneda;
            Euros = Euros - compras;
            Compras += 1;
            Compraspesos += 1; 
            System.out.println("Compra realizada con éxito!!!!!");
            System.out.println("La cantidad de dinero que salió fue de: " + "$" + compras + " dólares");
            System.out.println("-------------------------------------------");
            System.out.println("Deseas volver a comprar? 1= si/2= no");
            volver = input.nextInt();
        }while(volver != 2);
    }
    public static void dolaresA(){
    int aceptar;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Que compra vas a realizar?");
            System.out.println("1.Pesos");
            System.out.println("2.Euros");
            System.out.println("-1.Salir");
            aceptar = input.nextInt();
        if(aceptar == 1){
        dolaraPeso();
        
        }if(aceptar == 2){
        dolaraEuro();
        
        }
        }while(aceptar != -1);
    }
    public static void dolaraPeso(){
    int volver;
    double moneda, compras;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Introduce la cantidad de dinero a cambiar");
            moneda = input.nextDouble();
            compras = moneda *Compdolarapeso;
            Compras += 1;
            Dolares = Dolares + moneda;
            Pesos = Pesos - compras;
            Comprasdolares += 1;
            System.out.println("Compra realizada con éxito!!!!!");
            System.out.println("La cantidad de dinero que salió fue de: " + "$" + compras + " dólares");
            System.out.println("-------------------------------------------");
            System.out.println("Deseas volver a comprar? 1= si/2= no");
            volver = input.nextInt();
        }while(volver != 2);
    }
    public static void dolaraEuro(){
    int volver;
    double moneda, compras;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Introduce la cantidad de dinero a cambiar");
            moneda = input.nextDouble();
            compras = moneda *Compdolaraeuro;
            Compras += 1;
            Dolares = Dolares + moneda;
            Euros = Euros - compras;
            Comprasdolares += 1;
            System.out.println("Compra realizada con éxito!!!!!");
            System.out.println("La cantidad de dinero que salió fue de: " + "$" + compras + " dólares");
            System.out.println("-------------------------------------------");
            System.out.println("Deseas volver a comprar? 1= si/2= no");
            volver = input.nextInt();
        }while(volver != 2);
    }
    public static void eurosA(){
    int aceptar;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Que compra vas a realizar?");
            System.out.println("1.Pesos");
            System.out.println("2.Dólares");
            System.out.println("-1.Salir");
            aceptar = input.nextInt();
        if(aceptar == 1){
        euroaPeso();
        
        }if(aceptar == 2){
        euroaDolar();
        
        }
        }while(aceptar != -1);
    }
     public static void euroaPeso(){
    int volver;
    double moneda, compras;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Introduce la cantidad de dinero a cambiar");
            moneda = input.nextDouble();
            compras = moneda * Compeuroapeso;
            Compras += 1;
            Euros = Euros + moneda;
            Pesos = Pesos - compras;
            Compraseuros += 1;
            System.out.println("Compra realizada con éxito!!!!!");
            System.out.println("La cantidad de dinero que salió fue de: " + "$" + compras + " dólares");
            System.out.println("-------------------------------------------");
            System.out.println("Deseas volver a comprar? 1= si/2= no");
            volver = input.nextInt();
        }while(volver != 2);
    }
     public static void euroaDolar(){
    int volver;
    double moneda, compras;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Introduce la cantidad de dinero a cambiar");
            moneda = input.nextDouble();
            compras = moneda * Compeuroadolar;
            Compras += 1;
            Euros = Euros + moneda;
            Dolares = Dolares - compras;
            Compraseuros += 1;
            System.out.println("Compra realizada con éxito!!!!!");
            System.out.println("La cantidad de dinero que salió fue de: " + "$" + compras + " dólares");
            System.out.println("-------------------------------------------");
            System.out.println("Deseas volver a comprar? 1= si/2= no");
            volver = input.nextInt();
        }while(volver != 2);
    }
    public static void ventasDe(){
    int seleccion, dato;
    do{
    System.out.println("------------VENTAS---------------");
        System.out.println("Selecciona la accion que vas a realizar");
        System.out.println("1.Ver ventas");
        System.out.println("2.Realizar una venta");
        System.out.println("-1.Salir");
        dato = input.nextInt();
        
        if(dato == 1){
        ventaDe();
        
        }if(dato == 2){
        do{
        System.out.println("------------VENTAS---------------");
        System.out.println("Desde que moneda estas realizando la compra?");
        System.out.println("1.Pesos");
        System.out.println("2.Dólares");
        System.out.println("3.Éuros");
        System.out.println("-1.Salir");
            System.out.println("---------------------------------------");
        seleccion = input.nextInt();
        
        if(seleccion == 1){
        pesoa();
        
        }if(seleccion == 2){
        dolaresa();
        
        }if(seleccion == 3){
        eurosa();
        
        }
        }while(seleccion != -1);
    }
    }while(dato != -1);
        
    }
    public static void ventaDe(){
    int selec, dato;
    do{
    System.out.println("-------------------------------------------");    
    System.out.println("En este momento se han realizado: " + Ventas + " ventas en general");
        System.out.println("Quieres consultar las compras por separado? 1= si/ 2= n0");
        selec = input.nextInt();
        System.out.println("-------------------------------------------");
        if(selec == 1){
            System.out.println("Seleccione el tipo de dinero");
            System.out.println("1.Pesos");
            System.out.println("2.Dólares");
            System.out.println("3.Éuros");
            dato = input.nextInt();
            
            if(dato == 1){
                System.out.println("---------------------------------------");
                System.out.println("Se han realizado: " + Ventaspesos + " ventas de pesos");
                
            }if(dato == 2){
                System.out.println("---------------------------------------");
            System.out.println("Se han realizado: " + Ventasdolares + " ventas de dólares");
            
            }if(dato == 3){
                System.out.println("---------------------------------------");
            System.out.println("Se han realizado: " + Ventaseuros + " ventas de éuros");
            
            }
    }
     }while(selec != 2);
    }
    public static void pesoa(){
        int aceptar;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Que compra vas a realizar?");
            System.out.println("1.Dólares");
            System.out.println("2.Euros");
            System.out.println("-1.Salir");
            aceptar = input.nextInt();
        if(aceptar == 1){
        pesoaDolares();
        
        }if(aceptar == 2){
        pesoaEuros();
        
        }
        }while(aceptar != -1);
    }
    public static void pesoaDolares(){
    int volver;
    double moneda, venta;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Introduce la cantidad de dinero a cambiar");
            moneda = input.nextDouble();
            venta = moneda *Ventpesoadolar;
            Ventas += 1;
            Pesos = Pesos - moneda;
            Dolares = Dolares + venta;
            Ventaspesos += 1;
            System.out.println("Compra realizada con éxito!!!!!");
            System.out.println("La cantidad de dinero que salió fue de: " + "$" + venta + " dólares");
            System.out.println("-------------------------------------------");
            System.out.println("Deseas volver a comprar? 1= si/2= no");
            volver = input.nextInt();
        }while(volver != 2);
    }
    public static void pesoaEuros(){
    int volver;
    double moneda, venta;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Introduce la cantidad de dinero a cambiar");
            moneda = input.nextDouble();
            venta = moneda *Ventpesoaeuro;
            Pesos = Pesos - moneda;
            Euros = Euros + venta;
            Ventas += 1;
            Ventaspesos += 1;
            System.out.println("Compra realizada con éxito!!!!!");
            System.out.println("La cantidad de dinero que salió fue de: " + "$" + venta + " dólares");
            System.out.println("-------------------------------------------");
            System.out.println("Deseas volver a comprar? 1= si/2= no");
            volver = input.nextInt();
        }while(volver != 2);
    }
    public static void dolaresa(){
    int aceptar;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Que compra vas a realizar?");
            System.out.println("1.Pesos");
            System.out.println("2.Euros");
            System.out.println("-1.Salir");
            aceptar = input.nextInt();
        if(aceptar == 1){
        dolaraPesos();
        
        }if(aceptar == 2){
        dolaraEuros();
        
        }else
                System.out.println("Introduce un numero válido por favor");
        }while(aceptar != -1);
    }
    public static void dolaraPesos(){
    int volver;
    double moneda, venta;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Introduce la cantidad de dinero a cambiar");
            moneda = input.nextDouble();
            venta = moneda *Ventdolarapeso;
            Ventas += 1;
            Dolares = Dolares - moneda;
            Pesos = Pesos + venta;
            Ventasdolares += 1;
            System.out.println("Compra realizada con éxito!!!!!");
            System.out.println("La cantidad de dinero que salió fue de: " + "$" + venta + " dólares");
            System.out.println("-------------------------------------------");
            System.out.println("Deseas volver a comprar? 1= si/2= no");
            volver = input.nextInt();
        }while(volver != 2);
    }
    public static void dolaraEuros(){
    int volver;
    double moneda, venta;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Introduce la cantidad de dinero a cambiar");
            moneda = input.nextDouble();
            venta = moneda *Ventdolaraeuro;
            Ventas += 1;
            Dolares = Dolares - moneda;
            Euros = Euros + venta;
            Ventasdolares += 1;
            System.out.println("Compra realizada con éxito!!!!!");
            System.out.println("La cantidad de dinero que salió fue de: " + "$" + venta + " dólares");
            System.out.println("-------------------------------------------");
            System.out.println("Deseas volver a comprar? 1= si/2= no");
            volver = input.nextInt();
        }while(volver != 2);
    }
    public static void eurosa(){
    int aceptar;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Que compra vas a realizar?");
            System.out.println("1.Pesos");
            System.out.println("2.Dólares");
            System.out.println("-1.Salir");
            aceptar = input.nextInt();
        if(aceptar == 1){
        euroaPesos();
        
        }if(aceptar == 2){
        euroaDolares();
        
        }else
                System.out.println("Introduce un numero válido por favor");
        }while(aceptar != -1);
    }
     public static void euroaPesos(){
    int volver;
    double moneda, venta;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Introduce la cantidad de dinero a cambiar");
            moneda = input.nextDouble();
            venta = moneda * Venteuroapeso;
            Ventas += 1;
            Euros = Euros - moneda;
            Pesos = Pesos + venta;
            Ventaseuros += 1;
            System.out.println("Compra realizada con éxito!!!!!");
            System.out.println("La cantidad de dinero que salió fue de: " + "$" + venta + " dólares");
            System.out.println("-------------------------------------------");
            System.out.println("Deseas volver a comprar? 1= si/2= no");
            volver = input.nextInt();
        }while(volver != 2);
    }
     public static void euroaDolares(){
    int volver;
    double moneda, venta;
        do{
        System.out.println("-------------------------------------------");
            System.out.println("Introduce la cantidad de dinero a cambiar");
            moneda = input.nextDouble();
            venta = moneda * Venteuroadolar;
            Ventas += 1;
            Euros = Euros - moneda;
            Dolares = Dolares + venta;
            Ventaseuros += 1; 
            System.out.println("Compra realizada con éxito!!!!!");
            System.out.println("La cantidad de dinero que salió fue de: " + "$" + venta + " dólares");
            System.out.println("-------------------------------------------");
            System.out.println("Deseas volver a comprar? 1= si/2= no");
            volver = input.nextInt();
        }while(volver != 2);
    }
    public static void contarBilletes(){
        int dato;
        do{
        System.out.println("---------------CONTAR BILLETES----------------");
        System.out.println("Seleccione 1 para cancelar");
        System.out.println("Conectando con la máquina................");
        dato = input.nextInt();
        
        }while(dato != 1);
        System.out.println("----------------------------------------");
        System.out.println("Conexión interrumpida, no se pudo conectar con la máquina");
        System.out.println("Intentelo más tarde o reinicie la máquina");
        System.out.println("----------------------------------------");
    }
    public static void verInventario(){
        int dato;
        do{
            System.out.println("-----------------INVENTARIO--------------------------");
            System.out.println("Selecciona el dinero que quieres ver");
            System.out.println("1.Pesos");
            System.out.println("2.Dólares");
            System.out.println("3.Éuros");
            System.out.println("-1.Salir");
            dato = input.nextInt();
            
            if(dato == 1){
                System.out.println("En este momento se cuentan con: " + "$" + Pesos + " pesos");
                System.out.println("----------------------------------------");
                if(Pesos == 200){
                    System.out.println("Esta por terminarse el dinero, procure rellenar pronto");
                    System.out.println("----------------------------------------");
                }if(Pesos <= 0){
                    System.out.println("Inventario vacío, vuelva a rellenar con el provedor");
                    System.out.println("----------------------------------------");
                }
            
            }if(dato == 2){
                System.out.println("En este momento se cuentan con: " + "$" + Dolares + " pesos");
                System.out.println("----------------------------------------");
                if(Dolares == 200){
                    System.out.println("Esta por terminarse el dinero, procure rellenar pronto");
                    System.out.println("----------------------------------------");
                }if(Dolares <= 0){
                    System.out.println("Inventario vacío, vuelva a rellenar con el provedor");
                    System.out.println("----------------------------------------");
                }
            }if(dato == 3){
                System.out.println("En este momento se cuentan con: " + "$" + Euros + " pesos");
                System.out.println("----------------------------------------");
                if(Euros == 200){
                    System.out.println("Esta por terminarse el dinero, procure rellenar pronto");
                    System.out.println("----------------------------------------");
                }if(Euros <= 0){
                    System.out.println("Inventario vacío, vuelva a rellenar con el provedor");
                    System.out.println("----------------------------------------");
                }
            }
        }while(dato != -1);
    }
    public static void verCostos(){
        int dato;
        do{
            System.out.println("----------------COSTOS-----------");
            System.out.println("Desde qué moneda lo estás viendo?");
            System.out.println("1.Pesos");
            System.out.println("2.Dólares");
            System.out.println("3.Euros");
            System.out.println("-1.Salir");
            dato = input.nextInt();
            
            if(dato == 1){
            pesosMios();
            
            }if(dato == 2){
            dolaresMios();
                    
            }if(dato == 3){
            eurosMios();
                    
            }
        }while(dato != -1);
    }
    public static void pesosMios(){
        int dato;
        do{
    System.out.println("---------------------------------------");
        System.out.println("Selecciona de pesos a que otra moneda");
        System.out.println("1.Dólares");
        System.out.println("2.Éuros");
        System.out.println("-1.Salir");
        dato = input.nextInt();
        
        if(dato == 1){
        System.out.println("---------------------------------------");
            System.out.println("El precio actual de ventaa de peso-dólar es de: " + "$" + Ventpesoadolar + " dólares, y compra de peso-dólar es de: " + "$" + Comppesoadolar + " dólares");
            
        }if(dato == 2){
        System.out.println("El precio actual de venta de peso-éuro es de: " + "$" + Ventpesoaeuro + " éuros, y compra de peso-éuro es de: " + "$" + Comppesoaeuro + " éuros");
        
        }
        }while(dato != -1);
    }
    public static void dolaresMios(){
       int dato;
        do{
    System.out.println("---------------------------------------");
        System.out.println("Selecciona de pesos a que otra moneda");
        System.out.println("1.Pesos");
        System.out.println("2.Éuros");
        System.out.println("-1.Salir");
        dato = input.nextInt();
        
        if(dato == 1){
        System.out.println("---------------------------------------");
            System.out.println("El precio actual de venta de dólar-peso es de: " + "$" + Ventdolarapeso + " pesos, y compra de dólar-peso es de: " + "$" + Compdolarapeso + " pesos");
            
        }if(dato == 2){
        System.out.println("El precio actual de venta de dólar-éuro es de: " + "$" + Ventdolaraeuro + " éuros, y compra de dólar-éuro es de: " + "$" + Compdolaraeuro + " éuros");
        
        }
        }while(dato != -1);
    }
  public static void eurosMios(){
  int dato;
        do{
    System.out.println("---------------------------------------");
        System.out.println("Selecciona de pesos a que otra moneda");
        System.out.println("1.Pesos");
        System.out.println("2.Dólares");
        System.out.println("-1.Salir");
        dato = input.nextInt();
        
        if(dato == 1){
        System.out.println("---------------------------------------");
            System.out.println("El precio actual de venta de éuro-peso es de: " + "$" + Venteuroapeso + " pesos, y compra de éuro-peso es de: " + "$" + Compeuroapeso + " pesos");
            
        }if(dato == 2){
        System.out.println("El precio actual de venta de éuro-dólar es de: " + "$" + Venteuroadolar + " dólares, y compra de éuro-dólar es de: " + "$" + Compeuroadolar + " dólares");
        
        }
        }while(dato != -1);
  }
  public static void modificarInventario(){
      int selecc, agreg, quit, dato;
      double agregar, quitar;
      do{
      System.out.println("----------------MODIFICAR INVENTARIO-------------------");
      System.out.println("Vas a agregar o quitar dinero?");
      System.out.println("1.Agregar");
      System.out.println("2.Quitar");
      System.out.println("-1.Salir");
      selecc = input.nextInt();
      
      if(selecc == 1){
          do{
      System.out.println("---------------------------------------");
          System.out.println("A que le vas a agregar?");
          System.out.println("1.Pesos");
          System.out.println("2.Dólares");
          System.out.println("3.Éuros");
          System.out.println("-1.Salir");
          agreg = input.nextInt();
          
          if(agreg == 1){
              do{
          System.out.println("---------------------------------------");
              System.out.println("Ingresa la cantidad a agegar");
              agregar = input.nextDouble();
              Pesos = Pesos + agregar;
              System.out.println("Cantidad agregada con éxito!!");
              System.out.println("Desea volver a agregar? 1= si/ 2= no");
              dato = input.nextInt();
              }while(dato != 2);
          }if(agreg == 2){
              do{
          System.out.println("---------------------------------------");
              System.out.println("Ingresa la cantidad a agegar");
              agregar = input.nextDouble();
              Dolares = Dolares + agregar;
              System.out.println("Cantidad agregada con éxito!!");
              System.out.println("Desea volver a agregar? 1= si/ 2= no");
              dato = input.nextInt();
              }while(dato != 2);
          }if(agreg == 3){
          do{
          System.out.println("---------------------------------------");
              System.out.println("Ingresa la cantidad a agegar");
              agregar = input.nextDouble();
              Euros = Euros + agregar;
              System.out.println("Cantidad agregada con éxito!!");
              System.out.println("Desea volver a agregar? 1= si/ 2= no");
              dato = input.nextInt();
              }while(dato != 2);
          }
          }while(agreg != -1);
      }if(selecc == 2){
          do{
      System.out.println("---------------------------------------");
          System.out.println("A que le vas a agregar?");
          System.out.println("1.Pesos");
          System.out.println("2.Dólares");
          System.out.println("3.Éuros");
          System.out.println("-1.Salir");
          quit = input.nextInt();
          
          if(quit == 1){
         do{
          System.out.println("---------------------------------------");
              System.out.println("Ingresa la cantidad a agegar");
              quitar = input.nextDouble();
              Pesos = Pesos - quitar;
              System.out.println("Cantidad agregada con éxito!!");
              System.out.println("Desea volver a agregar? 1= si/ 2= no");
              dato = input.nextInt();
              }while(dato != 2);
          }if(quit == 2){
          do{
          System.out.println("---------------------------------------");
              System.out.println("Ingresa la cantidad a agegar");
              quitar = input.nextDouble();
              Dolares = Dolares - quitar;
              System.out.println("Cantidad agregada con éxito!!");
              System.out.println("Desea volver a agregar? 1= si/ 2= no");
              dato = input.nextInt();
              }while(dato != 2);
          }if(quit == 3){
          do{
          System.out.println("---------------------------------------");
              System.out.println("Ingresa la cantidad a agegar");
              quitar = input.nextDouble();
              Euros = Euros - quitar;
              System.out.println("Cantidad agregada con éxito!!");
              System.out.println("Desea volver a agregar? 1= si/ 2= no");
              dato = input.nextInt();
              }while(dato != 2);
          }
          }while(quit != -1);
      }
      }while(selecc != -1);
  }
}