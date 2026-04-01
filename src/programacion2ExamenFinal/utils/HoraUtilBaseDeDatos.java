
package programacion2ExamenFinal.utils;


import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;


public class HoraUtilBaseDeDatos {
    
    @FXML
   private TextField hora;
    
       /** el time pattern que se usa para. Cambialo si quieres */
    private static final String TIME_PATTERN = "HH:mm:ss";
    
    /** The time formatter. */
    private static final DateTimeFormatter TIME_FORMATTER = 
            DateTimeFormatter.ofPattern(TIME_PATTERN);
    
    /**
     * Returns the given date as a well formatted String. The above defined 
     * {@link DateUtil#DATE_PATTERN} is used.
     * 
     * @param time the time to be returned as a string
     * @return formatted string
     */
    public static String format(LocalTime time) {
        if (time == null) {
            return null;
        }
        return TIME_FORMATTER.format(time);
    }

    /**
     * Converts a String in the format of the defined {@link DateUtil#DATE_PATTERN} 
     * to a {@link LocalDate} object.
     * 
     * Returns null if the String could not be converted.
     * 
     * @param timeString the date as String
     * @return the date object or null if it could not be converted
     */
    
    public static LocalTime parse(String timeString) {
        try {
            return TIME_FORMATTER.parse(timeString, LocalTime::from);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
    
  

    /**
     * Checks the String whether it is a valid date.
     * 
     * @param timeString
     * @return true if the String is a valid date
     */
    public static boolean validTime(String timeString) {
        // Try to parse the String.
        return HoraUtilBaseDeDatos.parse(timeString) != null;
    }
    
    
    
    
}
