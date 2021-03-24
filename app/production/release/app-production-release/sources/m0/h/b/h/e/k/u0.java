package m0.h.b.h.e.k;

import java.io.File;
import java.nio.charset.Charset;
import m0.b.a.a.a;
import org.json.JSONObject;

public class u0 {
    public final File a;

    static {
        Charset.forName("UTF-8");
    }

    public u0(File file) {
        this.a = file;
    }

    public static z0 b(String str) {
        JSONObject jSONObject = new JSONObject(str);
        z0 z0Var = new z0();
        String str2 = null;
        if (!jSONObject.isNull("userId")) {
            str2 = jSONObject.optString("userId", null);
        }
        if (str2 != null) {
            str2 = str2.trim();
            if (str2.length() > 1024) {
                str2 = str2.substring(0, 1024);
            }
        }
        z0Var.a = str2;
        return z0Var;
    }

    public File a(String str) {
        return new File(this.a, a.i(str, "user", ".meta"));
    }
}
