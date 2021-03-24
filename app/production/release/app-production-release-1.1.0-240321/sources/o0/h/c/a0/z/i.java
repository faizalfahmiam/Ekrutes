package o0.h.c.a0.z;

import java.lang.reflect.Field;
import o0.h.c.a0.z.j;
import o0.h.c.b0.a;
import o0.h.c.c0.c;
import o0.h.c.x;

public class i extends j.b {
    public final /* synthetic */ Field d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ x f;
    public final /* synthetic */ o0.h.c.i g;
    public final /* synthetic */ a h;
    public final /* synthetic */ boolean i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(j jVar, String str, boolean z, boolean z2, Field field, boolean z3, x xVar, o0.h.c.i iVar, a aVar, boolean z4) {
        super(str, z, z2);
        this.d = field;
        this.e = z3;
        this.f = xVar;
        this.g = iVar;
        this.h = aVar;
        this.i = z4;
    }

    @Override // o0.h.c.a0.z.j.b
    public void a(o0.h.c.c0.a aVar, Object obj) {
        Object a = this.f.a(aVar);
        if (a != null || !this.i) {
            this.d.set(obj, a);
        }
    }

    @Override // o0.h.c.a0.z.j.b
    public void b(c cVar, Object obj) {
        x xVar;
        Object obj2 = this.d.get(obj);
        if (this.e) {
            xVar = this.f;
        } else {
            xVar = new n(this.g, this.f, this.h.b);
        }
        xVar.b(cVar, obj2);
    }

    @Override // o0.h.c.a0.z.j.b
    public boolean c(Object obj) {
        return this.b && this.d.get(obj) != obj;
    }
}
