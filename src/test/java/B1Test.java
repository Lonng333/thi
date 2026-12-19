import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class B1Test {
    public  B1 b1;
    @BeforeEach
    public void setUp(){
        b1 = new B1();
    }

    @Test
    public void Test_02_CanBienDuoi_9KyTu_HopLe() {
        assertTrue(b1.check("A12345678"));
    }

    @Test
    public void Test_03_BienTren_20KyTu_HopLe() {
        assertTrue(b1.check("A1234567890123456789"));
    }

    @Test
    public void Test_04_CanBienTren_19KyTu_HopLe() {
        assertTrue(b1.check("A123456789012345678"));
    }

    @Test
    public void Test_05_NgoaiBienDuoi_7KyTu_False() {
        assertFalse(b1.check("A123456"));
    }

    @Test
    public void Test_06_NgoaiBienTren_21KyTu_False() {
        assertFalse(b1.check("A12345678901234567890"));
    }

    @Test
    public void Test_07_ThieuChuHoa_False() {
        assertFalse(b1.check("a12345678"));
    }

    @Test
    public void Test_08_ThieuChuSo_False() {
        assertFalse(b1.check("Abcdefghi"));
    }

    @Test
    public void Test_09_MatKhauNull_ThrowException() {
        assertThrows(IllegalArgumentException.class, () -> b1.check(null));
    }


}