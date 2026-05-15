package org.example.vector;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Vector3DTest {

    @Test
    @DisplayName("getX() возвращает правильное значение")
    void testGetX() {
        Vector3D v = new Vector3D(5, 6, 7);
        assertEquals(5, v.getX(), 0.0);
    }

    @Test
    @DisplayName("getY() – группа проверок")
    void testGetY() {
        assertAll("getY",
                () -> assertEquals(-1, new Vector3D(1, -1, 4).getY(), 0.0),
                () -> assertEquals(6, new Vector3D(1, 6, 4).getY(), 0.0),
                () -> assertEquals(1.5, new Vector3D(1, 1.5, 4).getY(), 0.0)
        );
    }

    @Test
    @DisplayName("getZ()")
    void testGetZ() {
        Vector3D v = new Vector3D(5, 6, 7);
        assertEquals(7, v.getZ(), 0.0);
    }

    @Test
    @DisplayName("getLength() для вектора (3,4,0)")
    void testGetLength() {
        Vector3D v = new Vector3D(3, 4, 0);
        assertEquals(5.0, v.getLength(), 0.0001);
    }

    @Test
    @DisplayName("Скалярное произведение (1,2,3) и (4,5,6)")
    void testScaleMultiply() {
        Vector3D a = new Vector3D(1, 2, 3);
        Vector3D b = new Vector3D(4, 5, 6);
        assertEquals(32, Vector3D.scaleMultiply(a, b), 0.0);
    }

    @Test
    @DisplayName("equals() – равенство и неравенство")
    void testEquals() {
        Vector3D a = new Vector3D(1, 1, 1);
        Vector3D b = new Vector3D(1, 1, 1);
        Vector3D c = new Vector3D(1, 2, 3);
        assertTrue(a.equals(b));
        assertFalse(a.equals(c));
    }

    @Test
    @DisplayName("Отключённый тест (демонстрация @Disabled)")
    @org.junit.jupiter.api.Disabled("Временно отключён")
    void disabledTest() {
        fail("Этот тест не должен выполняться");
    }
    @Test
    @DisplayName("Квадрат длины вектора")
    void testSquareLength() {
        Vector3D v = new Vector3D(3, 4, 0);
        assertEquals(25.0, v.squareLength(), 0.0);
    }
}


