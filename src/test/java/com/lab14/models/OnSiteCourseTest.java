package com.lab14.models;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OnSiteCourseTest {

    private OnSiteCourse osc;

    @BeforeAll
    void beforeAll() {
        System.out.println("=== Iniciando tests de OnSiteCourse ===");
    }

    @AfterAll
    void afterAll() {
        System.out.println("=== Finalizando tests de OnSiteCourse ===");
    }

    @BeforeEach
    void beforeEach() {
        osc = new OnSiteCourse("Base", 10, "Aula 1", 20);
        System.out.println("Preparando OnSiteCourse...");
    }

    @AfterEach
    void afterEach() {
        osc = null;
        System.out.println("OnSiteCourse limpiado.");
    }

    @Test
    @Order(1)
    @Tag("smoke")
    @Tag("critical")
    @DisplayName("Room y quota se asignan correctamente")
    void testRoomAndQuota() {
        assertTrue(
            osc.getRoom().equals("Aula 1") &&
            osc.getQuota() == 20
        );
    }

    @ParameterizedTest
    @Order(2)
    @Tag("regression")
    @CsvSource({
        "Aula 3, 30",
        "Aula 5, 25",
        "Aula 9, 40"
    })
    @DisplayName("Probando distintos valores de room y quota")
    void testParameterizedRoomAndQuota(String room, int quota) {
        osc = new OnSiteCourse("Course", 10, room, quota);
        assertTrue(
            osc.getRoom().equals(room) &&
            osc.getQuota() == quota
        );
    }

    @ParameterizedTest
    @Order(3)
    @Tag("regression")
    @MethodSource("datosFullConstructor")
    @DisplayName("Probando constructor completo con profesor (MethodSource)")
    void testFullConstructor(String professor, String room, int quota) {
        OnSiteCourse temp = new OnSiteCourse("Course", 10, professor, room, quota);

        assertTrue(
            temp.getProfessor().equals(professor) &&
            temp.getRoom().equals(room) &&
            temp.getQuota() == quota
        );
    }

    static Stream<Arguments> datosFullConstructor() {
        return Stream.of(
            Arguments.of("Manuela", "Aula 12", 30),
            Arguments.of("Sky", "Aula 7", 20),
            Arguments.of("Mikasa", "Aula 4", 15)
        );
    }

    @Test
    @Order(4)
    @Tag("smoke")
    @DisplayName("showInformation() contiene los datos correctos")
    void testShowInformation() {
        String info = osc.showInformationString();

        assertTrue(
            info.contains("Base") &&
            info.contains("10") &&
            info.contains("Aula 1") &&
            info.contains("20")
        );
    }
}