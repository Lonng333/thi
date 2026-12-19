import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LaptopServiceTest {
    public LaptopService service;
    @BeforeEach
    public void setService(){
        service = new LaptopService();
        service.them(new Laptop("L1","Long","DELL",8,1000f));
    }

    public Laptop ram(int ram){
        return new Laptop("L1","Long","DELL",ram,1000f);
    }


    @Test
    public void Test_01(){
        boolean thucte = service.sua(ram(16));
        assertTrue(thucte);
        assertEquals(16,service.timtheoma("L1").getRam());
    }
    @Test
    public void Test_02(){
        boolean thucte = service.sua(ram(64));
        assertTrue(thucte);
        assertEquals(64,service.timtheoma("L1").getRam());
    }
    @Test
    public void Test_03(){
        boolean thucte = service.sua(ram(63));
        assertTrue(thucte);
        assertEquals(63,service.timtheoma("L1").getRam());
    }

    @Test
    public void Test_04(){
        assertThrows(IllegalArgumentException.class, () -> service.sua(ram(7)));
    }
    @Test
    public void Test_05(){
        assertThrows(IllegalArgumentException.class, () -> service.sua(ram(65)));
    }

    @Test
    public void Test_06(){
        Laptop l = new  Laptop("L11","Long","DELL",8,1000f);
        assertThrows(IllegalArgumentException.class, () -> service.sua(l));
    }


}