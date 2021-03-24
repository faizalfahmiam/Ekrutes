package u0.f.b.h;

import java.util.ArrayList;
import u0.f.b.c;

public class k extends d {
    public ArrayList<d> l0 = new ArrayList<>();

    @Override // u0.f.b.h.d
    public void B() {
        this.l0.clear();
        super.B();
    }

    @Override // u0.f.b.h.d
    public void D(c cVar) {
        super.D(cVar);
        int size = this.l0.size();
        for (int i = 0; i < size; i++) {
            this.l0.get(i).D(cVar);
        }
    }

    public void P() {
        ArrayList<d> arrayList = this.l0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                d dVar = this.l0.get(i);
                if (dVar instanceof k) {
                    ((k) dVar).P();
                }
            }
        }
    }
}
