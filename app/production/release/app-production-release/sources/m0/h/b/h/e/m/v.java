package m0.h.b.h.e.m;

import java.nio.charset.Charset;
import m0.h.b.h.e.m.b;
import m0.h.b.h.e.m.f;

public abstract class v {
    public static final Charset a = Charset.forName("UTF-8");

    public static abstract class a {
        public abstract v a();
    }

    public static abstract class b {
        public abstract String a();

        public abstract String b();
    }

    public static abstract class c {

        public static abstract class a {
            public abstract byte[] a();

            public abstract String b();
        }

        public abstract w<a> a();

        public abstract String b();
    }

    public static abstract class d {

        public static abstract class a {

            /* renamed from: m0.h.b.h.e.m.v$d$a$a  reason: collision with other inner class name */
            public static abstract class AbstractC0078a {
                public abstract String a();
            }

            public abstract String a();

            public abstract String b();

            public abstract String c();

            public abstract AbstractC0078a d();

            public abstract String e();
        }

        public static abstract class b {
            public abstract d a();
        }

        public static abstract class c {

            public static abstract class a {
            }

            public abstract int a();

            public abstract int b();

            public abstract long c();

            public abstract String d();

            public abstract String e();

            public abstract String f();

            public abstract long g();

            public abstract int h();

            public abstract boolean i();
        }

        /* renamed from: m0.h.b.h.e.m.v$d$d  reason: collision with other inner class name */
        public static abstract class AbstractC0079d {

            /* renamed from: m0.h.b.h.e.m.v$d$d$a */
            public static abstract class a {

                /* renamed from: m0.h.b.h.e.m.v$d$d$a$a  reason: collision with other inner class name */
                public static abstract class AbstractC0080a {
                }

                /* renamed from: m0.h.b.h.e.m.v$d$d$a$b */
                public static abstract class b {

                    /* renamed from: m0.h.b.h.e.m.v$d$d$a$b$a  reason: collision with other inner class name */
                    public static abstract class AbstractC0081a {
                        public abstract long a();

                        public abstract String b();

                        public abstract long c();

                        public abstract String d();
                    }

                    /* renamed from: m0.h.b.h.e.m.v$d$d$a$b$b  reason: collision with other inner class name */
                    public static abstract class AbstractC0082b {
                        public abstract AbstractC0082b a();

                        public abstract w<AbstractC0083d.AbstractC0084a> b();

                        public abstract int c();

                        public abstract String d();

                        public abstract String e();
                    }

                    /* renamed from: m0.h.b.h.e.m.v$d$d$a$b$c */
                    public static abstract class c {
                        public abstract long a();

                        public abstract String b();

                        public abstract String c();
                    }

                    /* renamed from: m0.h.b.h.e.m.v$d$d$a$b$d  reason: collision with other inner class name */
                    public static abstract class AbstractC0083d {

                        /* renamed from: m0.h.b.h.e.m.v$d$d$a$b$d$a  reason: collision with other inner class name */
                        public static abstract class AbstractC0084a {

                            /* renamed from: m0.h.b.h.e.m.v$d$d$a$b$d$a$a  reason: collision with other inner class name */
                            public static abstract class AbstractC0085a {
                            }

                            public abstract String a();

                            public abstract int b();

                            public abstract long c();

                            public abstract long d();

                            public abstract String e();
                        }

                        public abstract w<AbstractC0084a> a();

                        public abstract int b();

                        public abstract String c();
                    }

                    public abstract w<AbstractC0081a> a();

                    public abstract AbstractC0082b b();

                    public abstract c c();

                    public abstract w<AbstractC0083d> d();
                }

                public abstract Boolean a();

                public abstract w<b> b();

                public abstract b c();

                public abstract int d();
            }

            /* renamed from: m0.h.b.h.e.m.v$d$d$b */
            public static abstract class b {

                /* renamed from: m0.h.b.h.e.m.v$d$d$b$a */
                public static abstract class a {
                }

                public abstract Double a();

                public abstract int b();

                public abstract long c();

                public abstract int d();

                public abstract long e();

                public abstract boolean f();
            }

            /* renamed from: m0.h.b.h.e.m.v$d$d$c */
            public static abstract class c {
                public abstract String a();
            }

            public abstract a a();

            public abstract b b();

            public abstract c c();

            public abstract long d();

            public abstract String e();
        }

        public static abstract class e {
            public abstract String a();

            public abstract int b();

            public abstract String c();

            public abstract boolean d();
        }

        public static abstract class f {
            public abstract String a();
        }

        public abstract a a();

        public abstract c b();

        public abstract Long c();

        public abstract w<AbstractC0079d> d();

        public abstract String e();

        public abstract int f();

        public abstract String g();

        public abstract e h();

        public abstract long i();

        public abstract f j();

        public abstract boolean k();

        public abstract b l();
    }

    public enum e {
        INCOMPLETE,
        JAVA,
        NATIVE
    }

    public abstract String a();

    public abstract String b();

    public abstract String c();

    public abstract String d();

    public abstract c e();

    public abstract int f();

    public abstract String g();

    public abstract d h();

    public abstract a i();

    public v j(long j, boolean z, String str) {
        a i = i();
        d dVar = ((b) this).h;
        if (dVar != null) {
            d.b l = dVar.l();
            f.b bVar = (f.b) l;
            bVar.d = Long.valueOf(j);
            bVar.e = Boolean.valueOf(z);
            if (str != null) {
                bVar.g = new u(str, null);
                bVar.a();
            }
            ((b.C0077b) i).g = l.a();
        }
        return i.a();
    }
}
