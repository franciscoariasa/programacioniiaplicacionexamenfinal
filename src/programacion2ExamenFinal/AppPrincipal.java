/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal;

import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.prefs.Preferences;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import programacion2ExamenFinal.clasesDeModelo.Administrador;
import programacion2ExamenFinal.clasesDeModelo.HorarioDeTrabajo;
import programacion2ExamenFinal.clasesDeModelo.ListaDeEnvolturaDeHorariosDeTrabajo;
import programacion2ExamenFinal.clasesDeModelo.ListaDeEnvolturaDeMedicos;
import programacion2ExamenFinal.clasesDeModelo.ListaDeEnvolturaDePacientes;
import programacion2ExamenFinal.clasesDeModelo.ListaDeEnvolturaDeTurnos;
import programacion2ExamenFinal.clasesDeModelo.Medico;
import programacion2ExamenFinal.clasesDeModelo.Paciente;
import programacion2ExamenFinal.clasesDeModelo.Persona;
import programacion2ExamenFinal.clasesDeModelo.Turno;
import programacion2ExamenFinal.clasesDeModelo.Usuario;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeHorariosDeTrabajo;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeMedicos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDePacientes;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeTurnos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeUsuarios;
import programacion2ExamenFinal.vistas.ControladorDeBajaDeUsuario;
import programacion2ExamenFinal.vistas.ControladorDeCancelacionYModificacionDeTurnosComoMedico;
import programacion2ExamenFinal.vistas.ControladorDeConsultaDeHorariosComoMedico;
import programacion2ExamenFinal.vistas.ControladorDeConsultaDeMedicosComoMedico;
import programacion2ExamenFinal.vistas.ControladorDeConsultaDePacientesComoMedico;
import programacion2ExamenFinal.vistas.ControladorDeConsultaDeTurnosComoMedico;
import programacion2ExamenFinal.vistas.ControladorDeEdicionDeDialogoDeHorarios;
import programacion2ExamenFinal.vistas.ControladorDeEdicionDeDialogoDeTurnoComoMedico;
import programacion2ExamenFinal.vistas.ControladorDeEdicionDeDialogoMedico;
import programacion2ExamenFinal.vistas.ControladorDeEdicionDeDialogoPaciente;
import programacion2ExamenFinal.vistas.ControladorDeEdicionDeDialogoTurno;
import programacion2ExamenFinal.vistas.ControladorDeEstadisticasDeTurnos;
import programacion2ExamenFinal.vistas.ControladorDeLogin;
import programacion2ExamenFinal.vistas.ControladorDeMenuDeAdministrador;
import programacion2ExamenFinal.vistas.ControladorDeMenuDeMedico;
import programacion2ExamenFinal.vistas.ControladorDePlantillaDeCancelacionYModificacionDeTurnoComoMedico;
import programacion2ExamenFinal.vistas.ControladorDePlantillaDeHorariosDeTrabajo;
import programacion2ExamenFinal.vistas.ControladorDePlantillaDeMedicos;
import programacion2ExamenFinal.vistas.ControladorDePlantillaDePacientes;
import programacion2ExamenFinal.vistas.ControladorDePlantillaDeTurnos;
import programacion2ExamenFinal.vistas.ControladorDeRecuperacionDeContrasenia;
import programacion2ExamenFinal.vistas.ControladorDeRegistro;
import programacion2ExamenFinal.vistas.ControladorDeReporteDeTurnos;
import programacion2ExamenFinal.vistas.ControladorDeVistasAbmDeMedicos;
import programacion2ExamenFinal.vistas.ControladorDeVistasAbmHorarios;
import programacion2ExamenFinal.vistas.ControladorDeVistasAbmPacientes;
import programacion2ExamenFinal.vistas.ControladorDeVistasAbmTurnos;
import programacion2ExamenFinal.vistas.ControladorDeVistasHorariosConsultaComoAdministrador;
import programacion2ExamenFinal.vistas.ControladorDeVistasMedicosConsultaComoAdministrador;
import programacion2ExamenFinal.vistas.ControladorDeVistasPacientesConsultaComoAdministrador;
import programacion2ExamenFinal.vistas.ControladorDeVistasTurnosConsultaComoAdministrador;
import programacion2ExamenFinal.vistas.ControladorNuevoDialogoHorarios;
import programacion2ExamenFinal.vistas.ControladorNuevoDialogoMedico;
import programacion2ExamenFinal.vistas.ControladorNuevoDialogoPaciente;
import programacion2ExamenFinal.vistas.ControladorNuevoDialogoTurno;

/**
 *
 * @author F
 */
public class AppPrincipal extends Application {
    
    //Escenario
    
    private Stage escenaPrincipal;
    
    //plantilla corroborar permisos
    private BorderPane plantillaVerificacionPermisos;
    
    //plantilla abmMedico
    private BorderPane plantillaAbmMedico;
    
    //plantilla abmHorarios
    
    private BorderPane plantillaAbmHorarios;
    
    //plantilla abmPacientes
    private BorderPane plantillaAbmPacientes;
    
    //plantilla abmTurnos
    private BorderPane plantillaAbmTurnos;
    
    private BorderPane plantillaDeCancelarYModificarTurnosComoMedico;
    
    
    
    //Listas observables
    
    private ObservableList<ControladorDeBaseDeDatos>controladores = FXCollections.observableArrayList();
    
    private ObservableList<Usuario> datosDeUsuarios = FXCollections.observableArrayList();
    
    private ObservableList<Medico> datosDeMedicos = FXCollections.observableArrayList();
    
  //  private ObservableList<IFormasDeTrabajarYPresentarse> iFormasDeTrabajarYPresentarse = FXCollections.observableArrayList();
    
    private ObservableList<HorarioDeTrabajo>datosDeHorarios = FXCollections.observableArrayList();
    
    private ObservableList<Paciente>datosDePacientes = FXCollections.observableArrayList();
    
    private ObservableList<Turno>datosDeTurnos = FXCollections.observableArrayList();
    
    private ObservableList<Persona>personas = FXCollections.observableArrayList();
    
    
    //objetos controladores
    
    ControladorDeUsuarios controladorDeUsuarios = new ControladorDeUsuarios(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
    
    ControladorDeMedicos controladorDeMedicos = new ControladorDeMedicos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
    
    ControladorDeHorariosDeTrabajo controladorDeHorariosDeTrabajo = new ControladorDeHorariosDeTrabajo(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
    
    ControladorDePacientes controladorDePacientes = new ControladorDePacientes(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
    
    ControladorDeTurnos controladorDeTurnos = new ControladorDeTurnos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
    
    
    @Override
    public void start(Stage escenaPrincipal) {
    
        this.escenaPrincipal = escenaPrincipal;
        
      //  escenaPrincipal.initStyle(StageStyle.UNDECORATED);
       
       // setDePruebas();
        inicio();
        
    }
    //Constructor por defecto
    public AppPrincipal(){
        controladores.add(new ControladorDeUsuarios(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS()));
        controladores.add(new ControladorDeMedicos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS()));
        controladores.add(new ControladorDeHorariosDeTrabajo(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS()));
        controladores.add(new ControladorDePacientes(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS()));
        controladores.add(new ControladorDeTurnos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS()));

        
     personas.add(new Usuario());
     personas.add(new Administrador());
     personas.add(new Medico());
     personas.add(new Paciente());
     
        
        
        datosDeUsuarios = controladorDeUsuarios.buscarTodos();
        
        datosDeMedicos = controladorDeMedicos.buscarTodos();

      datosDeHorarios = controladorDeHorariosDeTrabajo.buscarTodos();
        
        datosDePacientes = controladorDePacientes.buscarTodos();
        
        datosDeTurnos = controladorDeTurnos.buscarTodos();
    }
    //refrescar usuarios
    
    @FXML
    
    public void refrescarUsuarios(){
        
        datosDeUsuarios.clear();
        
        ObservableList<Usuario>usuarios = controladorDeUsuarios.buscarTodos();
        
        datosDeUsuarios.setAll(usuarios);
        
    }
    //refrescar medicos 
    
    @FXML
    public void refrescarMedicos(){
        datosDeMedicos.clear();
        
        ObservableList<Medico> medicos = controladorDeMedicos.buscarTodos();
        
        datosDeMedicos.setAll(medicos);
    }
 // refrescar horarios
    @FXML
    public void refrescarHorarios(){
        datosDeHorarios.clear();
        
        ObservableList<HorarioDeTrabajo> horarios = controladorDeHorariosDeTrabajo.buscarTodos();
        
        datosDeHorarios.setAll(horarios);
    } 
   //refrescar pacientes
    
    @FXML
    public void refrescarPacientes(){
        datosDePacientes.clear();
    
        ObservableList<Paciente> pacientes = controladorDePacientes.buscarTodos();
        
        datosDePacientes.setAll(pacientes);
    }
  //refrescar turnos
    
    @FXML
    public void refrescarTurnos(){
        datosDeTurnos.clear();
        
        ObservableList<Turno> turnos = controladorDeTurnos.buscarTodos();
        
        datosDeTurnos.setAll(turnos);
    }
 
    //Getter controladores
    public ObservableList<ControladorDeBaseDeDatos> getControladores(){
        return controladores;
    }
   /* //Getter fornasDeTrabajarYPresentarse
    public ObservableList<IFormasDeTrabajarYPresentarse> getFormasDeTrabajarYPresentarse(){
        return iFormasDeTrabajarYPresentarse;
    }
*/
    //Getter personas
    public ObservableList<Persona> getPersonas(){
        return personas;
    }
    
    //Getter usuario
    
    public ObservableList<Usuario> getDatosDeUsuarios(){
        return datosDeUsuarios;
    }
    //Getter medico
    public ObservableList<Medico> getDatosDeMedicos(){
        return datosDeMedicos;
    }
    //Getter horarios
    public ObservableList<HorarioDeTrabajo> getDatosDeHorariosDeTrabajo(){
        return datosDeHorarios;
    }
    //Getter paciente
    public ObservableList<Paciente> getDatosDePacientes(){
        return datosDePacientes;
    }
    //Getter turno
    public ObservableList<Turno> getDatosDeTurnos(){
        return datosDeTurnos;
    }
    
    
    
    //set de pruebas, es para ver si se pudieron crear y borrar las tablas.
    public void setDePruebas(){
        
        for(ControladorDeBaseDeDatos cbd:this.controladores){
            if(cbd.borrarTabla()){
                Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
                
                alerta.setContentText("Se borra la tabla correspondiente antes de iniciar");
                
                alerta.showAndWait();
              
            }
        }
        for(ControladorDeBaseDeDatos cb:this.controladores){
            if(cb.crearTabla()){
                Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
                
                alerta.setTitle("Exitoso");
                alerta.setContentText("la tabla se creo bien");
                
                alerta.showAndWait();
               
            }
            else{
                Alert alerta = new Alert(Alert.AlertType.ERROR);
                
                alerta.setTitle("error");
                alerta.setContentText("no se pudo crear la tabla");
                
                alerta.showAndWait();
               
            }
        }
        
    }
    //Login
    public void inicio(){
       
        try {
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/Login.fxml"));
            Parent plantilla = (Parent) cargador.load();
            Scene escena = new Scene(plantilla);
            escenaPrincipal.setScene(escena);
            ControladorDeLogin controladorLogin = cargador.getController();
            controladorLogin.setApp(this);
            escenaPrincipal.show();
        } catch (IOException ex) {
            Logger.getLogger(AppPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //Registro de usuario
    
    public boolean mostrarNuevoDialogoUsuario(Usuario usuario){
        
         try {
        // Load the fxml file and create a new stage for the popup dialog.
        FXMLLoader cargador = new FXMLLoader();
        cargador.setLocation(AppPrincipal.class.getResource("vistas/Registro.fxml"));
        AnchorPane pagina = (AnchorPane) cargador.load();

        // Create the dialog Stage.
        Stage dialogoDeEscenario = new Stage();
         
        dialogoDeEscenario.initModality(Modality.WINDOW_MODAL);
        dialogoDeEscenario.initStyle(StageStyle.UNDECORATED);
        dialogoDeEscenario.centerOnScreen();
        dialogoDeEscenario.initOwner(escenaPrincipal);
        Scene escena = new Scene(pagina,600,450);
        //new Scene(anchorPane,ancho,largo);
        dialogoDeEscenario.setScene(escena);

        // Set the person into the controller.
        ControladorDeRegistro controladorRegistro = cargador.getController();
        controladorRegistro.setEscenario(dialogoDeEscenario);
        controladorRegistro.setUsuario(usuario);

        // Show the dialog and wait until the user closes it
        dialogoDeEscenario.showAndWait();

        return controladorRegistro.estaClickeado();
    } catch (IOException e) {
        e.printStackTrace();
        return false;
    }

    }
    //modificacion de contraseña
    
    public boolean mostrarEdicionDialogoUsuario(Usuario usuario){
        
         try {
        // Load the fxml file and create a new stage for the popup dialog.
        FXMLLoader cargador = new FXMLLoader();
        cargador.setLocation(AppPrincipal.class.getResource("vistas/OlvidoPassword.fxml"));
        AnchorPane pagina = (AnchorPane) cargador.load();

        // Create the dialog Stage.
        Stage dialogoDeEscenario = new Stage();
         
        dialogoDeEscenario.initModality(Modality.WINDOW_MODAL);
        dialogoDeEscenario.initStyle(StageStyle.UNDECORATED);
        dialogoDeEscenario.centerOnScreen();
        dialogoDeEscenario.initOwner(escenaPrincipal);
        Scene escena = new Scene(pagina,600,450);
        //new Scene(anchorPane,ancho,largo);
        dialogoDeEscenario.setScene(escena);

        // Set the person into the controller.
        ControladorDeRecuperacionDeContrasenia controladorRecuperacion = cargador.getController();
        controladorRecuperacion.setEscenario(dialogoDeEscenario);
        controladorRecuperacion.setUsuario(usuario);

        // Show the dialog and wait until the user closes it
        dialogoDeEscenario.showAndWait();

        return controladorRecuperacion.estaClickeado();
    } catch (IOException e) {
        e.printStackTrace();
        return false;
    }

    }
    public boolean mostrarBajaDialogoUsuario(Usuario usuario){
        
         try {
        // Load the fxml file and create a new stage for the popup dialog.
        FXMLLoader cargador = new FXMLLoader();
        cargador.setLocation(AppPrincipal.class.getResource("vistas/DarseDeBaja.fxml"));
        AnchorPane pagina = (AnchorPane) cargador.load();

        // Create the dialog Stage.
        Stage dialogoDeEscenario = new Stage();
         
        dialogoDeEscenario.initModality(Modality.WINDOW_MODAL);
        dialogoDeEscenario.initStyle(StageStyle.UNDECORATED);
        dialogoDeEscenario.centerOnScreen();
        dialogoDeEscenario.initOwner(escenaPrincipal);
        Scene escena = new Scene(pagina,600,450);
        //new Scene(anchorPane,ancho,largo);
        dialogoDeEscenario.setScene(escena);

        // Set the person into the controller.
        ControladorDeBajaDeUsuario controladorBaja = cargador.getController();
        controladorBaja.setEscenario(dialogoDeEscenario);
        controladorBaja.setUsuario(usuario);

        // Show the dialog and wait until the user closes it
        dialogoDeEscenario.showAndWait();

        return controladorBaja.estaClickeado();
    } catch (IOException e) {
        e.printStackTrace();
        return false;
    }

    }
  

        
    //Menu Administrador
    
    public void menuDeAdministrador(){
         
        try {
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/MenuAdministrador.fxml"));
            AnchorPane vistaDeMenuAdministrador = (AnchorPane) cargador.load();
            
             
            Scene escena = new Scene(vistaDeMenuAdministrador);
            escenaPrincipal.setScene(escena);
            ControladorDeMenuDeAdministrador controladorMenuAdministrador = cargador.getController();
            controladorMenuAdministrador.setAplicacion(this);
            escenaPrincipal.show();
            
        } catch (IOException ex) {
            Logger.getLogger(AppPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    //inicializar plantillaAbmMedico
    public void inicializarPlantillaAbmMedico() {
        try {
            // Load root layout from fxml file.
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/PlantillaMedicos.fxml"));
            plantillaAbmMedico = (BorderPane) cargador.load();
            
            // Show the scene containing the root layout.
            Scene escena = new Scene(plantillaAbmMedico);
            escenaPrincipal.setScene(escena);
            
            // Give the controller access to the main app.
            ControladorDePlantillaDeMedicos controladorDePlantillaDeMedicos = cargador.getController();
            controladorDePlantillaDeMedicos.setAplicacion(this);
            
            
            escenaPrincipal.show();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
               
        // Try to load last opened person file.
        File archivo = getRutaDeArchivoDeMedico();
        if (archivo != null) {
        cargarDatosMedicoDesdeArchivo(archivo);
       }
    
    
    }
    //mostrar vista medicos
    
     public void mostrarVistaMedicos() {
        try {
            // Load person overview.
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/VistaDeMedicos.fxml"));
            AnchorPane vistaMedicos = (AnchorPane) cargador.load();
            
            // Set person overview into the center of root layout.
              plantillaAbmMedico.setCenter(vistaMedicos);
              
           ControladorDeVistasAbmDeMedicos controladorDeVistasAbmDeMedicos = cargador.getController();
          controladorDeVistasAbmDeMedicos.setApp(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
     //XML abm medico
     
     public File getRutaDeArchivoDeMedico() {
    Preferences preferencias = Preferences.userNodeForPackage(AppPrincipal.class);
    String rutaDeArchivo = preferencias.get("rutaDestino", null);
    if (rutaDeArchivo != null) {
        return new File(rutaDeArchivo);
    } else {
        return null;
    }
    
}
     public void setRutaDeArchivoDeMedico(File archivo) {
    Preferences preferencias = Preferences.userNodeForPackage(AppPrincipal.class);
    if (archivo != null) {
        preferencias.put("rutaDestino", archivo.getPath());

        // Update the stage title.
        escenaPrincipal.setTitle("Clinica Médica - " + archivo.getName());
    } else {
        preferencias.remove("rutaDestino");

        // Update the stage title.
        escenaPrincipal.setTitle("");
    }
}
     public void cargarDatosMedicoDesdeArchivo(File archivo) {
    try {
        JAXBContext contexto = JAXBContext
                .newInstance(ListaDeEnvolturaDeMedicos.class);
        Unmarshaller um = contexto.createUnmarshaller();

        // Reading XML from the file and unmarshalling.
        ListaDeEnvolturaDeMedicos envolturaDeMedicos = (ListaDeEnvolturaDeMedicos) um.unmarshal(archivo);
       

        datosDeMedicos.clear();
        datosDeMedicos.addAll(envolturaDeMedicos.getMedicos());

        // Save the file path to the registry.
        setRutaDeArchivoDeMedico(archivo);

    } catch (Exception e) { // catches ANY exception
        
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        
       alerta.setTitle("error!");
       alerta.setHeaderText("no se puede cargar información del archivo " + archivo.getPath());
       alerta.initStyle(StageStyle.UNDECORATED);
       alerta.showAndWait();
       
       
    }
}
     public void guardarDatosMedicoEnArchivo(File archivo) {
    try {
        JAXBContext contexto = JAXBContext
                .newInstance(ListaDeEnvolturaDeMedicos.class);
      Marshaller m = contexto.createMarshaller();
    
        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
//m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        // Wrapping our person data.
        ListaDeEnvolturaDeMedicos envolturaDeMedicos = new ListaDeEnvolturaDeMedicos();
        envolturaDeMedicos.setMedicos(datosDeMedicos);

        // Marshalling and saving XML to the file.
       m.marshal(envolturaDeMedicos, archivo);

        // Save the file path to the registry.
        setRutaDeArchivoDeMedico(archivo);
        
        
    } catch (Exception e) { // catches ANY exception
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        
        alerta.setTitle("error");
        alerta.setHeaderText("no se pudo guardar la información en el archivo: \n" + archivo.getPath());
        alerta.initStyle(StageStyle.UNDECORATED);
        alerta.showAndWait();
    }
    }      

     
    //dialogos abm medico
     //Dialogo alta medico
     public boolean mostrarNuevoDialogoDeMedico(Medico medico) {
    try {
        // Load the fxml file and create a new stage for the popup dialog.
        FXMLLoader cargador = new FXMLLoader();
        cargador.setLocation(AppPrincipal.class.getResource("vistas/AltaMedico.fxml"));
        AnchorPane pagina = (AnchorPane) cargador.load();

        // Create the dialog Stage.
        Stage dialogoDeEscenario = new Stage();
        dialogoDeEscenario.setTitle("Ingresar médico");
        dialogoDeEscenario.initModality(Modality.WINDOW_MODAL);
        dialogoDeEscenario.initStyle(StageStyle.UNDECORATED);
        dialogoDeEscenario.initOwner(escenaPrincipal);
        Scene escena = new Scene(pagina);
        dialogoDeEscenario.setScene(escena);

        // Set the person into the controller.
        ControladorNuevoDialogoMedico controladorNuevoDialogoMedico = cargador.getController();
        controladorNuevoDialogoMedico.setEscenarioDeDialogo(dialogoDeEscenario);
        controladorNuevoDialogoMedico.setMedico(medico);

        // Show the dialog and wait until the user closes it
        dialogoDeEscenario.showAndWait();

        return controladorNuevoDialogoMedico.estaClickeado();
    } catch (IOException e) {
        e.printStackTrace();
        return false;
    }
}
    //Dialogo modificacion medico
    
       public boolean mostrarDialogoDeEdicionDeMedico(Medico medico) {
    try {
        // Load the fxml file and create a new stage for the popup dialog.
        FXMLLoader cargador = new FXMLLoader();
        cargador.setLocation(AppPrincipal.class.getResource("vistas/ModificacionMedico.fxml"));
        AnchorPane pagina = (AnchorPane) cargador.load();

        // Create the dialog Stage.
        Stage dialogoDeEscenario = new Stage();
        dialogoDeEscenario.setTitle("Modificar información de médico");
        dialogoDeEscenario.initModality(Modality.WINDOW_MODAL);
        dialogoDeEscenario.initStyle(StageStyle.UNDECORATED);
        dialogoDeEscenario.initOwner(escenaPrincipal);
        Scene escena = new Scene(pagina);
        dialogoDeEscenario.setScene(escena);

        // Set the person into the controller.
        ControladorDeEdicionDeDialogoMedico controladorEdicionDialogoMedico = cargador.getController();
        controladorEdicionDialogoMedico.setEscenarioDeDialogo(dialogoDeEscenario);
        controladorEdicionDialogoMedico.setMedico(medico);

        // Show the dialog and wait until the user closes it
        dialogoDeEscenario.showAndWait();

        return controladorEdicionDialogoMedico.estaClickeado();
    } catch (IOException e) {
        e.printStackTrace();
        return false;
    }
    
    
       }
 
        //inicializar plantillaAbmHorarios
    public void inicializarPlantillaAbmHorarios() {
        try {
            // Load root layout from fxml file.
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/PlantillaHorariosDeTrabajo.fxml"));
            plantillaAbmHorarios = (BorderPane) cargador.load();
            
            // Show the scene containing the root layout.
            Scene escena = new Scene(plantillaAbmHorarios);
            escenaPrincipal.setScene(escena);

            ControladorDePlantillaDeHorariosDeTrabajo controladorDePlantillaDeHorarios = cargador.getController();
            
            controladorDePlantillaDeHorarios.setAplicacion(this);
            
            
            escenaPrincipal.show();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
               
        // Try to load last opened person file.
        File archivo = getRutaDeArchivoDeHorarios();
        if (archivo != null) {
        cargarDatosHorariosDesdeArchivo(archivo);
       }
    
    
    }
    //mostrar vista medicos
    
     public void mostrarVistaHorarios(ObservableList<HorarioDeTrabajo> horarios, int matricula) {
       
         try {
            // Load person overview.
           
    
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/VistaDeHorariosDeTrabajo.fxml"));
            AnchorPane vistaHorarios= (AnchorPane) cargador.load();
            
            // Set person overview into the center of root layout.
              plantillaAbmHorarios.setCenter(vistaHorarios);
              
           ControladorDeVistasAbmHorarios controladorDeVistasAbmHorarios = cargador.getController();
           controladorDeVistasAbmHorarios.setApp(this);
           controladorDeVistasAbmHorarios.mostrarHorariosPorMedico(horarios);
           controladorDeVistasAbmHorarios.mostrarMatricula(matricula);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
        //XML abm medico
     
     public File getRutaDeArchivoDeHorarios() {
    Preferences preferencias = Preferences.userNodeForPackage(AppPrincipal.class);
    String rutaDeArchivo = preferencias.get("rutaDestino", null);
    if (rutaDeArchivo != null) {
        return new File(rutaDeArchivo);
    } else {
        return null;
    }
    
}
     public void setRutaDeArchivoDeHorarios(File archivo) {
    Preferences preferencias = Preferences.userNodeForPackage(AppPrincipal.class);
    if (archivo != null) {
        preferencias.put("rutaDestino", archivo.getPath());

        // Update the stage title.
        escenaPrincipal.setTitle("Clinica Médica - " + archivo.getName());
    } else {
        preferencias.remove("rutaDestino");

        // Update the stage title.
        escenaPrincipal.setTitle("");
    }
}
     public void cargarDatosHorariosDesdeArchivo(File archivo) {
    try {
        JAXBContext contexto = JAXBContext
                .newInstance(ListaDeEnvolturaDeHorariosDeTrabajo.class);
        Unmarshaller um = contexto.createUnmarshaller();

        // Reading XML from the file and unmarshalling.
        ListaDeEnvolturaDeHorariosDeTrabajo envolturaDeHorariosDeTrabajo = (ListaDeEnvolturaDeHorariosDeTrabajo) um.unmarshal(archivo);
       

        datosDeHorarios.clear();
        datosDeHorarios.addAll(envolturaDeHorariosDeTrabajo.getHorariosDeTrabajo());

        // Save the file path to the registry.
        setRutaDeArchivoDeHorarios(archivo);

    } catch (Exception e) { // catches ANY exception
        
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        
       alerta.setTitle("error!");
       alerta.setHeaderText("no se puede cargar información del archivo " + archivo.getPath());
       alerta.initStyle(StageStyle.UNDECORATED);
       alerta.showAndWait();
       
       
    }
}
     public void guardarDatosHorariosEnArchivo(File archivo) {
    try {
        JAXBContext contexto = JAXBContext
                .newInstance(ListaDeEnvolturaDeHorariosDeTrabajo.class);
      Marshaller m = contexto.createMarshaller();
    
        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
//m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        // Wrapping our person data.
        ListaDeEnvolturaDeHorariosDeTrabajo envolturaDeHorarios = new ListaDeEnvolturaDeHorariosDeTrabajo();
        envolturaDeHorarios.setHorariosDeTrabajo(datosDeHorarios);

        // Marshalling and saving XML to the file.
       m.marshal(envolturaDeHorarios, archivo);

        // Save the file path to the registry.
        setRutaDeArchivoDeHorarios(archivo);
        
        
    } catch (Exception e) { // catches ANY exception
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        
        alerta.setTitle("error");
        alerta.setHeaderText("no se pudo guardar la información en el archivo: \n" + archivo.getPath());
        alerta.initStyle(StageStyle.UNDECORATED);
        alerta.showAndWait();
    }
    }      
    
       //dialogos abm medico
     //Dialogo alta medico
     public boolean mostrarNuevoDialogoDeHorarios() {
    try {
        // Load the fxml file and create a new stage for the popup dialog.
        FXMLLoader cargador = new FXMLLoader();
        cargador.setLocation(AppPrincipal.class.getResource("vistas/AltaHorarios.fxml"));
        AnchorPane pagina = (AnchorPane) cargador.load();

        // Create the dialog Stage.
        Stage dialogoDeEscenario = new Stage();
        dialogoDeEscenario.setTitle("Asignar horario");
        dialogoDeEscenario.initModality(Modality.WINDOW_MODAL);
        dialogoDeEscenario.initStyle(StageStyle.UNDECORATED);
        dialogoDeEscenario.initOwner(escenaPrincipal);
        Scene escena = new Scene(pagina);
        dialogoDeEscenario.setScene(escena);

        // Set the person into the controller.
        
        ControladorNuevoDialogoHorarios controladorNuevoDialogoHorarios = cargador.getController();
        controladorNuevoDialogoHorarios.setEscenarioDeDialogo(dialogoDeEscenario);

        // Show the dialog and wait until the user closes it
        dialogoDeEscenario.showAndWait();

        return controladorNuevoDialogoHorarios.estaClickeado();
    } catch (IOException e) {
        e.printStackTrace();
        return false;
    }
}
    //Dialogo modificacion horario
    
       public boolean mostrarDialogoDeEdicionHorarios(HorarioDeTrabajo horario) {
    try {
        // Load the fxml file and create a new stage for the popup dialog.
        FXMLLoader cargador = new FXMLLoader();
        cargador.setLocation(AppPrincipal.class.getResource("vistas/ModificacionHorarios.fxml"));
        AnchorPane pagina = (AnchorPane) cargador.load();

        // Create the dialog Stage.
        Stage dialogoDeEscenario = new Stage();
        dialogoDeEscenario.setTitle("Modificar Horario");
        dialogoDeEscenario.initModality(Modality.WINDOW_MODAL);
        dialogoDeEscenario.initStyle(StageStyle.UNDECORATED);
        dialogoDeEscenario.initOwner(escenaPrincipal);
        Scene escena = new Scene(pagina);
        dialogoDeEscenario.setScene(escena);

        // Set the person into the controller.
        ControladorDeEdicionDeDialogoDeHorarios controladorEdicionDialogoDeHorarios = cargador.getController();
        controladorEdicionDialogoDeHorarios.setEscenarioDeDialogo(dialogoDeEscenario);
        controladorEdicionDialogoDeHorarios.setHorarios(horario);
        // Show the dialog and wait until the user closes it
        dialogoDeEscenario.showAndWait();

        return controladorEdicionDialogoDeHorarios.estaClickeado();
    } catch (IOException e) {
        e.printStackTrace();
        return false;
    }
    
    
       }
 
  //pacientes
       
        //inicializar plantillaAbmPaciente
    public void inicializarPlantillaAbmPaciente() {
        try {
            // Load root layout from fxml file.
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/PlantillaPacientes.fxml"));
            plantillaAbmPacientes = (BorderPane) cargador.load();
            
            // Show the scene containing the root layout.
            Scene escena = new Scene(plantillaAbmPacientes);
            escenaPrincipal.setScene(escena);
            
            // Give the controller access to the main app.
            ControladorDePlantillaDePacientes controladorDePlantillaDePacientes = cargador.getController();
            controladorDePlantillaDePacientes.setAplicacion(this);
            
            
            escenaPrincipal.show();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
               
        // Try to load last opened person file.
        File archivo = getRutaDeArchivoDePaciente();
        if (archivo != null) {
        cargarDatosPacienteDesdeArchivo(archivo);
       }
    
    
    }
    //mostrar vista pacientes
    
     public void mostrarVistaPacientes() {
        try {
            // Load person overview.
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/VistaDePacientes.fxml"));
            AnchorPane vistaPacientes = (AnchorPane) cargador.load();
            
            // Set person overview into the center of root layout.
              plantillaAbmPacientes.setCenter(vistaPacientes);
              
           ControladorDeVistasAbmPacientes controladorDeVistasAbmDePacientes = cargador.getController();
          controladorDeVistasAbmDePacientes.setApp(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
     //XML abm medico
     
     public File getRutaDeArchivoDePaciente() {
    Preferences preferencias = Preferences.userNodeForPackage(AppPrincipal.class);
    String rutaDeArchivo = preferencias.get("rutaDestino", null);
    if (rutaDeArchivo != null) {
        return new File(rutaDeArchivo);
    } else {
        return null;
    }
    
}
     public void setRutaDeArchivoDePaciente(File archivo) {
    Preferences preferencias = Preferences.userNodeForPackage(AppPrincipal.class);
    if (archivo != null) {
        preferencias.put("rutaDestino", archivo.getPath());

        // Update the stage title.
        escenaPrincipal.setTitle("Clinica Médica - " + archivo.getName());
    } else {
        preferencias.remove("rutaDestino");

        // Update the stage title.
        escenaPrincipal.setTitle("");
    }
}
     public void cargarDatosPacienteDesdeArchivo(File archivo) {
    try {
        JAXBContext contexto = JAXBContext
                .newInstance(ListaDeEnvolturaDePacientes.class);
        Unmarshaller um = contexto.createUnmarshaller();

        // Reading XML from the file and unmarshalling.
        ListaDeEnvolturaDePacientes envolturaDePacientes = (ListaDeEnvolturaDePacientes) um.unmarshal(archivo);
       

        datosDePacientes.clear();
        datosDePacientes.addAll(envolturaDePacientes.getPacientes());

        // Save the file path to the registry.
        setRutaDeArchivoDePaciente(archivo);

    } catch (Exception e) { // catches ANY exception
        
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        
       alerta.setTitle("error!");
       alerta.setHeaderText("no se puede cargar información del archivo " + archivo.getPath());
       alerta.initStyle(StageStyle.UNDECORATED);
       alerta.showAndWait();
       
       
    }
}
     public void guardarDatosPacienteEnArchivo(File archivo) {
    try {
        JAXBContext contexto = JAXBContext
                .newInstance(ListaDeEnvolturaDePacientes.class);
      Marshaller m = contexto.createMarshaller();
    
        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
//m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        // Wrapping our person data.
        ListaDeEnvolturaDePacientes envolturaDePacientes = new ListaDeEnvolturaDePacientes();
        envolturaDePacientes.setPacientes(datosDePacientes);

        // Marshalling and saving XML to the file.
       m.marshal(envolturaDePacientes, archivo);

        // Save the file path to the registry.
        setRutaDeArchivoDePaciente(archivo);
        
        
    } catch (Exception e) { // catches ANY exception
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        
        alerta.setTitle("error");
        alerta.setHeaderText("no se pudo guardar la información en el archivo: \n" + archivo.getPath());
        alerta.initStyle(StageStyle.UNDECORATED);
        alerta.showAndWait();
    }
    }      

     
    //dialogos abm paciente
     //Dialogo alta paciente
     public boolean mostrarNuevoDialogoDePaciente(Paciente paciente) {
    try {
        // Load the fxml file and create a new stage for the popup dialog.
        FXMLLoader cargador = new FXMLLoader();
        cargador.setLocation(AppPrincipal.class.getResource("vistas/AltaPaciente.fxml"));
        AnchorPane pagina = (AnchorPane) cargador.load();

        // Create the dialog Stage.
        Stage dialogoDeEscenario = new Stage();
        dialogoDeEscenario.setTitle("Ingresar paciente");
        dialogoDeEscenario.initModality(Modality.WINDOW_MODAL);
        dialogoDeEscenario.initStyle(StageStyle.UNDECORATED);
        dialogoDeEscenario.initOwner(escenaPrincipal);
        Scene escena = new Scene(pagina);
        dialogoDeEscenario.setScene(escena);

        // Set the person into the controller.
        
        ControladorNuevoDialogoPaciente controladorNuevoDialogoPaciente = cargador.getController();
        controladorNuevoDialogoPaciente.setEscenarioDeDialogo(dialogoDeEscenario);
        controladorNuevoDialogoPaciente.setPaciente(paciente);

        // Show the dialog and wait until the user closes it
        dialogoDeEscenario.showAndWait();

        return controladorNuevoDialogoPaciente.estaClickeado();
    } catch (IOException e) {
        e.printStackTrace();
        return false;
    }
}
    //Dialogo modificacion medico
    
       public boolean mostrarDialogoDeEdicionDePaciente(Paciente paciente) {
    try {
        // Load the fxml file and create a new stage for the popup dialog.
        FXMLLoader cargador = new FXMLLoader();
        cargador.setLocation(AppPrincipal.class.getResource("vistas/ModificacionPaciente.fxml"));
        AnchorPane pagina = (AnchorPane) cargador.load();

        // Create the dialog Stage.
        Stage dialogoDeEscenario = new Stage();
        dialogoDeEscenario.setTitle("Modificar información de paciente");
        dialogoDeEscenario.initModality(Modality.WINDOW_MODAL);
        dialogoDeEscenario.initStyle(StageStyle.UNDECORATED);
        dialogoDeEscenario.initOwner(escenaPrincipal);
        Scene escena = new Scene(pagina);
        dialogoDeEscenario.setScene(escena);

        ControladorDeEdicionDeDialogoPaciente controladorDeEdicionDeDialogoDePaciente = cargador.getController();
        controladorDeEdicionDeDialogoDePaciente.setEscenarioDeDialogo(dialogoDeEscenario);
        controladorDeEdicionDeDialogoDePaciente.setPaciente(paciente);

        dialogoDeEscenario.showAndWait();

        return controladorDeEdicionDeDialogoDePaciente.estaClickeado();
    } catch (IOException e) {
        e.printStackTrace();
        return false;
    }
    
    
       }
 
       
       
  //Turno
       
        //inicializar plantillaAbmTurno
    public void inicializarPlantillaAbmTurno() {
        try {
            // Load root layout from fxml file.
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/PlantillaTurnos.fxml"));
            plantillaAbmTurnos = (BorderPane) cargador.load();
            
            // Show the scene containing the root layout.
            Scene escena = new Scene(plantillaAbmTurnos);
            escenaPrincipal.setScene(escena);
            
            ControladorDePlantillaDeTurnos controladorDePlantillaDeTurnos = cargador.getController();
            controladorDePlantillaDeTurnos.setAplicacion(this);
            
            escenaPrincipal.show();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
               
        // Try to load last opened person file.
        File archivo = getRutaDeArchivoDeTurno();
        if (archivo != null) {
        cargarDatosTurnoDesdeArchivo(archivo);
       }
    
    
    }
    //mostrar vista turnos
    
     public void mostrarVistaTurnos() {
        try {
            // Load person overview.
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/VistaDeTurnos.fxml"));
            AnchorPane vistaTurnos = (AnchorPane) cargador.load();
            
            // Set person overview into the center of root layout.
              plantillaAbmTurnos.setCenter(vistaTurnos);
              
              ControladorDeVistasAbmTurnos controladorDeVistasAbmDeTurnos = cargador.getController();
              controladorDeVistasAbmDeTurnos.setApp(this);
         
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
     //XML abm medico
     
     public File getRutaDeArchivoDeTurno() {
    Preferences preferencias = Preferences.userNodeForPackage(AppPrincipal.class);
    String rutaDeArchivo = preferencias.get("rutaDestino", null);
    if (rutaDeArchivo != null) {
        return new File(rutaDeArchivo);
    } else {
        return null;
    }
    
}
     public void setRutaDeArchivoDeTurno(File archivo) {
    Preferences preferencias = Preferences.userNodeForPackage(AppPrincipal.class);
    if (archivo != null) {
        preferencias.put("rutaDestino", archivo.getPath());

        // Update the stage title.
        escenaPrincipal.setTitle("Clinica Médica - " + archivo.getName());
    } else {
        preferencias.remove("rutaDestino");

        // Update the stage title.
        escenaPrincipal.setTitle("");
    }
}
     public void cargarDatosTurnoDesdeArchivo(File archivo) {
    try {
        JAXBContext contexto = JAXBContext
                .newInstance(ListaDeEnvolturaDeTurnos.class);
        Unmarshaller um = contexto.createUnmarshaller();

        // Reading XML from the file and unmarshalling.
        ListaDeEnvolturaDeTurnos envolturaDeTurnos = (ListaDeEnvolturaDeTurnos) um.unmarshal(archivo);
       

        datosDeTurnos.clear();
        datosDeTurnos.addAll(envolturaDeTurnos.getTurnos());

        // Save the file path to the registry.
        setRutaDeArchivoDeTurno(archivo);

    } catch (Exception e) { // catches ANY exception
        
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        
       alerta.setTitle("error!");
       alerta.setHeaderText("no se puede cargar información del archivo " + archivo.getPath());
       alerta.initStyle(StageStyle.UNDECORATED);
       alerta.showAndWait();
       
       
    }
}
     public void guardarDatosTurnoEnArchivo(File archivo) {
    try {
        JAXBContext contexto = JAXBContext
                .newInstance(ListaDeEnvolturaDeTurnos.class);
      Marshaller m = contexto.createMarshaller();
    
        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
//m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        // Wrapping our person data.
        ListaDeEnvolturaDeTurnos envolturaDeTurnos = new ListaDeEnvolturaDeTurnos();
        envolturaDeTurnos.setTurnos(datosDeTurnos);

        // Marshalling and saving XML to the file.
       m.marshal(envolturaDeTurnos, archivo);

        // Save the file path to the registry.
        setRutaDeArchivoDeTurno(archivo);
        
        
    } catch (Exception e) { // catches ANY exception
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        
        alerta.setTitle("error");
        alerta.setHeaderText("no se pudo guardar la información en el archivo: \n" + archivo.getPath());
        alerta.initStyle(StageStyle.UNDECORATED);
        alerta.showAndWait();
    }
    }      

     
    //dialogos abm turno
     //Dialogo alta turno
     public boolean mostrarNuevoDialogoDeTurno(Turno turno) {
    try {
        // Load the fxml file and create a new stage for the popup dialog.
        FXMLLoader cargador = new FXMLLoader();
        cargador.setLocation(AppPrincipal.class.getResource("vistas/AltaTurno.fxml"));
        AnchorPane pagina = (AnchorPane) cargador.load();

        // Create the dialog Stage.
        Stage dialogoDeEscenario = new Stage();
        dialogoDeEscenario.setTitle("Generar turno");
        dialogoDeEscenario.initModality(Modality.WINDOW_MODAL);
        dialogoDeEscenario.initStyle(StageStyle.UNDECORATED);
        dialogoDeEscenario.initOwner(escenaPrincipal);
        Scene escena = new Scene(pagina);
        dialogoDeEscenario.setScene(escena);

        // Set the person into the controller.
        
        ControladorNuevoDialogoTurno controladorNuevoDialogoTurno = cargador.getController();
        controladorNuevoDialogoTurno.setEscenarioDeDialogo(dialogoDeEscenario);
        controladorNuevoDialogoTurno.setTurno(turno);
        

        // Show the dialog and wait until the user closes it
        dialogoDeEscenario.showAndWait();

        return controladorNuevoDialogoTurno.estaClickeado();
    } catch (IOException e) {
        e.printStackTrace();
        return false;
    }
}
    //Dialogo modificacion turno
    
       public boolean mostrarDialogoDeEdicionDeTurno(Turno turno) {
    try {
        // Load the fxml file and create a new stage for the popup dialog.
        FXMLLoader cargador = new FXMLLoader();
        cargador.setLocation(AppPrincipal.class.getResource("vistas/ModificacionTurno.fxml"));
        AnchorPane pagina = (AnchorPane) cargador.load();

        // Create the dialog Stage.
        Stage dialogoDeEscenario = new Stage();
        dialogoDeEscenario.setTitle("Modificar turno");
        dialogoDeEscenario.initModality(Modality.WINDOW_MODAL);
        dialogoDeEscenario.initStyle(StageStyle.UNDECORATED);
        dialogoDeEscenario.initOwner(escenaPrincipal);
        Scene escena = new Scene(pagina);
        dialogoDeEscenario.setScene(escena);
        
        ControladorDeEdicionDeDialogoTurno controladorDeEdicionDeDialogoDeTurno = cargador.getController();
        controladorDeEdicionDeDialogoDeTurno.setEscenarioDeDialogo(dialogoDeEscenario);
        controladorDeEdicionDeDialogoDeTurno.setTurno(turno);

        dialogoDeEscenario.showAndWait();

        return controladorDeEdicionDeDialogoDeTurno.estaClickeado();
    } catch (IOException e) {
        e.printStackTrace();
        return false;
    }
    
       }
 //Reporte turnos
     public void mostrarReporteTurnos(){
         
          try {
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/ReporteDeTurnos.fxml"));
            AnchorPane vistaDeMenuAdministrador = (AnchorPane) cargador.load();
            
             
            Scene escena = new Scene(vistaDeMenuAdministrador);
            escenaPrincipal.setScene(escena);
            ControladorDeReporteDeTurnos controladorReporteDeTurnos = cargador.getController();
            controladorReporteDeTurnos.setAplicacion(this);
            escenaPrincipal.show();
            
        } catch (IOException ex) {
            Logger.getLogger(AppPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        } 
     }
     //estadisticas turnos
     public void mostrarEstadisticasDeTurnos(){
          try {
        // Load the fxml file and create a new stage for the popup.
        FXMLLoader cargador = new FXMLLoader();
        cargador.setLocation(AppPrincipal.class.getResource("vistas/EstadisticaDeTurnos.fxml"));
        AnchorPane pagina = (AnchorPane) cargador.load();
        Stage escenarioDeDialogo = new Stage();
        escenarioDeDialogo.setTitle("Estadísticas de fechas de turnos");
        escenarioDeDialogo.initModality(Modality.WINDOW_MODAL);
        escenarioDeDialogo.initOwner(escenaPrincipal);
        Scene escena = new Scene(pagina);
        escenarioDeDialogo.setScene(escena);

        ControladorDeEstadisticasDeTurnos controladorDeEstadisticas = cargador.getController();
        controladorDeEstadisticas.setDatosDeTurnos(datosDeTurnos);
        escenarioDeDialogo.show();

    } catch (IOException e) {
        e.printStackTrace();
    }
         
         
     }
     //Consultas medico como administrador
    

    public void consultaDeMedicosComoAdministrador(){
         
        try {
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/ConsultaMedicosComoAdministrador.fxml"));
            AnchorPane consultaDeMedicosAdmin = (AnchorPane) cargador.load();
       
            Scene escena = new Scene(consultaDeMedicosAdmin);
            escenaPrincipal.setScene(escena);

            ControladorDeVistasMedicosConsultaComoAdministrador controladorDeConsultasMedicosComoAdministrador = cargador.getController();
            
            controladorDeConsultasMedicosComoAdministrador.setApp(this);
            escenaPrincipal.show();
            
        } catch (IOException ex) {
            Logger.getLogger(AppPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
     
    //Consulta de horarios de trabajo como administrador

            
  
    public void consultaDeHorariosComoAdministrador(){
         
        try {
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/ConsultaHorariosComoAdministrador.fxml"));
            AnchorPane consultaDeHorariosAdmin = (AnchorPane) cargador.load();
       
            Scene escena = new Scene(consultaDeHorariosAdmin);
            escenaPrincipal.setScene(escena);

            ControladorDeVistasHorariosConsultaComoAdministrador controladorDeConsultasHorariosComoAdministrador = cargador.getController();
            
            controladorDeConsultasHorariosComoAdministrador.setApp(this);
            escenaPrincipal.show();
            
        } catch (IOException ex) {
            Logger.getLogger(AppPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //Consulta de pacientes como administrador
    
    
    public void consultaDePacientesComoAdministrador(){
         
        try {
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/ConsultaPacientesComoAdministrador.fxml"));
            AnchorPane consultaDePacientesAdmin = (AnchorPane) cargador.load();
       
            Scene escena = new Scene(consultaDePacientesAdmin);
            escenaPrincipal.setScene(escena);

            ControladorDeVistasPacientesConsultaComoAdministrador controladorDeConsultasPacientesComoAdministrador = cargador.getController();
            
            controladorDeConsultasPacientesComoAdministrador.setApp(this);
            escenaPrincipal.show();
            
        } catch (IOException ex) {
            Logger.getLogger(AppPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    //Consulta de turnos como administrador

       public void consultaDeTurnosComoAdministrador(){
         
        try {
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/ConsultaTurnosComoAdministrador.fxml"));
            AnchorPane consultaDeTurnosAdmin = (AnchorPane) cargador.load();
       
            Scene escena = new Scene(consultaDeTurnosAdmin);
            escenaPrincipal.setScene(escena);

            ControladorDeVistasTurnosConsultaComoAdministrador controladorDeConsultasTurnosComoAdministrador = cargador.getController();
            
            controladorDeConsultasTurnosComoAdministrador.setApp(this);
            escenaPrincipal.show();
            
        } catch (IOException ex) {
            Logger.getLogger(AppPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    //Menu de medico
    
    public void menuDeMedico(){
        
        try {
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/MenuMedico.fxml"));
            AnchorPane vistaDeMenuMedico = (AnchorPane) cargador.load();
            
            Scene escena = new Scene(vistaDeMenuMedico);
            escenaPrincipal.setScene(escena);
            ControladorDeMenuDeMedico controladorMenuMedico = cargador.getController();
            controladorMenuMedico.setAplicacion(this);
            escenaPrincipal.show();

        } catch (IOException ex) {
            Logger.getLogger(AppPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    //Cancelar y modificar turnos como médico
    
    //Plantilla de cancelación y modificación de turnos como médico
    
  
         //inicializar plantillaAbmTurno
    public void inicializarPlantillaBajaModificacionComoMedico() {
        try {
            // Load root layout from fxml file.
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/PlantillaCancelacionYModificacionTurnosComoMedico.fxml"));
            plantillaDeCancelarYModificarTurnosComoMedico = (BorderPane) cargador.load();
            
            // Show the scene containing the root layout.
            Scene escena = new Scene(plantillaDeCancelarYModificarTurnosComoMedico);
            escenaPrincipal.setScene(escena);
            
            ControladorDePlantillaDeCancelacionYModificacionDeTurnoComoMedico controladorDePlantillaDeCancelacionYModificacionTurnosComoMedico = cargador.getController();
            controladorDePlantillaDeCancelacionYModificacionTurnosComoMedico.setAplicacion(this);
            
            escenaPrincipal.show();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
               
        // Try to load last opened person file.
        File archivo = getRutaDeArchivoDeTurno();
        if (archivo != null) {
        cargarDatosTurnoDesdeArchivo(archivo);
       }
    
    }
    
     public void mostrarVistaTurnosParaMedico() {
        try {
            // Load person overview.
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/CancelarYModificarTurnosComoMedico.fxml"));
            AnchorPane vistaTurnos = (AnchorPane) cargador.load();
            
            // Set person overview into the center of root layout.
              plantillaDeCancelarYModificarTurnosComoMedico.setCenter(vistaTurnos);
              
              ControladorDeCancelacionYModificacionDeTurnosComoMedico controladorDeBajaModificacionTurnosComoMedico = cargador.getController();
              controladorDeBajaModificacionTurnosComoMedico.setApp(this);
         
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
         public boolean mostrarDialogoDeEdicionDeTurnoComoMedico(Turno turno) {
    try {
        // Load the fxml file and create a new stage for the popup dialog.
        FXMLLoader cargador = new FXMLLoader();
        cargador.setLocation(AppPrincipal.class.getResource("vistas/ModificacionTurnoComoMedico.fxml"));
        AnchorPane pagina = (AnchorPane) cargador.load();

        // Create the dialog Stage.
        Stage dialogoDeEscenario = new Stage();
        dialogoDeEscenario.setTitle("Modify Person");
        dialogoDeEscenario.initModality(Modality.WINDOW_MODAL);
        dialogoDeEscenario.initStyle(StageStyle.UNDECORATED);
        dialogoDeEscenario.initOwner(escenaPrincipal);
        Scene escena = new Scene(pagina);
        dialogoDeEscenario.setScene(escena);
        
        ControladorDeEdicionDeDialogoDeTurnoComoMedico controladorDeEdicionComoMedico = cargador.getController();
        controladorDeEdicionComoMedico.setEscenarioDeDialogo(dialogoDeEscenario);
        controladorDeEdicionComoMedico.setTurno(turno);

        dialogoDeEscenario.showAndWait();

        return controladorDeEdicionComoMedico.estaClickeado();
    } catch (IOException e) {
        e.printStackTrace();
        return false;
    }
    
   }
         //Consultas como médico


    public void consultaDeMedicosComoMedico(){
         
        try {
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/ConsultaMedicosComoMedico.fxml"));
            AnchorPane consultaDeMedicosAdmin = (AnchorPane) cargador.load();
       
            Scene escena = new Scene(consultaDeMedicosAdmin);
            escenaPrincipal.setScene(escena);

            ControladorDeConsultaDeMedicosComoMedico controladorDeConsultasMedicosComoMedico = cargador.getController();
            
            controladorDeConsultasMedicosComoMedico.setApp(this);
            escenaPrincipal.show();
            
        } catch (IOException ex) {
            Logger.getLogger(AppPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
     
    //Consulta de horarios de trabajo como médico

            
  
    public void consultaDeHorariosComoMedico(){
         
        try {
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/ConsultaHorariosComoMedico.fxml"));
            AnchorPane consultaDeHorariosAdmin = (AnchorPane) cargador.load();
       
            Scene escena = new Scene(consultaDeHorariosAdmin);
            escenaPrincipal.setScene(escena);

            ControladorDeConsultaDeHorariosComoMedico controladorDeConsultasHorariosComoMedico = cargador.getController();
            
            controladorDeConsultasHorariosComoMedico.setApp(this);
            escenaPrincipal.show();
            
        } catch (IOException ex) {
            Logger.getLogger(AppPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //Consulta de pacientes como médico

     public void consultaDePacientesComoMedico(){
         
        try {
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/ConsultaPacientesComoMedico.fxml"));
            AnchorPane consultaDePacientesAdmin = (AnchorPane) cargador.load();
       
            Scene escena = new Scene(consultaDePacientesAdmin);
            escenaPrincipal.setScene(escena);

            ControladorDeConsultaDePacientesComoMedico controladorDeConsultasPacientesComoMedico = cargador.getController();
            
            controladorDeConsultasPacientesComoMedico.setApp(this);
            escenaPrincipal.show();
            
        } catch (IOException ex) {
            Logger.getLogger(AppPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
     //Consulta de turnos como médico

            public void consultaDeTurnosComoMedico(){
         
        try {
            FXMLLoader cargador = new FXMLLoader();
            cargador.setLocation(AppPrincipal.class.getResource("vistas/ConsultaTurnosComoMedico.fxml"));
            AnchorPane consultaDeTurnosAdmin = (AnchorPane) cargador.load();
       
            Scene escena = new Scene(consultaDeTurnosAdmin);
            escenaPrincipal.setScene(escena);

            ControladorDeConsultaDeTurnosComoMedico controladorDeConsultasTurnosComoMedico = cargador.getController();
            
            controladorDeConsultasTurnosComoMedico.setApp(this);
            escenaPrincipal.show();
            
        } catch (IOException ex) {
            Logger.getLogger(AppPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
   
       
    public Stage getEscenaPrincipal(){
        return escenaPrincipal;
    }

    public static void main(String[] args) {
        launch(args);
    }

}
