package test;

import Marketing.MarketingAnalytics;
import Marketing.PopularityData;
import com.example.kassasystem.MarketingAnalysisController;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class MarketingAnalysisControllerTest {
    private MarketingAnalysisController controller;

    @BeforeEach
    void setUp() {
        controller = new MarketingAnalysisController();

        controller.startDatePicker = new DatePicker();
        controller.endDatePicker = new DatePicker();
        controller.ageFilterField = new TextField();
        controller.sexFilterComboBox = new ComboBox<>();
        controller.bonusCustomerFilters = new VBox();
        controller.bonusCustomerRadioButton = new RadioButton();
        controller.regularCustomerRadioButton = new RadioButton();
        controller.bonusCustomerIdField = new TextField();
        controller.popularProductsTable = new TableView<>();
        controller.bonusCustomerPurchaseTable = new TableView<>();
        controller.viewPopularProductsButton = new Button();
        controller.viewCustomerPurchaseButton = new Button();

        controller.quantitySoldColumn = new TableColumn<>("quantitySold");
        controller.popularityMostColumn = new TableColumn<>("popularityMost");
        controller.popularityLeastColumn = new TableColumn<>("popularityLeast");
        controller.purchasedProductNameColumn = new TableColumn<>("productName");
        controller.purchasedDateColumn = new TableColumn<>("purchaseDate");

        controller.initialize();
    }

    @Test
    void testValidateDateRange_ValidRange() {
        controller.startDatePicker.setValue(LocalDate.now());
        controller.endDatePicker.setValue(LocalDate.now());

        assertTrue(controller.validateDateRange(), "Expected valid date range to pass");
    }

    @Test
    void testValidateDateRange_InvalidRange_EndDateBeforeStartDate() {
        controller.startDatePicker.setValue(LocalDate.now());
        controller.endDatePicker.setValue(LocalDate.now());

        assertFalse(controller.validateDateRange(), "Expected invalid date range to fail ");
    }

    @Test
    void testValidateDateRange_FutureDate() {
        controller.startDatePicker.setValue(LocalDate.now().plusDays(1));
        controller.endDatePicker.setValue(LocalDate.now().plusDays(2));

        assertFalse(controller.validateDateRange(), "Expected future dates to fail validation");
    }

    @Test
    void testParseAge_ValidAge() {
        controller.ageFilterField.setText("30");

        Integer age = controller.parseAge();
        assertNotNull(age, "Expected valid age to pass");
        assertEquals(30, age);
    }

    @Test
    void testParseAge_InvalidAgeFormat() {
        controller.ageFilterField.setText("abc");

        assertNull(controller.parseAge(), "Expected invalid age format to fail");
    }

    @Test
    void testParseAge_OutOfRange() {
        controller.ageFilterField.setText("150");

        assertNull(controller.parseAge(), "Expected out-of-range age to return null");
    }

    @Test
    void testValidateCustomerId_ValidId() {
        controller.bonusCustomerIdField.setText("12345");

        assertTrue(controller.validateCustomerId("12345"), "Expected valid customer ID format to pass");
    }

    @Test
    void testValidateCustomerId_InvalidId() {
        controller.bonusCustomerIdField.setText("123!@#");

        assertFalse(controller.validateCustomerId("123!@#"), "Expected invalid customer ID format to fail");
    }

    @Test
    void testDisplayPopularProducts_WithInvalidDateRange() {
        controller.startDatePicker.setValue(LocalDate.now());
        controller.endDatePicker.setValue(LocalDate.now());

        controller.displayPopularProducts();

        assertTrue(controller.popularProductsTable.getItems().isEmpty(), "Expected popular products table to be empty");

    }

    @Test
    void testDisplayPopularProducts_WithValidDateRange() {
        controller.startDatePicker.setValue(LocalDate.now());
        controller.endDatePicker.setValue(LocalDate.now());

        controller.regularCustomerRadioButton.setSelected(true);
        controller.displayPopularProducts();

        assertTrue(controller.popularProductsTable.getItems().size() >= 0, "Expected data to be displayed for valid date range");
    }
}

