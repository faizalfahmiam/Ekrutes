package u0.s;

import android.content.Intent;
import android.net.Uri;
import o0.b.a.a.a;

public class i {
    public final Uri a;
    public final String b;
    public final String c;

    public i(Intent intent) {
        Uri data = intent.getData();
        String action = intent.getAction();
        String type = intent.getType();
        this.a = data;
        this.b = action;
        this.c = type;
    }

    public String toString() {
        StringBuilder v = a.v("NavDeepLinkRequest", "{");
        if (this.a != null) {
            v.append(" uri=");
            v.append(this.a.toString());
        }
        if (this.b != null) {
            v.append(" action=");
            v.append(this.b);
        }
        if (this.c != null) {
            v.append(" mimetype=");
            v.append(this.c);
        }
        v.append(" }");
        return v.toString();
    }
}
