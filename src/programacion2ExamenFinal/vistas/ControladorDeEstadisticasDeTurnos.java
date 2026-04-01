/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.vistas;

import java.text.DateFormatSymbols;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.XYChart;
import programacion2ExamenFinal.clasesDeModelo.Turno;

/**
 *
 * @author F
 */
public class ControladorDeEstadisticasDeTurnos {
    
    @FXML
    private BarChart<String,Integer>barChart;
    @FXML
    private CategoryAxis xAxis;
    
     private ObservableList<String> nombreDeMeses = FXCollections.observableArrayList();

    /**
     * Initializes the controller class. This method is automatically called
     * after the fxml file has been loaded.
     */
    @FXML
    private void initialize() {
        // Get an array with the English month names.
        String[] meses = DateFormatSymbols.getInstance(Locale.ENGLISH).getMonths();
        // Convert it to a list and add it to our ObservableList of months.
        nombreDeMeses.addAll(Arrays.asList(meses));
        
        // Assign the month names as categories for the horizontal axis.
        xAxis.setCategories(nombreDeMeses);
    }

    /**
     * Sets the persons to show the statistics for.
     * 
     * @param turnos
     */
    public void setDatosDeTurnos(List<Turno> turnos) {
        // Count the number of people having their birthday in a specific month.
        int[] contadorDeMeses = new int[12];
        for (Turno t : turnos) {
            int mes = t.getFechaHora().getMonthValue() - 1;
            contadorDeMeses[mes]++;
        }

        XYChart.Series<String, Integer> series = new XYChart.Series<>();
        
        // Create a XYChart.Data object for each month. Add it to the series.
        for (int i = 0; i < contadorDeMeses.length; i++) {
            series.getData().add(new XYChart.Data<>(nombreDeMeses.get(i), contadorDeMeses[i]));
        }
        
        barChart.getData().add(series);
    }
    
}
