package mesen.tirsa.ui;

import mesen.tirsa.bl.entities.coleccion.Coleccion;

import java.util.Scanner;

public class Menu {

    //Atributos
    Scanner scanner = new Scanner (System.in);
    int op;
    int opt;

    Coleccion coleccion = new Coleccion();

    //Funcionalidades

    //Elegir figura o cuerpo
    public int seleccionarTipo(){
        do{
            System.out.println("\nDigite el tipo de forma: ");
            System.out.println("1. Figura" + "\n2. Cuerpo");
            op = scanner.nextInt();
            if (op < 1 || op > 2){
                System.out.println("\nDigite una opción valida");
            }
        } while (op < 1 || op > 2);
        return op;
    }

    //Menu para figura
    public int seleccionarTipoFigura(){
        do{
            System.out.println("""
				\n¿Qué figura desea seleccionar?
				1. Círculo
				2. Rombo 
				3. Triángulo
				4. Rectángulo
				5. Cuadrado
				""");
            op = scanner.nextInt();
            if (op < 1 || op > 5){
                System.out.println("\nDigite una opción valida");
            }
        } while (op < 1 || op > 5);
        return op;
    }

    public void listarFigura(int opcion){
        System.out.println("\nPresentando lista de Figura");
        if (opcion == 1){
            System.out.println("-----Lista de Círculos-----");
        }else if (opcion == 2){
            System.out.println("-----Lista de Rombos-----");
        }else if (opcion == 3){
            System.out.println("-----Lista de Triángulos-----");
        }else if (opcion == 4){
            System.out.println("-----Lista de Rectángulos-----");
        }else if (opcion == 5){
            System.out.println("-----Lista de Cuadrados-----");
        }
    }

    //Menu para cuerpo
    public int seleccionarTipoCuerpo(){
        do{
            System.out.println("""
				\n¿Qué cuerpo desea seleccionar?
				1. Cilindro
				2. Esfera 
				3. Tetraedro
				4. Cubo
				""");
            op = scanner.nextInt();
            if (op < 1 || op > 4){
                System.out.println("\nDigite una opción valida");
            }
        } while (op < 1 || op > 4);
        return op;
    }

    public void listarCuerpo(int opcion){
        if (opcion == 1){
            System.out.println("\n-----Lista de Cilindros-----");
        }else if (opcion == 2){
            System.out.println("\n-----Lista de Esferas-----");
        }else if (opcion == 3){
            System.out.println("\n-----Lista de Tetraedros-----");
        }else if (opcion == 4){
            System.out.println("\n-----Lista de Cubos-----");
        }
    }

    //Menu principal, inicio del programa
    public void menuPrincipal(){
        do{
            System.out.println("""
				\n---------------------
				Calculadora de formas
				1. Crear nueva forma
				2. Editar forma
				3. Eliminar forma
				4. Listar formas
				5. Calcular todas las formas
				0. Salir
				---------------------
				""");
            op = scanner.nextInt();
            if (op <0 || op > 5){
                System.out.println("\nDigite una opción valida");
            };
            switch (op){
                case 1:
                    System.out.println("\n-----Crear forma-----");
                    opt = seleccionarTipo();
                    if (opt == 1){
                        opt = seleccionarTipoFigura();
                        coleccion.
                    }else if (opt == 2){
                        opt = seleccionarTipoCuerpo();
                    }break;
                case 2:
                    System.out.println("\n-----Editar forma-----");
                    opt = seleccionarTipo();
                    if (opt == 1){
                        opt = seleccionarTipoFigura();
                        listarFigura(opt);
                        System.out.println("\nDigite el número de ID de la figura que desea editar");
                        op = scanner.nextInt();
                    }else if (opt == 2){
                        opt = seleccionarTipoCuerpo();
                        listarCuerpo(opt);
                        System.out.println("\nDigite el número de ID del cuerpo que desea editar");
                        op = scanner.nextInt();
                    }break;

                case 3:
                    System.out.println("\n-----Eliminar forma-----");
                    opt = seleccionarTipo();
                    if (opt == 1){
                        opt = seleccionarTipoFigura();
                        listarFigura(opt);
                        System.out.println("\nDigite el número de ID de la figura que desea eliminar");
                        op = scanner.nextInt();
                    }else if (opt == 2){
                        opt = seleccionarTipoCuerpo();
                        listarCuerpo(opt);
                        System.out.println("\nDigite el número de ID del cuerpo que desea eliminar");
                        op = scanner.nextInt();
                    }break;

                case 4:
                    System.out.println("\n-----Listar formas-----");
                    System.out.println("""
						\n¿Qué lista desea?
						1. Lista de todas las figuras y cuerpos
						2. Lista de figuras únicamente
						3. Lista de cuerpos únicamente
						4. Lista de figura o cuerpo específico
						""");
                    op = scanner.nextInt();
                    if (op == 1){
                        System.out.println("");
                    }else if (op == 2) {
                        System.out.println("");
                    }else if (op == 3) {
                        System.out.println("");
                    }else if (op == 4) {
                        opt = seleccionarTipo();
                        if (opt == 1) {
                            opt = seleccionarTipoFigura();
                            listarFigura(opt);
                        }else if (opt == 2){
                            opt = seleccionarTipoCuerpo();
                            listarCuerpo(opt);
                        }
                    }break;
                case 5:
                    System.out.println("\n-----Calculos totales de la colección-----");
                    break;
                case 0:
                    System.out.println("\n-----Adiós-----");
                    break;
            }
        } while (op != 0);
    };

}

