package m0.h.b.h.e.m.x;

import android.util.JsonReader;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import m0.h.b.h.e.m.x.h;
import m0.h.b.j.a;

public final /* synthetic */ class c implements h.a {
    public static final c a = new c();

    @Override // m0.h.b.h.e.m.x.h.a
    public Object a(JsonReader jsonReader) {
        a aVar = h.a;
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("key")) {
                str = jsonReader.nextString();
                Objects.requireNonNull(str, "Null key");
            } else if (!nextName.equals("value")) {
                jsonReader.skipValue();
            } else {
                str2 = jsonReader.nextString();
                Objects.requireNonNull(str2, "Null value");
            }
        }
        jsonReader.endObject();
        String str3 = str == null ? " key" : BuildConfig.FLAVOR;
        if (str2 == null) {
            str3 = m0.b.a.a.a.h(str3, " value");
        }
        if (str3.isEmpty()) {
            return new m0.h.b.h.e.m.c(str, str2, null);
        }
        throw new IllegalStateException(m0.b.a.a.a.h("Missing required properties:", str3));
    }
}
