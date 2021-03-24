package o0.h.b.h.e.m.x;

import android.util.Base64;
import android.util.JsonReader;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import o0.h.b.h.e.m.e;
import o0.h.b.h.e.m.x.h;
import o0.h.b.j.a;

public final /* synthetic */ class b implements h.a {
    public static final b a = new b();

    @Override // o0.h.b.h.e.m.x.h.a
    public Object a(JsonReader jsonReader) {
        a aVar = h.a;
        jsonReader.beginObject();
        String str = null;
        byte[] bArr = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("filename")) {
                str = jsonReader.nextString();
                Objects.requireNonNull(str, "Null filename");
            } else if (!nextName.equals("contents")) {
                jsonReader.skipValue();
            } else {
                bArr = Base64.decode(jsonReader.nextString(), 2);
                Objects.requireNonNull(bArr, "Null contents");
            }
        }
        jsonReader.endObject();
        String str2 = str == null ? " filename" : BuildConfig.FLAVOR;
        if (bArr == null) {
            str2 = o0.b.a.a.a.h(str2, " contents");
        }
        if (str2.isEmpty()) {
            return new e(str, bArr, null);
        }
        throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str2));
    }
}
