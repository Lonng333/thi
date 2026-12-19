import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class LaptopService {
private final List<Laptop> lp = new ArrayList<>();

    public List<Laptop> getLp() {
        return lp;
    }
    public Laptop timtheoma(String m){
        for (Laptop laptop: lp) {
            if(laptop.getMa().equals(m)){
                return laptop;
            }
        }
        return null;
    }

    public void them(Laptop l){
        val(l);
        lp.add(l);
    }

    public boolean sua(Laptop mamoi){
        val(mamoi);
        if (mamoi == null) throw new IllegalArgumentException("ma chx ton tai");
        if(timtheoma(mamoi.getMa())== null) throw new IllegalArgumentException("Ma laptop chx ton tai");

        Laptop macu = timtheoma(mamoi.getMa());
        macu.setMa(mamoi.getMa());
        macu.setGia(mamoi.getGia());
        macu.setHang(mamoi.getHang());
        macu.setRam(mamoi.getRam());
        macu.setTen(mamoi.getTen());
        return true;
    }

    public void val(Laptop laptop){
        if (laptop == null) throw new IllegalArgumentException("Ma laptpa 0 hop le");
        if (laptop.getRam() < 8|| laptop.getRam() > 64) throw new IllegalArgumentException("Ram laptop 0 hop le");
    }


}
