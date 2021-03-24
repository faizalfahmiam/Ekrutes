package m0.h.c.a0.z;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.ConcurrentModificationException;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import m0.h.c.a0.s;

public final class o {
    public static final m0.h.c.x<String> A;
    public static final m0.h.c.x<BigDecimal> B = new h();
    public static final m0.h.c.x<BigInteger> C = new i();
    public static final m0.h.c.y D;
    public static final m0.h.c.x<StringBuilder> E;
    public static final m0.h.c.y F;
    public static final m0.h.c.x<StringBuffer> G;
    public static final m0.h.c.y H;
    public static final m0.h.c.x<URL> I;
    public static final m0.h.c.y J;
    public static final m0.h.c.x<URI> K;
    public static final m0.h.c.y L;
    public static final m0.h.c.x<InetAddress> M;
    public static final m0.h.c.y N;
    public static final m0.h.c.x<UUID> O;
    public static final m0.h.c.y P;
    public static final m0.h.c.x<Currency> Q;
    public static final m0.h.c.y R;
    public static final m0.h.c.y S = new r();
    public static final m0.h.c.x<Calendar> T;
    public static final m0.h.c.y U;
    public static final m0.h.c.x<Locale> V;
    public static final m0.h.c.y W;
    public static final m0.h.c.x<m0.h.c.n> X;
    public static final m0.h.c.y Y;
    public static final m0.h.c.y Z = new w();
    public static final m0.h.c.x<Class> a;
    public static final m0.h.c.y b;
    public static final m0.h.c.x<BitSet> c;
    public static final m0.h.c.y d;
    public static final m0.h.c.x<Boolean> e;
    public static final m0.h.c.x<Boolean> f = new y();
    public static final m0.h.c.y g;
    public static final m0.h.c.x<Number> h;
    public static final m0.h.c.y i;
    public static final m0.h.c.x<Number> j;
    public static final m0.h.c.y k;
    public static final m0.h.c.x<Number> l;
    public static final m0.h.c.y m;
    public static final m0.h.c.x<AtomicInteger> n;
    public static final m0.h.c.y o;
    public static final m0.h.c.x<AtomicBoolean> p;
    public static final m0.h.c.y q;
    public static final m0.h.c.x<AtomicIntegerArray> r;
    public static final m0.h.c.y s;
    public static final m0.h.c.x<Number> t = new b();
    public static final m0.h.c.x<Number> u = new c();
    public static final m0.h.c.x<Number> v = new d();
    public static final m0.h.c.x<Number> w;
    public static final m0.h.c.y x;
    public static final m0.h.c.x<Character> y;
    public static final m0.h.c.y z;

    public class a extends m0.h.c.x<AtomicIntegerArray> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public AtomicIntegerArray a(m0.h.c.c0.a aVar) {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.N()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.Y()));
                } catch (NumberFormatException e) {
                    throw new m0.h.c.v(e);
                }
            }
            aVar.i();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, AtomicIntegerArray atomicIntegerArray) {
            AtomicIntegerArray atomicIntegerArray2 = atomicIntegerArray;
            cVar.f();
            int length = atomicIntegerArray2.length();
            for (int i = 0; i < length; i++) {
                cVar.Y((long) atomicIntegerArray2.get(i));
            }
            cVar.i();
        }
    }

    public class a0 extends m0.h.c.x<Number> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public Number a(m0.h.c.c0.a aVar) {
            if (aVar.g0() == m0.h.c.c0.b.NULL) {
                aVar.c0();
                return null;
            }
            try {
                return Short.valueOf((short) aVar.Y());
            } catch (NumberFormatException e) {
                throw new m0.h.c.v(e);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Number number) {
            cVar.a0(number);
        }
    }

    public class b extends m0.h.c.x<Number> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public Number a(m0.h.c.c0.a aVar) {
            if (aVar.g0() == m0.h.c.c0.b.NULL) {
                aVar.c0();
                return null;
            }
            try {
                return Long.valueOf(aVar.Z());
            } catch (NumberFormatException e) {
                throw new m0.h.c.v(e);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Number number) {
            cVar.a0(number);
        }
    }

    public class b0 extends m0.h.c.x<Number> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public Number a(m0.h.c.c0.a aVar) {
            if (aVar.g0() == m0.h.c.c0.b.NULL) {
                aVar.c0();
                return null;
            }
            try {
                return Integer.valueOf(aVar.Y());
            } catch (NumberFormatException e) {
                throw new m0.h.c.v(e);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Number number) {
            cVar.a0(number);
        }
    }

    public class c extends m0.h.c.x<Number> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public Number a(m0.h.c.c0.a aVar) {
            if (aVar.g0() != m0.h.c.c0.b.NULL) {
                return Float.valueOf((float) aVar.X());
            }
            aVar.c0();
            return null;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Number number) {
            cVar.a0(number);
        }
    }

    public class c0 extends m0.h.c.x<AtomicInteger> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public AtomicInteger a(m0.h.c.c0.a aVar) {
            try {
                return new AtomicInteger(aVar.Y());
            } catch (NumberFormatException e) {
                throw new m0.h.c.v(e);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, AtomicInteger atomicInteger) {
            cVar.Y((long) atomicInteger.get());
        }
    }

    public class d extends m0.h.c.x<Number> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public Number a(m0.h.c.c0.a aVar) {
            if (aVar.g0() != m0.h.c.c0.b.NULL) {
                return Double.valueOf(aVar.X());
            }
            aVar.c0();
            return null;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Number number) {
            cVar.a0(number);
        }
    }

    public class d0 extends m0.h.c.x<AtomicBoolean> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public AtomicBoolean a(m0.h.c.c0.a aVar) {
            return new AtomicBoolean(aVar.W());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, AtomicBoolean atomicBoolean) {
            cVar.c0(atomicBoolean.get());
        }
    }

    public class e extends m0.h.c.x<Number> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public Number a(m0.h.c.c0.a aVar) {
            m0.h.c.c0.b g0 = aVar.g0();
            int ordinal = g0.ordinal();
            if (ordinal == 5 || ordinal == 6) {
                return new m0.h.c.a0.r(aVar.e0());
            }
            if (ordinal == 8) {
                aVar.c0();
                return null;
            }
            throw new m0.h.c.v("Expecting number, got: " + g0);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Number number) {
            cVar.a0(number);
        }
    }

    public static final class e0<T extends Enum<T>> extends m0.h.c.x<T> {
        public final Map<String, T> a = new HashMap();
        public final Map<T, String> b = new HashMap();

        public e0(Class<T> cls) {
            try {
                T[] enumConstants = cls.getEnumConstants();
                for (T t : enumConstants) {
                    String name = t.name();
                    m0.h.c.z.b bVar = (m0.h.c.z.b) cls.getField(name).getAnnotation(m0.h.c.z.b.class);
                    if (bVar != null) {
                        name = bVar.value();
                        for (String str : bVar.alternate()) {
                            this.a.put(str, t);
                        }
                    }
                    this.a.put(name, t);
                    this.b.put(t, name);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        @Override // m0.h.c.x
        public Object a(m0.h.c.c0.a aVar) {
            if (aVar.g0() != m0.h.c.c0.b.NULL) {
                return this.a.get(aVar.e0());
            }
            aVar.c0();
            return null;
        }

        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Object obj) {
            Enum r3 = (Enum) obj;
            cVar.b0(r3 == null ? null : this.b.get(r3));
        }
    }

    public class f extends m0.h.c.x<Character> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public Character a(m0.h.c.c0.a aVar) {
            if (aVar.g0() == m0.h.c.c0.b.NULL) {
                aVar.c0();
                return null;
            }
            String e0 = aVar.e0();
            if (e0.length() == 1) {
                return Character.valueOf(e0.charAt(0));
            }
            throw new m0.h.c.v(m0.b.a.a.a.h("Expecting character, got: ", e0));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Character ch) {
            Character ch2 = ch;
            cVar.b0(ch2 == null ? null : String.valueOf(ch2));
        }
    }

    public class g extends m0.h.c.x<String> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public String a(m0.h.c.c0.a aVar) {
            m0.h.c.c0.b g0 = aVar.g0();
            if (g0 != m0.h.c.c0.b.NULL) {
                return g0 == m0.h.c.c0.b.BOOLEAN ? Boolean.toString(aVar.W()) : aVar.e0();
            }
            aVar.c0();
            return null;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, String str) {
            cVar.b0(str);
        }
    }

    public class h extends m0.h.c.x<BigDecimal> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public BigDecimal a(m0.h.c.c0.a aVar) {
            if (aVar.g0() == m0.h.c.c0.b.NULL) {
                aVar.c0();
                return null;
            }
            try {
                return new BigDecimal(aVar.e0());
            } catch (NumberFormatException e) {
                throw new m0.h.c.v(e);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, BigDecimal bigDecimal) {
            cVar.a0(bigDecimal);
        }
    }

    public class i extends m0.h.c.x<BigInteger> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public BigInteger a(m0.h.c.c0.a aVar) {
            if (aVar.g0() == m0.h.c.c0.b.NULL) {
                aVar.c0();
                return null;
            }
            try {
                return new BigInteger(aVar.e0());
            } catch (NumberFormatException e) {
                throw new m0.h.c.v(e);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, BigInteger bigInteger) {
            cVar.a0(bigInteger);
        }
    }

    public class j extends m0.h.c.x<StringBuilder> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public StringBuilder a(m0.h.c.c0.a aVar) {
            if (aVar.g0() != m0.h.c.c0.b.NULL) {
                return new StringBuilder(aVar.e0());
            }
            aVar.c0();
            return null;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, StringBuilder sb) {
            StringBuilder sb2 = sb;
            cVar.b0(sb2 == null ? null : sb2.toString());
        }
    }

    public class k extends m0.h.c.x<Class> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public Class a(m0.h.c.c0.a aVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Class cls) {
            StringBuilder s = m0.b.a.a.a.s("Attempted to serialize java.lang.Class: ");
            s.append(cls.getName());
            s.append(". Forgot to register a type adapter?");
            throw new UnsupportedOperationException(s.toString());
        }
    }

    public class l extends m0.h.c.x<StringBuffer> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public StringBuffer a(m0.h.c.c0.a aVar) {
            if (aVar.g0() != m0.h.c.c0.b.NULL) {
                return new StringBuffer(aVar.e0());
            }
            aVar.c0();
            return null;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, StringBuffer stringBuffer) {
            StringBuffer stringBuffer2 = stringBuffer;
            cVar.b0(stringBuffer2 == null ? null : stringBuffer2.toString());
        }
    }

    public class m extends m0.h.c.x<URL> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public URL a(m0.h.c.c0.a aVar) {
            if (aVar.g0() == m0.h.c.c0.b.NULL) {
                aVar.c0();
                return null;
            }
            String e0 = aVar.e0();
            if ("null".equals(e0)) {
                return null;
            }
            return new URL(e0);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, URL url) {
            URL url2 = url;
            cVar.b0(url2 == null ? null : url2.toExternalForm());
        }
    }

    public class n extends m0.h.c.x<URI> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public URI a(m0.h.c.c0.a aVar) {
            if (aVar.g0() == m0.h.c.c0.b.NULL) {
                aVar.c0();
                return null;
            }
            try {
                String e0 = aVar.e0();
                if ("null".equals(e0)) {
                    return null;
                }
                return new URI(e0);
            } catch (URISyntaxException e) {
                throw new m0.h.c.o(e);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, URI uri) {
            URI uri2 = uri;
            cVar.b0(uri2 == null ? null : uri2.toASCIIString());
        }
    }

    /* renamed from: m0.h.c.a0.z.o$o  reason: collision with other inner class name */
    public class C0094o extends m0.h.c.x<InetAddress> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public InetAddress a(m0.h.c.c0.a aVar) {
            if (aVar.g0() != m0.h.c.c0.b.NULL) {
                return InetAddress.getByName(aVar.e0());
            }
            aVar.c0();
            return null;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, InetAddress inetAddress) {
            InetAddress inetAddress2 = inetAddress;
            cVar.b0(inetAddress2 == null ? null : inetAddress2.getHostAddress());
        }
    }

    public class p extends m0.h.c.x<UUID> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public UUID a(m0.h.c.c0.a aVar) {
            if (aVar.g0() != m0.h.c.c0.b.NULL) {
                return UUID.fromString(aVar.e0());
            }
            aVar.c0();
            return null;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, UUID uuid) {
            UUID uuid2 = uuid;
            cVar.b0(uuid2 == null ? null : uuid2.toString());
        }
    }

    public class q extends m0.h.c.x<Currency> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public Currency a(m0.h.c.c0.a aVar) {
            return Currency.getInstance(aVar.e0());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Currency currency) {
            cVar.b0(currency.getCurrencyCode());
        }
    }

    public class r implements m0.h.c.y {

        public class a extends m0.h.c.x<Timestamp> {
            public final /* synthetic */ m0.h.c.x a;

            public a(r rVar, m0.h.c.x xVar) {
                this.a = xVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // m0.h.c.x
            public Timestamp a(m0.h.c.c0.a aVar) {
                Date date = (Date) this.a.a(aVar);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
            @Override // m0.h.c.x
            public void b(m0.h.c.c0.c cVar, Timestamp timestamp) {
                this.a.b(cVar, timestamp);
            }
        }

        @Override // m0.h.c.y
        public <T> m0.h.c.x<T> b(m0.h.c.i iVar, m0.h.c.b0.a<T> aVar) {
            if (aVar.a != Timestamp.class) {
                return null;
            }
            Objects.requireNonNull(iVar);
            return new a(this, iVar.b(new m0.h.c.b0.a<>(Date.class)));
        }
    }

    public class s extends m0.h.c.x<Calendar> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public Calendar a(m0.h.c.c0.a aVar) {
            if (aVar.g0() == m0.h.c.c0.b.NULL) {
                aVar.c0();
                return null;
            }
            aVar.f();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (aVar.g0() != m0.h.c.c0.b.END_OBJECT) {
                String a0 = aVar.a0();
                int Y = aVar.Y();
                if ("year".equals(a0)) {
                    i = Y;
                } else if ("month".equals(a0)) {
                    i2 = Y;
                } else if ("dayOfMonth".equals(a0)) {
                    i3 = Y;
                } else if ("hourOfDay".equals(a0)) {
                    i4 = Y;
                } else if ("minute".equals(a0)) {
                    i5 = Y;
                } else if ("second".equals(a0)) {
                    i6 = Y;
                }
            }
            aVar.l();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Calendar calendar) {
            Calendar calendar2 = calendar;
            if (calendar2 == null) {
                cVar.N();
                return;
            }
            cVar.g();
            cVar.u("year");
            cVar.Y((long) calendar2.get(1));
            cVar.u("month");
            cVar.Y((long) calendar2.get(2));
            cVar.u("dayOfMonth");
            cVar.Y((long) calendar2.get(5));
            cVar.u("hourOfDay");
            cVar.Y((long) calendar2.get(11));
            cVar.u("minute");
            cVar.Y((long) calendar2.get(12));
            cVar.u("second");
            cVar.Y((long) calendar2.get(13));
            cVar.l();
        }
    }

    public class t extends m0.h.c.x<Locale> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public Locale a(m0.h.c.c0.a aVar) {
            Locale locale;
            String str = null;
            if (aVar.g0() == m0.h.c.c0.b.NULL) {
                aVar.c0();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.e0(), "_");
            String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (stringTokenizer.hasMoreElements()) {
                str = stringTokenizer.nextToken();
            }
            if (nextToken2 == null && str == null) {
                return new Locale(nextToken);
            }
            if (str != null) {
                locale = new Locale(nextToken, nextToken2, str);
            }
            return locale;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Locale locale) {
            Locale locale2 = locale;
            cVar.b0(locale2 == null ? null : locale2.toString());
        }
    }

    public class u extends m0.h.c.x<m0.h.c.n> {
        /* renamed from: c */
        public m0.h.c.n a(m0.h.c.c0.a aVar) {
            m0.h.c.p pVar = m0.h.c.p.a;
            int ordinal = aVar.g0().ordinal();
            if (ordinal == 0) {
                m0.h.c.k kVar = new m0.h.c.k();
                aVar.a();
                while (aVar.N()) {
                    kVar.f.add(a(aVar));
                }
                aVar.i();
                return kVar;
            } else if (ordinal == 2) {
                m0.h.c.q qVar = new m0.h.c.q();
                aVar.f();
                while (aVar.N()) {
                    qVar.a.put(aVar.a0(), a(aVar));
                }
                aVar.l();
                return qVar;
            } else if (ordinal == 5) {
                return new m0.h.c.s(aVar.e0());
            } else {
                if (ordinal == 6) {
                    return new m0.h.c.s(new m0.h.c.a0.r(aVar.e0()));
                }
                if (ordinal == 7) {
                    return new m0.h.c.s(Boolean.valueOf(aVar.W()));
                }
                if (ordinal == 8) {
                    aVar.c0();
                    return pVar;
                }
                throw new IllegalArgumentException();
            }
        }

        /* renamed from: d */
        public void b(m0.h.c.c0.c cVar, m0.h.c.n nVar) {
            if (nVar == null || (nVar instanceof m0.h.c.p)) {
                cVar.N();
            } else if (nVar instanceof m0.h.c.s) {
                m0.h.c.s f = nVar.f();
                Object obj = f.a;
                if (obj instanceof Number) {
                    cVar.a0(f.h());
                } else if (obj instanceof Boolean) {
                    cVar.c0(f.g());
                } else {
                    cVar.b0(f.i());
                }
            } else {
                boolean z = nVar instanceof m0.h.c.k;
                if (z) {
                    cVar.f();
                    if (z) {
                        Iterator<m0.h.c.n> it = ((m0.h.c.k) nVar).iterator();
                        while (it.hasNext()) {
                            b(cVar, it.next());
                        }
                        cVar.i();
                        return;
                    }
                    throw new IllegalStateException("Not a JSON Array: " + nVar);
                }
                boolean z2 = nVar instanceof m0.h.c.q;
                if (z2) {
                    cVar.g();
                    if (z2) {
                        m0.h.c.a0.s sVar = m0.h.c.a0.s.this;
                        s.e<K, V> eVar = sVar.j.i;
                        int i = sVar.i;
                        while (true) {
                            s.e<K, V> eVar2 = sVar.j;
                            if (!(eVar != eVar2)) {
                                cVar.l();
                                return;
                            } else if (eVar == eVar2) {
                                throw new NoSuchElementException();
                            } else if (sVar.i == i) {
                                s.e<K, V> eVar3 = eVar.i;
                                cVar.u(eVar.k);
                                b(cVar, eVar.l);
                                eVar = eVar3;
                            } else {
                                throw new ConcurrentModificationException();
                            }
                        }
                    } else {
                        throw new IllegalStateException("Not a JSON Object: " + nVar);
                    }
                } else {
                    StringBuilder s = m0.b.a.a.a.s("Couldn't write ");
                    s.append(nVar.getClass());
                    throw new IllegalArgumentException(s.toString());
                }
            }
        }
    }

    public class v extends m0.h.c.x<BitSet> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x003e, code lost:
            if (r6.Y() != 0) goto L_0x004b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0049, code lost:
            if (java.lang.Integer.parseInt(r1) != 0) goto L_0x004b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x004d, code lost:
            r1 = false;
         */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x0050  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0053 A[SYNTHETIC] */
        @Override // m0.h.c.x
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.util.BitSet a(m0.h.c.c0.a r6) {
            /*
            // Method dump skipped, instructions count: 106
            */
            throw new UnsupportedOperationException("Method not decompiled: m0.h.c.a0.z.o.v.a(m0.h.c.c0.a):java.lang.Object");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, BitSet bitSet) {
            BitSet bitSet2 = bitSet;
            cVar.f();
            int length = bitSet2.length();
            for (int i = 0; i < length; i++) {
                cVar.Y(bitSet2.get(i) ? 1 : 0);
            }
            cVar.i();
        }
    }

    public class w implements m0.h.c.y {
        @Override // m0.h.c.y
        public <T> m0.h.c.x<T> b(m0.h.c.i iVar, m0.h.c.b0.a<T> aVar) {
            Class<? super T> cls = aVar.a;
            if (!Enum.class.isAssignableFrom(cls) || cls == Enum.class) {
                return null;
            }
            if (!cls.isEnum()) {
                cls = cls.getSuperclass();
            }
            return new e0(cls);
        }
    }

    public class x extends m0.h.c.x<Boolean> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public Boolean a(m0.h.c.c0.a aVar) {
            m0.h.c.c0.b g0 = aVar.g0();
            if (g0 == m0.h.c.c0.b.NULL) {
                aVar.c0();
                return null;
            }
            return Boolean.valueOf(g0 == m0.h.c.c0.b.STRING ? Boolean.parseBoolean(aVar.e0()) : aVar.W());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Boolean bool) {
            cVar.Z(bool);
        }
    }

    public class y extends m0.h.c.x<Boolean> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public Boolean a(m0.h.c.c0.a aVar) {
            if (aVar.g0() != m0.h.c.c0.b.NULL) {
                return Boolean.valueOf(aVar.e0());
            }
            aVar.c0();
            return null;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Boolean bool) {
            Boolean bool2 = bool;
            cVar.b0(bool2 == null ? "null" : bool2.toString());
        }
    }

    public class z extends m0.h.c.x<Number> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.h.c.x
        public Number a(m0.h.c.c0.a aVar) {
            if (aVar.g0() == m0.h.c.c0.b.NULL) {
                aVar.c0();
                return null;
            }
            try {
                return Byte.valueOf((byte) aVar.Y());
            } catch (NumberFormatException e) {
                throw new m0.h.c.v(e);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
        @Override // m0.h.c.x
        public void b(m0.h.c.c0.c cVar, Number number) {
            cVar.a0(number);
        }
    }

    static {
        m0.h.c.w wVar = new m0.h.c.w(new k());
        a = wVar;
        b = new p(Class.class, wVar);
        m0.h.c.w wVar2 = new m0.h.c.w(new v());
        c = wVar2;
        d = new p(BitSet.class, wVar2);
        x xVar = new x();
        e = xVar;
        g = new q(Boolean.TYPE, Boolean.class, xVar);
        z zVar = new z();
        h = zVar;
        i = new q(Byte.TYPE, Byte.class, zVar);
        a0 a0Var = new a0();
        j = a0Var;
        k = new q(Short.TYPE, Short.class, a0Var);
        b0 b0Var = new b0();
        l = b0Var;
        m = new q(Integer.TYPE, Integer.class, b0Var);
        m0.h.c.w wVar3 = new m0.h.c.w(new c0());
        n = wVar3;
        o = new p(AtomicInteger.class, wVar3);
        m0.h.c.w wVar4 = new m0.h.c.w(new d0());
        p = wVar4;
        q = new p(AtomicBoolean.class, wVar4);
        m0.h.c.w wVar5 = new m0.h.c.w(new a());
        r = wVar5;
        s = new p(AtomicIntegerArray.class, wVar5);
        e eVar = new e();
        w = eVar;
        x = new p(Number.class, eVar);
        f fVar = new f();
        y = fVar;
        z = new q(Character.TYPE, Character.class, fVar);
        g gVar = new g();
        A = gVar;
        D = new p(String.class, gVar);
        j jVar = new j();
        E = jVar;
        F = new p(StringBuilder.class, jVar);
        l lVar = new l();
        G = lVar;
        H = new p(StringBuffer.class, lVar);
        m mVar = new m();
        I = mVar;
        J = new p(URL.class, mVar);
        n nVar = new n();
        K = nVar;
        L = new p(URI.class, nVar);
        C0094o oVar = new C0094o();
        M = oVar;
        N = new s(InetAddress.class, oVar);
        p pVar = new p();
        O = pVar;
        P = new p(UUID.class, pVar);
        m0.h.c.w wVar6 = new m0.h.c.w(new q());
        Q = wVar6;
        R = new p(Currency.class, wVar6);
        s sVar = new s();
        T = sVar;
        U = new r(Calendar.class, GregorianCalendar.class, sVar);
        t tVar = new t();
        V = tVar;
        W = new p(Locale.class, tVar);
        u uVar = new u();
        X = uVar;
        Y = new s(m0.h.c.n.class, uVar);
    }
}
