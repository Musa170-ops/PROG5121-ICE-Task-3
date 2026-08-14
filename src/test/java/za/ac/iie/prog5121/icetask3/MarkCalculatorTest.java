/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package za.ac.iie.prog5121.icetask3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests for the MarkCalculator class.
 */
public class MarkCalculatorTest {
    
    @Test
    public void calculateTotal_WithValidMarks_ReturnsCorrectTotal() {
         MarkCalculator calculator = new MarkCalculator();
         
         int actualResult = calculator.calculateTotal(40, 50);
         
         assertEquals(90, actualResult);
    }
    
    @Test
    public void calculateAverage_WithValidmarks_ReturnsCorrectAverage() {
         MarkCalculator calculator = new MarkCalculator();
         
         double actualResult = calculator.calculateAverage(40, 50);
         
         assertEquals(45.0, actualResult);
    }   
}
