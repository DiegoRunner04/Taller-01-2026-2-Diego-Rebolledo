package Package1;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class App{
	//Como dato, en este programa se omiten las comprobaciones de mayusculas en los menus de seleccion de opcon para facilitar al usuario el uso del programa y sea más dinámico.
	public static void main (String[] args) {
		//Diego Rebolledo. RUT 21.718.461-4 CARRERA Ingenieria en computacion e informatica
		
		
		
		Scanner userEntry = new Scanner(System.in); String userInput = null;
		System.out.println("Bienvenido al programa de seguirmiento de procastinación");
		do {// Este es el comprobador de la primera opción para entrar a algún meno o directamente salir del programa de inmediato
			System.out.println("[1] Menú Usuario | [2] Menú Análicis  [S] Salir del programa");
			userInput = userEntry.nextLine();
			
			if (!userInput.equals("1") && !userInput.equals("2") &&  !userInput.equalsIgnoreCase("S")) {
				System.out.println("Entrada Inválida. Intente nuevamente...");
			}
			
			
		}while(!userInput.equals("1") && !userInput.equals("2") && !userInput.equalsIgnoreCase("S"));
		
		if (userInput.equals("s")) {
			System.out.println("Salió con éxito");
			
		}
		
		else if (userInput.equals("1")) {
			System.out.println("Inicio de seción de usuario");
			
			File usuariosArchive = new File("usuarios.txt");Scanner usuariosReader = null; boolean foundedArchive; // bueno como ya normalmente se conoce, el usuariosArchive tiene el arcivo, el Scanner usuariosReader es un lector del Usuarios.txt y el boolean foundedArchive es para verificar la existencia del archivo dentro del algoritmo mas adelante
			do {// este ciclo comprueba que exista el archivo usuarios.txt, si no filtra con volver a intentar o salir del programa.
				try {
					/*En este try es donde se valida la existencia del usuarios.txt, a la vez que se comprueba
					*la existencia del archivo con Scanner, se aprovecha de crear el lector para pasarselo a InicioDeSecion()
					*/
					usuariosReader = new Scanner(usuariosArchive);
					foundedArchive = true;
				}catch(FileNotFoundException e) {
					foundedArchive = false;
					System.out.println("No se encuentra usuarios.txt en el directorio, asegurese de que existe la carpeta.");
				}
				usuariosReader.close(); // se cierra ya que cumplio su funcion de comprobar que ya existe el archivo
				
				if (foundedArchive  == false){
					do {
					System.out.println("[ENTER] Volver a intentar | [S] Salir del programa");
					userInput = userEntry.nextLine();
					
						if (!userInput.equals("") && !userInput.equalsIgnoreCase("S")) {
							System.out.println("Entrada no válida. Intente nuevamente...");
						}
						

					}while(!userInput.equals("") && !userInput.equalsIgnoreCase("S"));	
					if (userInput.equalsIgnoreCase("S")) {
						System.out.println("Salió con éxito"); 
						break;
					}
				}
				
			}while (foundedArchive ==  false);// se sigue con en ciclo en caso de que no exista una opcion, y no se ha decidido salir del programa, si no que sigua buscando usuarios.txt
			//foundedArchive debe ser verdadero en este punto por lo que es ilogico crear un condicional que filtre si ya ha sido filtrado en el do while anteriormente
			String userLoggedIn;
			userLoggedIn = InicioDeSesion(userEntry);
			
			if (!userLoggedIn.equals("")){
				UserMenu(userLoggedIn);
			}
			
			// no se abre un else ya que eso simplemente detiene el programa, al no haber nada que continuar
		}//fin de la opción 1
			
		else if (userInput.equals("2")) {
			AnalicisMenu();
		}
	userEntry.close();
	}//fin del main
	
	public static void UserMenu (String userLoggedIn) {
		
		/*UserMenu() despliega el menu de usuario completo, para poder usar el usuario dentro de los algoritmos
		 * mas adelante se usa como parametro el usuario, es el único parametro ya que no se necesitan otras cosas
		 * mas que el usurio que ya ha iniciado sesión.
		 * 
		 * Dentro de lo que es la logica del subprograma, se despliega un menu el cual esta todo englobado a un do while,
		 * ya que se encarga de repetir cosas tanto sea necesario, esto cuenta con 5 condicionales, las cuales primero
		 * comprueba si el usuario quiere seguir usando el menu o sali con la letra "S", las otras corresponden a cada parte
		 * que deba realizarse, ya sea Registrar actividad, modificar actividad, eliminarla y por último cambiar contraseña.
		 */
		boolean menuReboot = true;
		boolean userMenuContinue = false;
		System.out.println("Bienvenido " + userLoggedIn);
		Scanner userEntry = new Scanner (System.in);


		do {
			userMenuContinue = false;
			menuReboot = true;
	
			String userInput = "";
			
			do {
				//este es un control de error de las opciones que existen en el menú, si es erroneo se volvera a consultar hasta que coincida con las 5 opciones
				System.out.println("[1] Registrar Actividad | [2] Modificar Actividad | [3] Eliminar Actividad | [4] Cambiar Contraseña | [S] Salir del programa ");
				userInput = userEntry.nextLine();
				
				if (!userInput.equals("1") && !userInput.equals("2") && !userInput.equals("3") && !userInput.equals("4") && !userInput.equalsIgnoreCase("S")) {
					System.out.println("Entrada no válida. Intente nuevamente...");
				}
			}while(!userInput.equals("1") && !userInput.equals("2") && !userInput.equals("3") && !userInput.equals("4") && !userInput.equalsIgnoreCase("S"));
			
			
			if (userInput.equalsIgnoreCase("S")) {
				//aquí el usuario no quiere seguir usando el menú, se detiene ejecución
				menuReboot = false;
				System.out.println("Salió con éxito");
				break;
			}
			if (userInput.equals("1")){ // Aqui se registra la actividad, debe registrarse al final del archivo Registro.txt
				//utiliza esta condicional varias partes de control de erroes para evitar mal funcionamiento del programa
				System.out.println("");
				
				String fechaInput = "";
				String horasInput = "";
				String ActividadInput = "";
				FileWriter registroWriter = null;
							
				boolean validFecha = false;
				do {
					//este es un comprobador de formato de fecha, debe escribirse en el orden DD/MM/AAAA, solo se se comprueba que lleve "/";
					System.out.println("Escriba la fecha de su actividad en orden DD/MM/AAAA (Día / Mes / Año");
					fechaInput = userEntry.nextLine();
					String [] fechaParts = fechaInput.split("/");
					
					if (fechaParts.length == 3){
						validFecha = true;
						// si la fecha tiene el formati DD/MM/AAAA simplemente sigue con al ejecucion
					
					}else if (fechaParts.length != 3 ) {
						System.out.println("Formato de fecha Invalido.");

						do {
						System.out.println("[ENTER] Reintentar | [R] Regresar al menu");
						userInput = userEntry.nextLine();
						if (userInput.equals("")) {
							
						} else if (userInput.equalsIgnoreCase("R")) {// esto es para regresar al menu
							userMenuContinue = true;
							break;
							
						} 
						
						if (!userInput.equalsIgnoreCase("s") && !userInput.equals("")) {
							System.out.println("Entrada Invalida. Intente nuevamente...");
						}
						}while(!userInput.equalsIgnoreCase("s") && !userInput.equals(""));
						
					
						
					}
					if (userMenuContinue == true) {
						break;
					}
				}while(validFecha == false);//mientras sea incorrecto el formato, se volvera a consultar
				
				if (userMenuContinue == true) { // esto reinici el menu 
					continue;
				}
				int horasInput1 = -1;
				System.out.println("Aclaracion: No se permiten horas menores o iguales a 0. La razon es porque no existe tiempo negativo, solo avanza en positivo. Ademas no se debe registrar actividad que no ha realizado (0 horas)");
				do {
					// este es un control de error de cuando se ingrese la hora de la actividad en un formato incorrecto. si es correcto solo seguira el programa sin volver a preguntar
					System.out.print("Ingrese la duración de su actividad: "); horasInput = userEntry.nextLine();
					
					try {
						horasInput1 = Integer.parseInt(horasInput);
						if (horasInput1 <= 0) {
							throw new Exception("");
						}
					}catch(Exception e){
						horasInput1 = -1;
						System.out.println("Entrada Invalida. Intente nuevamente...");
						System.out.println("[ENTER] Reintentar | [R] Regresar al menu");
						userInput = userEntry.nextLine();
						if (userInput.equalsIgnoreCase("R")) {
							userMenuContinue = true;
							break;
					
						}
					}
				}while (horasInput1 <= 0 || userInput.equals(""));	
				
				System.out.println("Ingrese la actividad que realizó:");
				String actividadName = userEntry.nextLine();
				if (actividadName.equals("")) {
					actividadName = "[Actividad sin nombre]";//esto es en caso de que no se aplique un nombre a la actividad, en tal caso para evitar problemas con la lectura en otras condicionales se pone [Actividad sin nombre]
				}
				
				if (userMenuContinue == true) { // en caso que el usuario elija regresar al menu, se regresara en este punto
					continue;
				}
				
				try {
					//este es la escritura al final del archivo
					File registroArchive = new File("Registros.txt");//esto es el archivo que esta cargado en la ram
					registroWriter = new FileWriter(registroArchive,true); //este es el inicializador del escritor en Registro.txt, se usa true para  sobre escribir el archivo en blanco, continua con lo que ya existe
					registroWriter.write("\n"+userLoggedIn + ";" + fechaInput + ";" + horasInput1 + ";" + actividadName);//escribe el formato de la linea tal cual esta el archivo
					
				} catch (IOException e) {
					System.out.println("No se puede escribir en de Registro.txt");
				}
				menuReboot = true;
				try {
					registroWriter.close();
				} catch (IOException e) {
					System.out.println("No se ha podido guardar el archivo Registro.txt");
				}
				System.out.println("Actividad agregada con éxito");// este es una confirmacion al usuario de que ha finalizado la operacion con éxito
			}// fin condicional opción 1 UserMenu();
			
			
			else if (userInput.equals("2")) {
				/*Aqui se modifica las actividades, primero se hara una lectura para ir mostrando las opciones que tiene disponibles el usuario
				* acorde a su nombre registrado, y de las opciones que aparezcan solo se modificara 1 que elija, despues de al escribir
				* se usara un algoritmo parecido con la diferencia que en es de mostrar la pantalla, apenas encuentre la actividad que ha seleccionado
				* el usuario, la reemplazara con la que ha ingresado. la decha y hora de la actividad que ingresara estara con control de error, y 
				* el nombre de la actividad no ya que es solo un nombre, en caso que deje la entrada en blanco, se entenderá que ha dejado sin modificar.
				* En el caso de que las 3 entradas de informacion de la actividad esten en blanco, se asuma que no se realizara modificacion y se le notificara
				* al usuario de esto mediante la consola.
				*/
				int printCounter = 0;
				System.out.println("Lista actividades");
				File registrosArchive = new File("Registros.txt"); Scanner registrosReader = null; // es la primera lectura de archivo
				
				
				
				try {
					registrosReader = new Scanner (registrosArchive);
				}catch(Exception e){
					System.out.println("No se ha podido encontrar el archvo Registros.txt");
				}
				String registrosLine = "";
				String [] activityListTemp = new String[300]; //el taller indica que maximo serán 300 actividades
				
				while (registrosReader.hasNextLine()) {
					/*Aquí se hace el lector para imprimir las opciones de edicion de actividad
					 * que corresponde al usuario que ha iniciado sesión. Solo se mostrara aquellas
					 * actividades que corresponda al usuario iniciado, por lo que solo podrá
					 * modificar las actividades que es esté a su nombre
					 */
					registrosLine = registrosReader.nextLine();
					String [] registrosLineParts = registrosLine.split(";");
					String usuarioReaded = registrosLineParts[0];
					String dateReaded = registrosLineParts[1];
					String hourReaded = registrosLineParts[2];
					String activityNameReaded = registrosLineParts[3];
					
					if (usuarioReaded.equals(userLoggedIn)) {
						printCounter++;
						System.out.println( printCounter + ") Usuario: " + usuarioReaded + "- Fecha: " + dateReaded + " - Hora: " + hourReaded + " - Actividad: " + activityNameReaded) ;	// esto es la salida de las opciones directamente para que el usuario pueda elegir
						activityListTemp[printCounter-1] = registrosLine; // esto almacena cada linea de cada actividad leida para poder seleccionar posteriormente lo que decida el usuario
					}
				}
				
				registrosReader.close();
					
					
					// esto es el lector que muestra las opciones al usuario, y modifica la que quiera
				
				
				int optionInput = -1;
				
				System.out.println(""); // este es para que se vea separado la siguiente entrada de dato para que no crear confusion por algomeracion en la consola
				
				boolean nothingToDo = false;// mas adelante se usara este booleano en caso que no hayan actividades registradas
				
				do {
					if (printCounter == 0) {
						System.out.println("No hay actividades registrada. Nada para modificar.");
						nothingToDo = true;
						break;
					}
					
					System.out.println("Seleccione una opcion a modificar del numero 1 - " + printCounter );
					userInput= userEntry.nextLine();
					
			
					try {
						// se intenta convertir a la entrada de la opcion a un entero, si falla vuelve a preguntar
						optionInput = Integer.parseInt(userInput);
						if (optionInput < 0 || optionInput > printCounter) {
							
						}
					} catch(Exception e) {
						System.out.println("Entrada no válida. Intente nuevamente...");
						optionInput = -1;
					}
				
				}while(optionInput <= 0 || optionInput > printCounter);
				if (nothingToDo == true) {
					/*Esta condicional es para que en caso que no hayan registradas actividades del usuario
					 * se salte al siguiente ciclo del condicional enorme que engloba toda la funcion, así asegurando la continuidad
					 * continuidad del programa a pesar que ocurra este caso.
					 */
					continue; 
				}
				
				
				
				menuReboot = true; //este es un parche ya que el menu no reiniciaba
				System.out.println("Modificando la linea actividad (" + optionInput + ")");
				String fechaInput = "";
				String horasInput = "";
				String activityNameInput = "";
				
				boolean validFecha = false;
				do {
					//este es un comprobador de formato de fecha, debe escribirse en el orden DD/MM/AAAA, solo se se comprueba que lleve "/";
					System.out.println("Escriba la fecha de su actividad en orden DD/MM/AAAA (Día / Mes / Año) Deje en blanco para no modificar");
					fechaInput = userEntry.nextLine();
					String [] fechaParts = fechaInput.split("/");
					
					 if (fechaInput.equals("")) {
						System.out.println("Ha dejado la fecha sin modificar.");
						break;
					 
					 }else if (fechaParts.length == 3){
						validFecha = true;
					
					}else if (fechaParts.length != 3 ) {
						System.out.println("Formato de fecha Invalido.");

						do {
						System.out.println("[ENTER] Reintentar | [R] Regresar al menu");
						userInput = userEntry.nextLine();
						if (userInput.equals("")) {
							System.out.println("Salió con éxito");
						} else if (userInput.equalsIgnoreCase("R")) {// esto es directamente para regresar al menú
							menuReboot = true;
							userMenuContinue= true;
							break;
							
						} 
						
					
						
						if (!userInput.equalsIgnoreCase("R") && !userInput.equals("")) {
							System.out.println("Entrada Invalida. Intente nuevamente...");
						}
						}while(!userInput.equalsIgnoreCase("R") && !userInput.equals(""));
						
					}
					 if (userMenuContinue = true){
						 break;						 
					 }
				}while(validFecha == false);
				
				if (userMenuContinue == true){ // aqui el usuario elige regresar al menu
					continue;
				}
				
				int horasInput1 = -1;
				System.out.println("Aclaracion: No se permiten horas menores o iguales a 0. La razon es porque no existe tiempo negativo, solo avanza en positivo. Ademas no se debe registrar actividad que no ha realizado (0 horas)");
				do {
					System.out.println("Ingrese la duración de su actividad. Deje en blanco para no modificar: "); horasInput = userEntry.nextLine();
					if(horasInput.equals("")) {
						System.out.println("Ha dejado la duracion de la actividad sin modificar.");
						break;
					}
					try {
						horasInput1 = Integer.parseInt(horasInput);
						if (horasInput1 <= 0) {
							throw new Exception("");
						}
					}catch(Exception e){
						/* maneja simplemente el caso erroneo, como me exige un try catch, y no puedo hacer un condiconal, los combino en ambos para que el caso 
						*eroneo lance una excepcion, con eso sirve de filtro
						*/
						horasInput1 = -1;
						System.out.println("Entrada Invalida. Intente nuevamente...");
						System.out.println("[ENTER] Reintentar | [R] Regresar al menú");
						userInput = userEntry.nextLine();
						if (userInput.equalsIgnoreCase("R")) {
							userMenuContinue = true;
							break;
					
						}
					}
				}while (horasInput1 <= 0 && userInput.equals(""));	
				
				if (userMenuContinue == true) {
					continue;
				}
				
				System.out.println("Ingrese el nombre de la actividad. Deje en blanco para no modificar:");
				activityNameInput = userEntry.nextLine();
				if (activityNameInput.equals("")) {
					System.out.println("Ha dejado el nombre de la actividad sin modificar");
				}
				
				if (!fechaInput.equals("") && !fechaInput.equals("") && !fechaInput.equals("")) {
					/*este es un filtro, para que en caso que se haya dejado todos los elementos
					 * de la actividad sin modificar simplemente no se ejecute el algoritmo de modiicar actividad
					 * en caso que si haya algo en cualquier parte, en esta condicional se ejecutara el algoritmo para
					 * modificar la actividad
					*/
					
					String activityTemp = activityListTemp[optionInput-1];// cabe aclarar que cada actividad completa se guardó en cada espacio de la lisa activityListTemp y solo se guarda lo que se registro del usuario, se trabaja en eso
					String [] activityTempParts = activityTemp.split(";");
					
					if (fechaInput.equals("")) {
						fechaInput = activityTempParts[1];
					}
					
					if (horasInput.equals("")) {
						horasInput = activityTempParts[2];
					}
					
					else if (activityNameInput.equals("")) {
						activityNameInput = activityTempParts[3];
					}
				
				
				// ahora viene la parte de escribir en el archivo, para ello se usara un Archivo auxiliar
				
				String activityToWrite = userLoggedIn + ";" + fechaInput + ";" + horasInput + ";" + activityNameInput;	
				File registrosArch = new File("Registros.txt");
				File registrosArchTemp = new File("Registros-TMP.txt");

				try {
					registrosArchTemp.createNewFile();
				} catch (IOException e) {
					System.out.println("Error al crear el archivo Registros-TMP.txt");
				}
				FileWriter registrosArchTempWriter = null;
				int counter = 0;
				
				try {
					registrosArchTempWriter = new FileWriter(registrosArchTemp,false);// crear el escritor del archivo temporal
				} catch (IOException e) {
					System.out.println("Error al crear el lector del archivo temporal");
				}
				
				Scanner registrosReader2 = null;
				try {
					registrosReader2 = new Scanner (registrosArch);
				}catch(Exception e){
					System.out.println("No se ha podido encontrar el archvo Registros.txt");
				}
				
				while (registrosReader2.hasNextLine()) {
					
					/*Este algoritmo es el de lectura para crear las opciones a modificar del usuario
					 * pero con la diferencia de que en vez de hacer prints, escribe en un archivo temporal
					 * y justo cuando dentro de las opciones que se van creando coincide con la seleccionada
					 * se descarga la que estaba en el archivo original y se reemplaza con la modificada que ha
					 * sido creadada con los inputs anteriores.
					 * 
					 * Recordatorio**: si se ha dejado los prints en blanco, y ase ha filtrado que no se modificara nada
					 * por lo que este algorimo de modificacion no se ejecutará ya que no tiene sentido modificar por lo mismo que ya estaba
					 * escrito.
					 */
					registrosLine = registrosReader2.nextLine();
					String [] registrosLineParts = registrosLine.split(";");
					String usuarioReaded = registrosLineParts[0];
									
					
					if (usuarioReaded.equals(userLoggedIn)) {
							counter++;					
						if (optionInput == counter) {
							/* esto dice que si la opcion a escribir concide con la leida y guardada dentro de lo que es la lista con
							* las opciones que se van guardando, se descartara la del archivo original y se sobreescribira con la modificacion
							* que se le ha solicitado al usuario anteriormente.
							*/
							try {
								if (!registrosReader2.hasNextLine()) {
									registrosArchTempWriter.write(registrosLine);

								}else {
									registrosArchTempWriter.write(registrosLine + "\n");
								}
							} catch (IOException e) {
								System.out.println("Error al escribir en el archivo temporal");
							}
						}else {
							//este es simplemente si la opcion no coincide con la seleccionada a modificar
							try {
								registrosArchTempWriter.write(registrosLine + "\n");
							} catch (IOException e) {
								System.out.println("Error al escribir en el archivo temporal");
							}
							
						}
					}else {
						// en caso que la linea no coincida con el usuario, de todas maneras debe escribirse en el nuevo archivo
						try {
							registrosArchTempWriter.write(registrosLine + "\n");
						} catch (IOException e) {
							System.out.println("Error al escribir en el archivo temporal");
						}
					}
				}// fin de ciclo while
				registrosReader.close();
				registrosReader2.close();// cierra el segundo lector

				try {
					registrosArchTempWriter.flush();
					registrosArchTempWriter.close();
				} catch (IOException e) {
					System.out.println("Error al guardar el archivo");
				}
				
				registrosArch.delete();// esto elimina el archivo original
				File auxArch = new File("Registros.txt");
				registrosArchTemp.renameTo(auxArch);
				
				System.out.println("Actividad modificada éxito");
			}//condicional del algoritmo que añade al archivo
				else {
					System.out.println("No se ha modificado la actividad. Nada que hacer");
				}
			

			}// fin de la condicional 2
			
			else if (userInput.equals("3")) {
				int printCounter = 0;
				System.out.println("Lista actividades");
				File registrosArchive = new File("Registros.txt"); Scanner registrosReader = null;
				
				
				
				try {
					registrosReader = new Scanner (registrosArchive);
				}catch(Exception e){
					System.out.println("No se ha podido encontrar el archvo Registros.txt");
				}
				String registrosLine = "";
				String [] activityListTemp = new String[300]; //el taller indica que maximo serán 300 actividades
				
				System.out.println("Seleccione una actividad para eliminar: ");
				
				while (registrosReader.hasNextLine()) {
					/*Aquí se hace el lector para imprimir las opciones de edicion de actividad
					 * que corresponde al usuario que ha iniciado sesión. Solo se mostrara aquellas
					 * actividades que corresponda al usuario iniciado, por lo que solo podrá
					 * modificar las actividades que es esté a su nombre				 * 
					 */
					 registrosLine = registrosReader.nextLine();
					String [] registrosLineParts = registrosLine.split(";");
					String usuarioReaded = registrosLineParts[0];
					String dateReaded = registrosLineParts[1];
					String hourReaded = registrosLineParts[2];
					String activityNameReaded = registrosLineParts[3];
					
					if (usuarioReaded.equals(userLoggedIn)) {
						printCounter++;
						System.out.println( printCounter + ") Usuario: " + usuarioReaded + "- Fecha: " + dateReaded + " - Hora: " + hourReaded + " - Actividad: " + activityNameReaded) ;	// esto es la salida de las opciones directamente para que el usuario pueda elegir
						activityListTemp[printCounter-1] = registrosLine; // esto almacena cada linea de cada actividad leida para poder seleccionar posteriormente lo que decida el usuario
					}
				}
				
				registrosReader.close();// cierra el lector del primer archivo
					
				int optionInput = 0;
				boolean nothingToDo = false;// mas adelante se usara este booleano en caso que no hayan actividades registradas
				
				do {
					if (printCounter == 0) {
						System.out.println("No hay actividades registrada. Nada para eliminar.");
						nothingToDo = true;
						break;
					}
					
					System.out.println("Seleccione una opcion a eliminar del numero 1 - " + printCounter );
					userInput= userEntry.nextLine();
					
			
					try {
						// se intenta convertir a la entrada de la opcion a un entero, si falla vuelve a preguntar
						optionInput = Integer.parseInt(userInput);
					} catch(Exception e) {
						System.out.println("Entrada no válida. Intente nuevamente...");
						optionInput = -1;
					}
				
				}while((optionInput <= 0 || optionInput > printCounter) && !userInput.equalsIgnoreCase("S"));
				if (nothingToDo == true) {
					/*Esta condicional es para que en caso que no hayan registradas actividades del usuario
					 * se salte al siguiente ciclo del condicional enorme que engloba toda la funcion, así asegurando la continuidad
					 * continuidad del programa a pesar que ocurra este caso.
					 */
					continue; 
				}
				
				if (!userInput.equalsIgnoreCase("S")) {
					/* Se eliminar la actividad si el decide seguir, si decide Salir [s] 
					 * este ciclo no seguirá evitando que se ejecute el algoritmo innecesariamente 
					 * y sigue con el programa como deberia				*
					*/			
				
				File registrosArch = new File("Registros.txt");
				File registrosArchTemp = new File("Registros-TMP.txt");

				try {
					registrosArchTemp.createNewFile();
				} catch (IOException e) {
					System.out.println("Error al crear el archivo Registros-TMP.txt");
				}
				FileWriter registrosArchTempWriter = null;
				int counter = 0;
				
				try {
					registrosArchTempWriter = new FileWriter(registrosArchTemp,false);// crear el escritor del archivo temporal
				} catch (IOException e) {
					System.out.println("Error al crear el lector del archivo temporal");
				}
				
				Scanner registrosReader2 = null;
				try {
					registrosReader2 = new Scanner (registrosArch);
				}catch(Exception e){
					System.out.println("No se ha podido encontrar el archvo Registros.txt");
				}
				
				while (registrosReader2.hasNextLine()) {
					
					/*Este algoritmo es el de lectura para crear las opciones a eliminar del usuario
					 * pero con la diferencia de que en vez de hacer prints, omite la linea que se decidio eliminar
					 *  y justo cuando dentro de las opciones que se van creando coincide con la seleccionada
					 * se omite la que estaba en el archivo original y sigue imprimiendo las siguientes dando como resultado
					 * la eliminacion de la actividad
					 */
					registrosLine = registrosReader2.nextLine();
					String [] registrosLineParts = registrosLine.split(";");
					String usuarioReaded = registrosLineParts[0];
									
					
					if (usuarioReaded.equals(userLoggedIn)) {
							counter++;					
						if (optionInput == counter) {
							continue; // para saltar la escritura del archivo
						}else {
							//este es simplemente si la opcion no coincide con la seleccionada a modificar
							try {
								if (!registrosReader2.hasNextLine()) {
									registrosArchTempWriter.write(registrosLine);

								}else if (registrosReader2.hasNextLine()) {
									registrosArchTempWriter.write(registrosLine + "\n");
								}
							} catch (IOException e) {
								System.out.println("Error al escribir en el archivo temporal");
							}
							
						}
					}else {
						// en caso que la linea no coincida con el usuario, de todas maneras debe escribirse en el nuevo archivo
						try {
							if (!registrosReader2.hasNextLine()) {
								registrosArchTempWriter.write(registrosLine);

							}else if (registrosReader2.hasNextLine()){
								registrosArchTempWriter.write(registrosLine + "\n");
							}
						} catch (IOException e) {
							System.out.println("Error al escribir en el archivo temporal");
						}
					}
				}// fin de ciclo while
				registrosReader2.close();// cierra el segundo lector

				try {
					registrosArchTempWriter.flush();
					registrosArchTempWriter.close();
				} catch (IOException e) {
					System.out.println("Error al guardar el archivo");
				}
				
				registrosArch.delete();// esto elimina el archivo original
				File auxArch = new File("Registros.txt");
				registrosArchTemp.renameTo(auxArch);
				
				System.out.println("Actividad eliminada éxito");
			}//condicional del algoritmo que añade al archivo
				else {
					System.out.println("No se ha eliminado la actividad. Nada que hacer");
				}
				
			}//fin condicional 3
			
			else if(userInput.equals("4")) {
				int printCounter = 0;
				System.out.println("Cambiar contraseña:");
				File usuariosArchive = new File("Usuarios.txt"); Scanner usuariosReader = null;
				
				
				
				try {
					usuariosReader = new Scanner (usuariosArchive);
				}catch(Exception e){
					System.out.println("No se ha podido encontrar el archvo Registros.txt");
				}
				String [] usuarioListTemp = new String[300]; //el taller indica que maximo serán 300 actividades
				
				while (usuariosReader.hasNextLine()) {
					/*Aquí se hace el lector para imprimir las opciones de edicion de actividad
					 * que corresponde al usuario que ha iniciado sesión. Solo se mostrara aquellas
					 * actividades que corresponda al usuario iniciado, por lo que solo podrá
					 * modificar las actividades que es esté a su nombre				 * 
					 */
					String usuariosLine = usuariosReader.nextLine();
					String [] usuariosLineParts = usuariosLine.split(";");
					String usuarioReaded = usuariosLineParts[0];
					
					if (usuarioReaded.equals(userLoggedIn)) {
						printCounter++;
						usuarioListTemp[printCounter-1] = usuariosLine; // esto almacena cada linea de cada actividad leida para poder seleccionar posteriormente lo que decida el usuario
					}
				}
				
									
				
				int optionInput = printCounter;
				
				System.out.println(""); // este es para que se vea separado la siguiente entrada de dato para que no crear confusion por algomeracion en la consola
			
				
				menuReboot = true; //este es un parche ya que el menu no reiniciaba
				System.out.print("Ingrese su nueva contraseña (deje en blanco para no modificar): ");
				String passwordInput = userEntry.nextLine();
				if (passwordInput.equals("")){
					System.out.println("Ha dejado su contraseña sin modificar");
				}
						
					
				
			
				
				if (!passwordInput.equals("")) {
					/*este es un filtro, para que en caso que se haya dejado la contraseña sin modificar simplemente no se ejecute el algoritmo de modiicar actividad
					 * en caso que si haya algo, en esta condicional se ejecutara el algoritmo para
					 * modificar la contraseña
					*/
					
				
				
				// ahora viene la parte de escribir en el archivo, para ello se usara un Archivo auxiliar
				usuariosReader.close();

				File usuariosArchTemp = new File("Usuarios-TMP.txt");

				try {
					usuariosArchTemp.createNewFile();
				} catch (IOException e) {
					System.out.println("Error al crear el archivo Usuarios-TMP.txt");
				}
				FileWriter usuariosArchTempWriter = null;
				int counter = 0;
				
				try {
					usuariosArchTempWriter = new FileWriter(usuariosArchTemp,false);// crear el escritor del archivo temporal
				} catch (IOException e) {
					System.out.println("Error al crear el lector del archivo temporal");
				}
				
				Scanner usuariosReader2 = null;
				try {
					usuariosReader2 = new Scanner (usuariosArchive);
				}catch(Exception e){
					System.out.println("No se ha podido encontrar el archvo Registros.txt");
				}
				
				while (usuariosReader2.hasNextLine()) {
					
					/*Aqui se procede a modificar el usuario, una vez que el usuario coincida con el iniciado
					 * se va a ir leyendo y copiando el archivo original a Usuarios-TMP.txt, para posteriormente
					 * apenas encuentre la linea donde esta el usuario escrito, reemplace la contraseña.
					 * como el usuario solo esta escrito 1 vez, este condicional solo se ejecutara 1 vez
					 * y con las siguientes lineas si es que hay se va a escribir
					 * para evitar generar una linea vacía, en caso de que no existan mas lineas en el lector, se van a escribir
					 * la ultima linea sin el \n para evitar el salto del inea. 
					 */
					String usuarios2Line = usuariosReader2.nextLine();
					String [] usuarios2LineParts = usuarios2Line.split(";");
					String usuario2Readed = usuarios2LineParts[0];
									
					
					if (usuario2Readed.equals(userLoggedIn)) {
						if (usuariosReader2.hasNextLine()) {
							try {
								usuariosArchTempWriter.write(userLoggedIn + ";" + passwordInput+ "\n");
							}catch(IOException e) {
								System.out.println("Error al escribir en el archivo Usuarios-TMP.txt");
							}
						}else if (!usuariosReader2.hasNextLine()) {
							try {
								usuariosArchTempWriter.write(userLoggedIn + ";" + passwordInput);
							}catch(IOException e) {
								System.out.println("Error al escribir en el archivo Usuarios-TMP.txt");
							}
						}
						
					}else {
						if (usuariosReader2.hasNextLine()) {
							try {
								usuariosArchTempWriter.write(usuarios2Line + "\n");
							}catch(IOException e) {
								System.out.println("Error al escribir en el archivo Usuarios-TMP.txt");
							}
						}else if (!usuariosReader2.hasNextLine()) {
							try {
								usuariosArchTempWriter.write(usuarios2Line);
							}catch(IOException e) {
								System.out.println("Error al escribir en el archivo Usuarios-TMP.txt");
							}
						}
						
					}
					
				}// fin de ciclo while

				usuariosReader2.close();// cierra el segundo lector

				try {
					usuariosArchTempWriter.flush();
					usuariosArchTempWriter.close();
				} catch (IOException e) {
					System.out.println("Error al guardar el archivo");
				}
				
				usuariosArchive.delete();// esto elimina el archivo original
				File auxArch = new File("Usuarios.txt");
				usuariosArchTemp.renameTo(auxArch);
				
				System.out.println("Contraseña cambiada éxito");
			}//condicional del algoritmo que añade al archivo
				else {
					System.out.println("No se ha cambiado la contraseña. Nada que hacer");
				}
	
			}// fin de la condicional 4
			if (userMenuContinue == true) {
				continue;
			}
		}while(menuReboot == true);// para evitar recursividad, esto hace que cada vez que se elija volver el menu, este debera desplejarse de nuevo, en caso que se decida salir simplemente se cierra el programa
		//este while es para que se reinicie el menu admin o no segun sea necesario
		
			
	userEntry.close();	
	}//fin de UserMenu()
	
	public static void AnalicisMenu() {
		
		System.out.println("Analicis menú: ");
		Scanner userEntry = new Scanner(System.in); String userInput = "";
		boolean analicisMenuReboot = true;
		do {
			do {
				System.out.println("[1] Actividad mas realizada | [2] Actividad mas realizada por cada usuario | [3] Usuario con mayor procastinacion | [4] Ver todas las actividades | [S] Salir");
				userInput= userEntry.nextLine();
				if (!userInput.equals("1") && !userInput.equals("2") && !userInput.equals("3") && !userInput.equals("4") && !userInput.equalsIgnoreCase("s")) {
					System.out.println("Entrada inválida. Intente nuevamente...");
				}
			}while (!userInput.equals("1") && !userInput.equals("2") && !userInput.equals("3") && !userInput.equals("4") && !userInput.equalsIgnoreCase("s"));
			
			if (userInput.equalsIgnoreCase("S")) {
				System.out.println("Salió con éxito");
				analicisMenuReboot = false;
				break;
			}
			else if(userInput.equals("1")){
				/*Aqui se ve la actividad mas realizada
				* de la cual se vera primero con un lector de archivo
				* para luego ir contando, como las actividades no deben ser mayor a 300
				* se asume que no habria problema hasta esa cantidad
				* primero se leera el archivo y luego se comparara, con 2 listas paralelas, en caso que se encuentre
				* la actividad más realizada se contara solo esa, sin considerar al usuario, solo el nombre de la actividad
				*/
				
				File archRegistros = new File("Registros.txt"); Scanner registrosReader = null;
				
				try{
					registrosReader = new Scanner(archRegistros);
					
				}catch(IOException e){
					System.out.println("Error al leer Registros.txt");
				}
				String [] activityNameList = new String[300];
				int [] activityDurationAcumulator = new int [300];
				int listLength = activityNameList.length;
				boolean activityExist = false;
				while (registrosReader.hasNextLine()) {
					String registrosLine = registrosReader.nextLine();				
					String [] registrosLineParts = registrosLine.split(";");
					String duration = registrosLineParts[2];
					String activityName = registrosLineParts[3];
					
					for (int i = 0; i < listLength; i++) {
						if (activityNameList[i] != null) {
							if (activityName.equals(activityNameList[i])) {
								activityDurationAcumulator[i] +=  Integer.parseInt(duration);
								break;
							}
						} else {
							activityNameList[i] = activityName;
							activityDurationAcumulator[i] += Integer.parseInt(duration);
							break;
						}
							
					}// fin ciclo for 	
				}
			String nameMostDoneActivity = "";	
			int mostDoneActivityDuration = -1;
			for (int i = 0; i < listLength; i++) {
				if(activityDurationAcumulator[i] > mostDoneActivityDuration) {
					mostDoneActivityDuration = activityDurationAcumulator [i];
					nameMostDoneActivity = activityNameList[i];
				}
				}// fin ciclo for
			System.out.println("La actividad mas realizada es "+ nameMostDoneActivity + " con " + mostDoneActivityDuration+ " horas totales.");
				
			}//fin condicional 1
			else if (userInput.equals("2")) {
			File usuariosArch = new File("Usuarios.txt");Scanner usuariosReader = null;
			try {
				usuariosReader = new Scanner(usuariosArch);
			}catch(Exception e) {
				System.out.println("Error al leer Usuarios.txt");
			}
			
			while(usuariosReader.hasNextLine()) {
				String usuariosLine = usuariosReader.nextLine();
				String [] usuariosLineParts = usuariosLine.split(";");
				String usuarioReaded = usuariosLineParts[0];
				
				
				File archRegistros = new File("Registros.txt"); Scanner registrosReader = null;
				
				try{
					registrosReader = new Scanner(archRegistros);
					
				}catch(IOException e){
					System.out.println("Error al leer Registros.txt");
				}
				String [] activityNameList = new String[300];
				int [] activityDurationAcumulator = new int [300];
				int listLength = activityNameList.length;
				boolean activityExist = false;
				while (registrosReader.hasNextLine()) {
					String registrosLine = registrosReader.nextLine();				
					String [] registrosLineParts = registrosLine.split(";");
					String duration = registrosLineParts[2];
					String activityName = registrosLineParts[3];
					String usuarioReaded2 = registrosLineParts[0];
					
					if (usuarioReaded.equals(usuarioReaded2)) {
						
					}
					for (int i = 0; i < listLength; i++) {
						if (activityNameList[i] != null) {
							if (activityName.equals(activityNameList[i])) {
								activityDurationAcumulator[i] +=  Integer.parseInt(duration);
								break;
							}
						} else {
							activityNameList[i] = activityName;
							activityDurationAcumulator[i] += Integer.parseInt(duration);
							break;
						}
							
					}// fin ciclo for 	
				
			}
			}
			
			
			
			
				
			}//fin condicional 2
			
			else if (userInput.equals("3")) {
				
			}//fin condicional 3
			
			else if (userInput.equals("4")) {
				
			}// fin condicional 4
			
			
		}while(analicisMenuReboot == true);
	}//fin de AnalicisMenu()
	
	public static String InicioDeSesion(Scanner userEntry) {
		/*La funcion esta se encarga de iniciar sesión en lo que es el programa
		/*para poder arrancar lo que es el menú, que está en la función UserMenu()
		 * para cada lectura de archivo e intento, se decide que el Scanner se debe
		 * crear aqui mismo para la ejec
		 */
		File usuariosFileLocal = new File("Usuarios.txt");
	
		Scanner usuariosReaderLocal = null;
		String userLoggedIn = "";
		boolean succesfullLogin = false; String userInput = "";	String idLogin = ""; String passwordLogin = "";
		do {
			try {
				usuariosReaderLocal = new Scanner(usuariosFileLocal);
			} catch (FileNotFoundException e) {
				//hacer nada ya que se cumple la existencia del archivo anteriormente, solo se cumple la exigencia del lenguaje en esta ocación
			}
			System.out.print("Usuario: "); idLogin = userEntry.nextLine();
			System.out.print("Contraseña: "); passwordLogin = userEntry.nextLine(); System.out.println("");
			do {
				String usuariosLine = usuariosReaderLocal.nextLine();
				String [] usuariosLineParts = usuariosLine.split(";"); String idReaded = usuariosLineParts[0]; String passwordReaded = usuariosLineParts[1];
				if (idLogin.equals(idReaded) && passwordLogin.equals(passwordReaded)) { //Comprueba en cada linea que si los datos ingresados son exactamente iguales a los registrados, el inicio de sesión es exitoso. y si no, vuelve a leer
					succesfullLogin  = true;
					System.out.println("Acceso Correcto.");
					userLoggedIn = idLogin;
					break;
				}
			}while (usuariosReaderLocal.hasNextLine());// este es el ciclo como tal, se encarga de  filtrar el inicio de sesion, si no coincide absolutamente ningun par de datos con los registrados, no se inicia sesión
			usuariosReaderLocal.close();  // aqui es la parte donde el inicio de sesión, como es correcto, la funcion termina y se devuelve la id del usuario y cierra el Scanner de usuarios.txt

			
			if (succesfullLogin == false) {//La condicional verifica en caso de que el inicio de sesion sea incorrecto, si se quiere volver a intentar o directamente se finaliza el programa
				System.out.println("El Usuario y/o la contraseña es incorrecta. Intente nuevamente...");
				do {
					System.out.println("[ENTER] Para reintentar | [S] Salir del programa");
					userInput = userEntry.nextLine();
				
					if (userInput.equalsIgnoreCase("S")) {
					System.out.println("Salió con Exito");
					usuariosReaderLocal.close();// como el usuario ha decidido en este punto que quiere salir del programa, se cierra el lector Usuarios
					return "";
				}
				if (!userInput.equals("s") && !userInput.equals("")) {
					System.out.println("Entrada Invalida. Intente nuevamente...");

				}
				
				
				}while(!userInput.equals("s") && !userInput.equals(""));
			}
			

		}while(succesfullLogin == false && userInput.equals(""));// esto se encarga de que el inicio de sesión continue en caso de que sea erroneo y vuelva a preguntar los datos, si el usuario decide no realizar más intentos, con la tecla [s] de salir puede salir del programa
		usuariosReaderLocal.close();  // aqui es la parte donde el inicio de sesión, como es correcto, la funcion termina y se devuelve la id del usuario y cierra el Scanner de usuarios.txt
		return userLoggedIn;
		
		

	}
	
	
}//fin de la clase
