package u0.u;

import u0.w.a.b;
import u0.w.a.c;

public class d extends c.a {
    public a b;
    public final a c;

    public static abstract class a {
        public final int a;

        public a(int i) {
            this.a = i;
        }

        public abstract void a(b bVar);
    }

    public d(a aVar, a aVar2, String str, String str2) {
        super(aVar2.a);
        this.b = aVar;
        this.c = aVar2;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0074, code lost:
        r4 = r8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x025a  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x028d  */
    /* JADX WARNING: Removed duplicated region for block: B:144:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0255  */
    @Override // u0.w.a.c.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(u0.w.a.b r27, int r28, int r29) {
        /*
        // Method dump skipped, instructions count: 736
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.u.d.b(u0.w.a.b, int, int):void");
    }

    public final void c(b bVar) {
        u0.w.a.d.b bVar2 = (u0.w.a.d.b) bVar;
        bVar2.f.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        bVar2.f.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"" + "c7b2df2daad8c0517ac7eadfa9b13742" + "\")");
    }
}
