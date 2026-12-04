package com.example.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@SpringBootTest
class CalculatorControllerTest {

    @Autowired
    private CalculatorController calculator;

    @Autowired
    private CalculationRepository calculations;

    @BeforeEach
    void clearHistory() {
        calculations.deleteAll();
    }

    @Test
    void addsTwoNumbers() {
        assertEquals(5.0, calculator.add(2, 3));
    }

    @Test
    void subtractsTwoNumbers() {
        assertEquals(6.0, calculator.subtract(10, 4));
    }

    @Test
    void multipliesTwoNumbers() {
        assertEquals(42.0, calculator.multiply(6, 7));
    }

    @Test
    void dividesTwoNumbers() {
        assertEquals(2.5, calculator.divide(10, 4));
    }

    @Test
    void rejectsDivisionByZero() {
        ResponseStatusException ex =
                assertThrows(ResponseStatusException.class, () -> calculator.divide(1, 0));
        assertEquals(HttpStatus.BAD_REQUEST, ex.getStatusCode());
    }

    @Test
    void savesEachCalculationToHistory() {
        calculator.add(2, 3);

        List<Calculation> history = calculator.history();

        assertEquals(1, history.size());
        Calculation saved = history.get(0);
        assertNotNull(saved.getId());
        assertEquals("add", saved.getOperation());
        assertEquals(2.0, saved.getA());
        assertEquals(3.0, saved.getB());
        assertEquals(5.0, saved.getResult());
        assertNotNull(saved.getCreatedAt());
    }

    @Test
    void listsHistoryNewestFirst() {
        calculator.add(1, 1);
        calculator.multiply(2, 3);

        List<Calculation> history = calculator.history();

        assertEquals(List.of("multiply", "add"),
                history.stream().map(Calculation::getOperation).toList());
    }

    @Test
    void doesNotSaveFailedDivision() {
        assertThrows(ResponseStatusException.class, () -> calculator.divide(1, 0));

        assertTrue(calculator.history().isEmpty());
    }

}
