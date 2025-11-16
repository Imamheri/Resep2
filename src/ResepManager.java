package resep2;

import java.util.ArrayList;
import java.util.List;

public class ResepManager {

    private List<Resep> data = new ArrayList<>();

    public void addResep(Resep r) {
        data.add(r);
    }

    public List<Resep> getAllResep() {
        return data;
    }

    public Resep getResep(int index) {
        if (index < 0 || index >= data.size()) return null;
        return data.get(index);
    }

    public void deleteResep(int index) {
        if (index >= 0 && index < data.size()) {
            data.remove(index);
        }
    }

    public void updateResep(int index, Resep r) {
        if (index >= 0 && index < data.size()) {
            data.set(index, r);
        }
    }
}
