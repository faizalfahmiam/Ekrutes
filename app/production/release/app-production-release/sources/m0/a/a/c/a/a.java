package m0.a.a.c.a;

import android.content.Intent;
import com.csdev.ekrutes.generalui.list.ListActivity;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;

public final class a extends j implements p<String, String, t> {
    public final /* synthetic */ ListActivity g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(ListActivity listActivity) {
        super(2);
        this.g = listActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public t h(String str, String str2) {
        String str3 = str;
        String str4 = str2;
        if (str3 == null) {
            i.f("text");
            throw null;
        } else if (str4 != null) {
            Intent intent = new Intent();
            intent.putExtra("text", str3);
            intent.putExtra("id", Integer.parseInt(str4));
            this.g.setResult(-1, intent);
            this.g.finish();
            return t.a;
        } else {
            i.f("id");
            throw null;
        }
    }
}
