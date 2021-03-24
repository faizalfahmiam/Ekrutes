package defpackage;

import com.csdev.ekrutes.data.model.ProvKot;
import com.csdev.ekrutes.generalui.list.ListActivity;
import java.util.List;
import n0.z.c.i;
import s0.o.p;

/* renamed from: i0  reason: default package */
/* compiled from: java-style lambda group */
public final class i0<T> implements p<List<? extends ProvKot>> {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public i0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public final void a(List<? extends ProvKot> list) {
        int i = this.a;
        if (i == 0) {
            List<? extends ProvKot> list2 = list;
            i.b(list2, "it");
            if (!list2.isEmpty()) {
                ListActivity.A((ListActivity) this.b, list2);
            }
        } else if (i == 1) {
            List<? extends ProvKot> list3 = list;
            i.b(list3, "it");
            if (!list3.isEmpty()) {
                ListActivity.A((ListActivity) this.b, list3);
            }
        } else if (i == 2) {
            List<? extends ProvKot> list4 = list;
            i.b(list4, "it");
            if (!list4.isEmpty()) {
                ListActivity.A((ListActivity) this.b, list4);
            }
        } else {
            throw null;
        }
    }
}
