package o0.h.b.h.e.m.x;

import android.util.Base64;
import android.util.JsonReader;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Objects;
import o0.h.b.h.e.m.b;
import o0.h.b.h.e.m.f;
import o0.h.b.h.e.m.g;
import o0.h.b.h.e.m.i;
import o0.h.b.h.e.m.n;
import o0.h.b.h.e.m.q;
import o0.h.b.h.e.m.t;
import o0.h.b.h.e.m.u;
import o0.h.b.h.e.m.v;
import o0.h.b.h.e.m.w;
import o0.h.b.j.i.d;
import o0.h.b.j.i.e;

public class h {
    public static final o0.h.b.j.a a;

    public interface a<T> {
        T a(JsonReader jsonReader);
    }

    static {
        e eVar = new e();
        ((o0.h.b.h.e.m.a) o0.h.b.h.e.m.a.a).a(eVar);
        eVar.d = true;
        a = new d(eVar);
    }

    public static <T> w<T> a(JsonReader jsonReader, a<T> aVar) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(aVar.a(jsonReader));
        }
        jsonReader.endArray();
        return new w<>(arrayList);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:231:0x00d1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:237:0x00d1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: o0.h.b.h.e.m.s$a */
    /* JADX DEBUG: Multi-variable search result rejected for r11v1, resolved type: o0.h.b.h.e.m.w */
    /* JADX DEBUG: Multi-variable search result rejected for r11v2, resolved type: o0.h.b.h.e.m.w */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: java.lang.Integer */
    /* JADX DEBUG: Multi-variable search result rejected for r11v3, resolved type: o0.h.b.h.e.m.w */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [o0.h.b.h.e.m.s$a] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Integer] */
    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x01e9  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0209  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static o0.h.b.h.e.m.v.d.AbstractC0093d b(android.util.JsonReader r26) {
        /*
        // Method dump skipped, instructions count: 1052
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.b.h.e.m.x.h.b(android.util.JsonReader):o0.h.b.h.e.m.v$d$d");
    }

    public static v.d.AbstractC0093d.a.b.AbstractC0096b c(JsonReader jsonReader) {
        jsonReader.beginObject();
        Integer num = null;
        String str = null;
        String str2 = null;
        w wVar = null;
        v.d.AbstractC0093d.a.b.AbstractC0096b bVar = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -1266514778:
                    if (nextName.equals("frames")) {
                        c = 0;
                        break;
                    }
                    break;
                case -934964668:
                    if (nextName.equals("reason")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3575610:
                    if (nextName.equals("type")) {
                        c = 2;
                        break;
                    }
                    break;
                case 91997906:
                    if (nextName.equals("causedBy")) {
                        c = 3;
                        break;
                    }
                    break;
                case 581754413:
                    if (nextName.equals("overflowCount")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    wVar = a(jsonReader, f.a);
                    break;
                case 1:
                    str2 = jsonReader.nextString();
                    break;
                case 2:
                    str = jsonReader.nextString();
                    Objects.requireNonNull(str, "Null type");
                    break;
                case 3:
                    bVar = c(jsonReader);
                    break;
                case 4:
                    num = Integer.valueOf(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        String str3 = str == null ? " type" : BuildConfig.FLAVOR;
        if (wVar == null) {
            str3 = o0.b.a.a.a.h(str3, " frames");
        }
        if (num == null) {
            str3 = o0.b.a.a.a.h(str3, " overflowCount");
        }
        if (str3.isEmpty()) {
            return new n(str, str2, wVar, bVar, num.intValue(), null);
        }
        throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str3));
    }

    public static v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a d(JsonReader jsonReader) {
        q.b bVar = new q.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -1019779949:
                    if (nextName.equals("offset")) {
                        c = 0;
                        break;
                    }
                    break;
                case -887523944:
                    if (nextName.equals("symbol")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3571:
                    if (nextName.equals("pc")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3143036:
                    if (nextName.equals("file")) {
                        c = 3;
                        break;
                    }
                    break;
                case 2125650548:
                    if (nextName.equals("importance")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    bVar.d = Long.valueOf(jsonReader.nextLong());
                    break;
                case 1:
                    String nextString = jsonReader.nextString();
                    Objects.requireNonNull(nextString, "Null symbol");
                    bVar.b = nextString;
                    break;
                case 2:
                    bVar.a = Long.valueOf(jsonReader.nextLong());
                    break;
                case 3:
                    bVar.c = jsonReader.nextString();
                    break;
                case 4:
                    bVar.e = Integer.valueOf(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVar.a();
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public static v e(JsonReader jsonReader) {
        char c;
        char c2;
        String str;
        char c3;
        char c4;
        String str2;
        char c5;
        String str3;
        Charset charset = v.a;
        b.C0091b bVar = new b.C0091b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName.hashCode()) {
                case -2118372775:
                    if (nextName.equals("ndkPayload")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1962630338:
                    if (nextName.equals("sdkVersion")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -911706486:
                    if (nextName.equals("buildVersion")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 344431858:
                    if (nextName.equals("gmpAppId")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 719853845:
                    if (nextName.equals("installationUuid")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1874684019:
                    if (nextName.equals("platform")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1975623094:
                    if (nextName.equals("displayVersion")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 1984987798:
                    if (nextName.equals("session")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            String str4 = BuildConfig.FLAVOR;
            switch (c) {
                case 0:
                    jsonReader.beginObject();
                    String str5 = null;
                    w wVar = null;
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.hashCode();
                        if (nextName2.equals("files")) {
                            wVar = a(jsonReader, b.a);
                        } else if (!nextName2.equals("orgId")) {
                            jsonReader.skipValue();
                        } else {
                            str5 = jsonReader.nextString();
                        }
                    }
                    jsonReader.endObject();
                    String str6 = wVar == null ? " files" : str4;
                    if (str6.isEmpty()) {
                        bVar.h = new o0.h.b.h.e.m.d(wVar, str5, null);
                        break;
                    } else {
                        throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str6));
                    }
                case 1:
                    String nextString = jsonReader.nextString();
                    Objects.requireNonNull(nextString, "Null sdkVersion");
                    bVar.a = nextString;
                    break;
                case 2:
                    String nextString2 = jsonReader.nextString();
                    Objects.requireNonNull(nextString2, "Null buildVersion");
                    bVar.e = nextString2;
                    break;
                case 3:
                    String nextString3 = jsonReader.nextString();
                    Objects.requireNonNull(nextString3, "Null gmpAppId");
                    bVar.b = nextString3;
                    break;
                case 4:
                    String nextString4 = jsonReader.nextString();
                    Objects.requireNonNull(nextString4, "Null installationUuid");
                    bVar.d = nextString4;
                    break;
                case 5:
                    bVar.c = Integer.valueOf(jsonReader.nextInt());
                    break;
                case 6:
                    String nextString5 = jsonReader.nextString();
                    Objects.requireNonNull(nextString5, "Null displayVersion");
                    bVar.f = nextString5;
                    break;
                case 7:
                    f.b bVar2 = new f.b();
                    bVar2.b(false);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.hashCode();
                        switch (nextName3.hashCode()) {
                            case -2128794476:
                                if (nextName3.equals("startedAt")) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1618432855:
                                if (nextName3.equals("identifier")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1606742899:
                                if (nextName3.equals("endedAt")) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1335157162:
                                if (nextName3.equals("device")) {
                                    c2 = 3;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1291329255:
                                if (nextName3.equals("events")) {
                                    c2 = 4;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 3556:
                                if (nextName3.equals("os")) {
                                    c2 = 5;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 96801:
                                if (nextName3.equals("app")) {
                                    c2 = 6;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 3599307:
                                if (nextName3.equals("user")) {
                                    c2 = 7;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 286956243:
                                if (nextName3.equals("generator")) {
                                    c2 = '\b';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1025385094:
                                if (nextName3.equals("crashed")) {
                                    c2 = '\t';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 2047016109:
                                if (nextName3.equals("generatorType")) {
                                    c2 = '\n';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            default:
                                c2 = 65535;
                                break;
                        }
                        switch (c2) {
                            case 0:
                                str = str4;
                                bVar2.c = Long.valueOf(jsonReader.nextLong());
                                break;
                            case 1:
                                str = str4;
                                bVar2.b = new String(Base64.decode(jsonReader.nextString(), 2), v.a);
                                break;
                            case 2:
                                str = str4;
                                bVar2.d = Long.valueOf(jsonReader.nextLong());
                                break;
                            case 3:
                                str = str4;
                                i.b bVar3 = new i.b();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName4 = jsonReader.nextName();
                                    nextName4.hashCode();
                                    switch (nextName4.hashCode()) {
                                        case -1981332476:
                                            if (nextName4.equals("simulator")) {
                                                c3 = 0;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -1969347631:
                                            if (nextName4.equals("manufacturer")) {
                                                c3 = 1;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 112670:
                                            if (nextName4.equals("ram")) {
                                                c3 = 2;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 3002454:
                                            if (nextName4.equals("arch")) {
                                                c3 = 3;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 81784169:
                                            if (nextName4.equals("diskSpace")) {
                                                c3 = 4;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 94848180:
                                            if (nextName4.equals("cores")) {
                                                c3 = 5;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 104069929:
                                            if (nextName4.equals("model")) {
                                                c3 = 6;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 109757585:
                                            if (nextName4.equals("state")) {
                                                c3 = 7;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 2078953423:
                                            if (nextName4.equals("modelClass")) {
                                                c3 = '\b';
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        default:
                                            c3 = 65535;
                                            break;
                                    }
                                    switch (c3) {
                                        case 0:
                                            bVar3.f = Boolean.valueOf(jsonReader.nextBoolean());
                                            break;
                                        case 1:
                                            String nextString6 = jsonReader.nextString();
                                            Objects.requireNonNull(nextString6, "Null manufacturer");
                                            bVar3.h = nextString6;
                                            break;
                                        case 2:
                                            bVar3.d = Long.valueOf(jsonReader.nextLong());
                                            break;
                                        case 3:
                                            bVar3.a = Integer.valueOf(jsonReader.nextInt());
                                            break;
                                        case 4:
                                            bVar3.e = Long.valueOf(jsonReader.nextLong());
                                            break;
                                        case 5:
                                            bVar3.c = Integer.valueOf(jsonReader.nextInt());
                                            break;
                                        case 6:
                                            String nextString7 = jsonReader.nextString();
                                            Objects.requireNonNull(nextString7, "Null model");
                                            bVar3.b = nextString7;
                                            break;
                                        case 7:
                                            bVar3.g = Integer.valueOf(jsonReader.nextInt());
                                            break;
                                        case '\b':
                                            String nextString8 = jsonReader.nextString();
                                            Objects.requireNonNull(nextString8, "Null modelClass");
                                            bVar3.i = nextString8;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                bVar2.i = bVar3.a();
                                break;
                            case 4:
                                str = str4;
                                bVar2.j = a(jsonReader, a.a);
                                break;
                            case 5:
                                str = str4;
                                jsonReader.beginObject();
                                Boolean bool = null;
                                Integer num = null;
                                String str7 = null;
                                String str8 = null;
                                while (jsonReader.hasNext()) {
                                    String nextName5 = jsonReader.nextName();
                                    nextName5.hashCode();
                                    switch (nextName5.hashCode()) {
                                        case -911706486:
                                            if (nextName5.equals("buildVersion")) {
                                                c4 = 0;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case -293026577:
                                            if (nextName5.equals("jailbroken")) {
                                                c4 = 1;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case 351608024:
                                            if (nextName5.equals("version")) {
                                                c4 = 2;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case 1874684019:
                                            if (nextName5.equals("platform")) {
                                                c4 = 3;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        default:
                                            c4 = 65535;
                                            break;
                                    }
                                    if (c4 == 0) {
                                        String nextString9 = jsonReader.nextString();
                                        Objects.requireNonNull(nextString9, "Null buildVersion");
                                        str8 = nextString9;
                                    } else if (c4 == 1) {
                                        bool = Boolean.valueOf(jsonReader.nextBoolean());
                                    } else if (c4 == 2) {
                                        String nextString10 = jsonReader.nextString();
                                        Objects.requireNonNull(nextString10, "Null version");
                                        str7 = nextString10;
                                    } else if (c4 != 3) {
                                        jsonReader.skipValue();
                                    } else {
                                        num = Integer.valueOf(jsonReader.nextInt());
                                    }
                                }
                                jsonReader.endObject();
                                String str9 = num == null ? " platform" : str;
                                if (str7 == null) {
                                    str9 = o0.b.a.a.a.h(str9, " version");
                                }
                                if (str8 == null) {
                                    str9 = o0.b.a.a.a.h(str9, " buildVersion");
                                }
                                if (bool == null) {
                                    str9 = o0.b.a.a.a.h(str9, " jailbroken");
                                }
                                if (str9.isEmpty()) {
                                    bVar2.h = new t(num.intValue(), str7, str8, bool.booleanValue(), null);
                                    break;
                                } else {
                                    throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str9));
                                }
                            case 6:
                                jsonReader.beginObject();
                                String str10 = null;
                                String str11 = null;
                                String str12 = null;
                                String str13 = null;
                                while (jsonReader.hasNext()) {
                                    String nextName6 = jsonReader.nextName();
                                    nextName6.hashCode();
                                    switch (nextName6.hashCode()) {
                                        case -1618432855:
                                            if (nextName6.equals("identifier")) {
                                                c5 = 0;
                                                break;
                                            }
                                            c5 = 65535;
                                            break;
                                        case 351608024:
                                            if (nextName6.equals("version")) {
                                                c5 = 1;
                                                break;
                                            }
                                            c5 = 65535;
                                            break;
                                        case 719853845:
                                            if (nextName6.equals("installationUuid")) {
                                                c5 = 2;
                                                break;
                                            }
                                            c5 = 65535;
                                            break;
                                        case 1975623094:
                                            if (nextName6.equals("displayVersion")) {
                                                c5 = 3;
                                                break;
                                            }
                                            c5 = 65535;
                                            break;
                                        default:
                                            c5 = 65535;
                                            break;
                                    }
                                    if (c5 == 0) {
                                        String nextString11 = jsonReader.nextString();
                                        Objects.requireNonNull(nextString11, "Null identifier");
                                        str10 = nextString11;
                                    } else if (c5 == 1) {
                                        String nextString12 = jsonReader.nextString();
                                        Objects.requireNonNull(nextString12, "Null version");
                                        str11 = nextString12;
                                    } else if (c5 == 2) {
                                        str13 = jsonReader.nextString();
                                    } else if (c5 != 3) {
                                        jsonReader.skipValue();
                                    } else {
                                        str12 = jsonReader.nextString();
                                    }
                                    str4 = str4;
                                }
                                str = str4;
                                jsonReader.endObject();
                                if (str10 == null) {
                                    str2 = " identifier";
                                } else {
                                    str2 = str;
                                }
                                if (str11 == null) {
                                    str2 = o0.b.a.a.a.h(str2, " version");
                                }
                                if (str2.isEmpty()) {
                                    bVar2.f = new g(str10, str11, str12, null, str13, null);
                                    break;
                                } else {
                                    throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str2));
                                }
                            case 7:
                                jsonReader.beginObject();
                                String str14 = null;
                                while (jsonReader.hasNext()) {
                                    String nextName7 = jsonReader.nextName();
                                    nextName7.hashCode();
                                    if (!nextName7.equals("identifier")) {
                                        jsonReader.skipValue();
                                    } else {
                                        str14 = jsonReader.nextString();
                                        Objects.requireNonNull(str14, "Null identifier");
                                    }
                                }
                                jsonReader.endObject();
                                if (str14 == null) {
                                    str3 = " identifier";
                                } else {
                                    str3 = str4;
                                }
                                if (str3.isEmpty()) {
                                    bVar2.g = new u(str14, null);
                                    str = str4;
                                    break;
                                } else {
                                    throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str3));
                                }
                            case '\b':
                                String nextString13 = jsonReader.nextString();
                                Objects.requireNonNull(nextString13, "Null generator");
                                bVar2.a = nextString13;
                                str = str4;
                                break;
                            case '\t':
                                bVar2.b(jsonReader.nextBoolean());
                                str = str4;
                                break;
                            case '\n':
                                bVar2.k = Integer.valueOf(jsonReader.nextInt());
                                str = str4;
                                break;
                            default:
                                str = str4;
                                jsonReader.skipValue();
                                break;
                        }
                        str4 = str;
                    }
                    jsonReader.endObject();
                    bVar.g = bVar2.a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVar.a();
    }

    public v f(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                v e = e(jsonReader);
                jsonReader.close();
                return e;
            } catch (Throwable unused) {
            }
            throw th;
        } catch (IllegalStateException e2) {
            throw new IOException(e2);
        }
    }

    public String g(v vVar) {
        return ((d) a).a(vVar);
    }
}
