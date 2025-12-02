package com.lab14.models;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.MethodName.class)
public class OnlineCourseTest {

    private OnlineCourse oc;

    @BeforeAll
    void beforeAll() {
        System.out.println("=== Iniciando tests de OnlineCourse ===");
    }

    @AfterAll
    void afterAll() {
        System.out.println("=== Finalizando tests de OnlineCourse ===");
    }

    @BeforeEach
    void beforeEach() {
        oc = new OnlineCourse("Base", 10, "YouTube");
        System.out.println("Preparando un nuevo OnlineCourse...");
    }

    @AfterEach
    void afterEach() {
        oc = null;
        System.out.println("OnlineCourse limpiado.");
    }

    @Test
    @Tag("smoke")
    @Tag("critical")
    @DisplayName("Platform se asigna correctamente")
    void testPlatformAssignment() {
        assertEquals("YouTube", oc.getPlatform());
    }

    @ParameterizedTest
    @Tag("regression")
    @CsvSource({
        "Java Online, 20, Udemy",
        "Python Web, 15, YouTube",
        "Testing Pro, 25, Platzi"
    })
    @DisplayName("Probando asignación de plataforma con distintos datos")
    void testPlatforms(String title, int duration, String platform) {
        OnlineCourse temp = new OnlineCourse(title, duration, platform);
        assertEquals(platform, temp.getPlatform());
    }
    

    @ParameterizedTest
    @Tag("regression")
    @CsvSource({
        "Sky, Udemy",
        "Manuela, Platzi",
        "Mikasa, YouTube"
    })
    @DisplayName("Probando profesor y plataforma")
    void testProfessorAndPlatform(String professor, String platform) {
        OnlineCourse temp = new OnlineCourse("Course", 10, professor, platform);
        assertTrue(
            temp.getProfessor().equals(professor) &&
            temp.getPlatform().equals(platform)
        );
    }

    @ParameterizedTest
    @Tag("regression")
    @NullAndEmptySource
    @DisplayName("Platform permite valores nulos o vacíos")
    void testPlatformNullEmpty(String platform) {
        OnlineCourse temp = new OnlineCourse("Test", 5, platform);
        assertEquals(platform, temp.getPlatform());
    }

    @Test
    @Tag("smoke")
    @DisplayName("showInformation() devuelve texto formateado correctamente")
    void testShowInformationFormat() {
        String info = oc.showInformationString();

        assertTrue(
            info.contains("Base") &&
            info.contains("10") &&
            info.contains("YouTube")
        );
    }
}