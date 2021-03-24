package n0.d0;

import com.karumi.dexter.BuildConfig;
import java.util.List;
import java.util.regex.Matcher;
import n0.v.b;
import n0.z.c.i;

public final class c {
    public List<String> a;
    public final Matcher b;

    public static final class a extends b<String> {
        public final /* synthetic */ c f;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(c cVar) {
            this.f = cVar;
        }

        @Override // n0.v.a
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return super.contains((String) obj);
            }
            return false;
        }

        @Override // n0.v.a
        public int f() {
            return this.f.b.groupCount() + 1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.List, n0.v.b
        public String get(int i) {
            String group = this.f.b.group(i);
            return group != null ? group : BuildConfig.FLAVOR;
        }

        @Override // n0.v.b
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return super.indexOf((String) obj);
            }
            return -1;
        }

        @Override // n0.v.b
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return super.lastIndexOf((String) obj);
            }
            return -1;
        }
    }

    public c(Matcher matcher, CharSequence charSequence) {
        if (charSequence != null) {
            this.b = matcher;
        } else {
            i.f("input");
            throw null;
        }
    }

    public List<String> a() {
        if (this.a == null) {
            this.a = new a(this);
        }
        List<String> list = this.a;
        if (list != null) {
            return list;
        }
        i.e();
        throw null;
    }
}
