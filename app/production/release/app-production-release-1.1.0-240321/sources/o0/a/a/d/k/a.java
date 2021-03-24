package o0.a.a.d.k;

import android.content.Intent;
import com.csdev.ekrutes.data.model.ListEvent;
import com.csdev.ekrutes.industriui.detailevent.DetailEventActivity;
import com.csdev.ekrutes.industriui.listevent.ListEventActivity;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;

public final class a extends j implements p<ListEvent, Integer, t> {
    public final /* synthetic */ ListEventActivity g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(ListEventActivity listEventActivity) {
        super(2);
        this.g = listEventActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public t h(ListEvent listEvent, Integer num) {
        ListEvent listEvent2 = listEvent;
        num.intValue();
        if (listEvent2 != null) {
            Intent intent = new Intent(this.g, DetailEventActivity.class);
            intent.putExtra("idEvent", listEvent2.getIdEvent());
            this.g.startActivity(intent);
            return t.a;
        }
        i.f("event");
        throw null;
    }
}
