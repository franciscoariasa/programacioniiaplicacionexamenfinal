
package programacion2ExamenFinal.utils;

import com.jfoenix.controls.JFXTextField;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javafx.fxml.FXML;

/**
 *
 * @author F
 */
public class FechaHoraUtilBaseDeDatos {
    
    
    
    @FXML
    private JFXTextField fechaHora;
      

	public static final String DATETIME_PATTERN = "yyyy-MM-dd HH:mm:ss";
        
        
    /** The date formatter. */
    private static final DateTimeFormatter DATETIME_FORMATTER = 
            DateTimeFormatter.ofPattern(DATETIME_PATTERN);
    
    /**
     * Returns the given date as a well formatted String. The above defined 
     * {@link DateUtil#DATE_PATTERN} is used.
     * 
     * @param dateTime the dateTime to be returned as a string
     * @return formatted string
     */
    public static String format(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        return DATETIME_FORMATTER.format(dateTime);
    }

    /**
     * Converts a String in the format of the defined {@link DateUtil#DATE_PATTERN} 
     * to a {@link LocalDate} object.
     * 
     * Returns null if the String could not be converted.
     * 
     * @param dateTimeString the date as String
     * @return the date object or null if it could not be converted
     */
    
    public static LocalDateTime parse(String dateTimeString) {
        try {
            return DATETIME_FORMATTER.parse(dateTimeString, LocalDateTime::from);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
    
  

    /**
     * Checks the String whether it is a valid date.
     * 
     * @param dateTimeString
     * @return true if the String is a valid date
     */
    public static boolean validDate(String dateTimeString) {
        // Try to parse the String.
        return FechaHoraUtilBaseDeDatos.parse(dateTimeString) != null;
    }

	
}
