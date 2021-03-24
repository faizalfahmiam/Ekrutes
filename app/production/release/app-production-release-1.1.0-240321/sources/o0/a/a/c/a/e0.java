package o0.a.a.c.a;

import com.csdev.ekrutes.data.model.LevelStruktural;
import com.csdev.ekrutes.generalui.list.ListViewModel;
import o0.a.a.b.c.a;
import o0.a.a.e.g;
import o0.a.a.e.h.b;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class e0 extends j implements l<b<LevelStruktural>, t> {
    public final /* synthetic */ ListViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e0(ListViewModel listViewModel) {
        super(1);
        this.g = listViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(b<LevelStruktural> bVar) {
        g<a> gVar;
        a aVar;
        b<LevelStruktural> bVar2 = bVar;
        if (bVar2 != null) {
            if (bVar2.a) {
                this.g.f.i(bVar2.d);
                this.g.m.i(bVar2.c);
                gVar = this.g.d;
                aVar = a.g;
            } else {
                this.g.m.i(bVar2.c);
                gVar = this.g.d;
                aVar = a.h;
            }
            gVar.i(aVar);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
