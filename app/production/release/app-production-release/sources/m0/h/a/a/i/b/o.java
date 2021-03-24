package m0.h.a.a.i.b;

import android.util.SparseArray;

public abstract class o {

    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    public static final class a extends Enum<a> {
        public static final a A = new a("COMBINED", 20, 100);
        public static final SparseArray<a> B;
        public static final a g;
        public static final a h;
        public static final a i;
        public static final a j;
        public static final a k;
        public static final a l;
        public static final a m;
        public static final a n;
        public static final a o;
        public static final a p;
        public static final a q;
        public static final a r;
        public static final a s;
        public static final a t;
        public static final a u;
        public static final a v;
        public static final a w;
        public static final a x;
        public static final a y;
        public static final a z;
        public final int f;

        static {
            a aVar = new a("UNKNOWN_MOBILE_SUBTYPE", 0, 0);
            g = aVar;
            a aVar2 = new a("GPRS", 1, 1);
            h = aVar2;
            a aVar3 = new a("EDGE", 2, 2);
            i = aVar3;
            a aVar4 = new a("UMTS", 3, 3);
            j = aVar4;
            a aVar5 = new a("CDMA", 4, 4);
            k = aVar5;
            a aVar6 = new a("EVDO_0", 5, 5);
            l = aVar6;
            a aVar7 = new a("EVDO_A", 6, 6);
            m = aVar7;
            a aVar8 = new a("RTT", 7, 7);
            n = aVar8;
            a aVar9 = new a("HSDPA", 8, 8);
            o = aVar9;
            a aVar10 = new a("HSUPA", 9, 9);
            p = aVar10;
            a aVar11 = new a("HSPA", 10, 10);
            q = aVar11;
            a aVar12 = new a("IDEN", 11, 11);
            r = aVar12;
            a aVar13 = new a("EVDO_B", 12, 12);
            s = aVar13;
            a aVar14 = new a("LTE", 13, 13);
            t = aVar14;
            a aVar15 = new a("EHRPD", 14, 14);
            u = aVar15;
            a aVar16 = new a("HSPAP", 15, 15);
            v = aVar16;
            a aVar17 = new a("GSM", 16, 16);
            w = aVar17;
            a aVar18 = new a("TD_SCDMA", 17, 17);
            x = aVar18;
            a aVar19 = new a("IWLAN", 18, 18);
            y = aVar19;
            a aVar20 = new a("LTE_CA", 19, 19);
            z = aVar20;
            SparseArray<a> sparseArray = new SparseArray<>();
            B = sparseArray;
            sparseArray.put(0, aVar);
            sparseArray.put(1, aVar2);
            sparseArray.put(2, aVar3);
            sparseArray.put(3, aVar4);
            sparseArray.put(4, aVar5);
            sparseArray.put(5, aVar6);
            sparseArray.put(6, aVar7);
            sparseArray.put(7, aVar8);
            sparseArray.put(8, aVar9);
            sparseArray.put(9, aVar10);
            sparseArray.put(10, aVar11);
            sparseArray.put(11, aVar12);
            sparseArray.put(12, aVar13);
            sparseArray.put(13, aVar14);
            sparseArray.put(14, aVar15);
            sparseArray.put(15, aVar16);
            sparseArray.put(16, aVar17);
            sparseArray.put(17, aVar18);
            sparseArray.put(18, aVar19);
            sparseArray.put(19, aVar20);
        }

        public a(String str, int i2, int i3) {
            this.f = i3;
        }
    }

    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    public static final class b extends Enum<b> {
        public static final b g;
        public static final b h;
        public static final b i;
        public static final b j;
        public static final b k;
        public static final b l;
        public static final b m;
        public static final b n;
        public static final b o;
        public static final b p;
        public static final b q;
        public static final b r;
        public static final b s;
        public static final b t;
        public static final b u;
        public static final b v;
        public static final b w;
        public static final b x;
        public static final b y;
        public static final SparseArray<b> z;
        public final int f;

        static {
            b bVar = new b("MOBILE", 0, 0);
            g = bVar;
            b bVar2 = new b("WIFI", 1, 1);
            h = bVar2;
            b bVar3 = new b("MOBILE_MMS", 2, 2);
            i = bVar3;
            b bVar4 = new b("MOBILE_SUPL", 3, 3);
            j = bVar4;
            b bVar5 = new b("MOBILE_DUN", 4, 4);
            k = bVar5;
            b bVar6 = new b("MOBILE_HIPRI", 5, 5);
            l = bVar6;
            b bVar7 = new b("WIMAX", 6, 6);
            m = bVar7;
            b bVar8 = new b("BLUETOOTH", 7, 7);
            n = bVar8;
            b bVar9 = new b("DUMMY", 8, 8);
            o = bVar9;
            b bVar10 = new b("ETHERNET", 9, 9);
            p = bVar10;
            b bVar11 = new b("MOBILE_FOTA", 10, 10);
            q = bVar11;
            b bVar12 = new b("MOBILE_IMS", 11, 11);
            r = bVar12;
            b bVar13 = new b("MOBILE_CBS", 12, 12);
            s = bVar13;
            b bVar14 = new b("WIFI_P2P", 13, 13);
            t = bVar14;
            b bVar15 = new b("MOBILE_IA", 14, 14);
            u = bVar15;
            b bVar16 = new b("MOBILE_EMERGENCY", 15, 15);
            v = bVar16;
            b bVar17 = new b("PROXY", 16, 16);
            w = bVar17;
            b bVar18 = new b("VPN", 17, 17);
            x = bVar18;
            b bVar19 = new b("NONE", 18, -1);
            y = bVar19;
            SparseArray<b> sparseArray = new SparseArray<>();
            z = sparseArray;
            sparseArray.put(0, bVar);
            sparseArray.put(1, bVar2);
            sparseArray.put(2, bVar3);
            sparseArray.put(3, bVar4);
            sparseArray.put(4, bVar5);
            sparseArray.put(5, bVar6);
            sparseArray.put(6, bVar7);
            sparseArray.put(7, bVar8);
            sparseArray.put(8, bVar9);
            sparseArray.put(9, bVar10);
            sparseArray.put(10, bVar11);
            sparseArray.put(11, bVar12);
            sparseArray.put(12, bVar13);
            sparseArray.put(13, bVar14);
            sparseArray.put(14, bVar15);
            sparseArray.put(15, bVar16);
            sparseArray.put(16, bVar17);
            sparseArray.put(17, bVar18);
            sparseArray.put(-1, bVar19);
        }

        public b(String str, int i2, int i3) {
            this.f = i3;
        }
    }

    public abstract a a();

    public abstract b b();
}
