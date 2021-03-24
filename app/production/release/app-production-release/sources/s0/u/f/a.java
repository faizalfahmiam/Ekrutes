package s0.u.f;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class a {
    public final String a;
    public final Map<String, C0234a> b;
    public final Set<b> c;
    public final Set<d> d;

    /* renamed from: s0.u.f.a$a  reason: collision with other inner class name */
    public static class C0234a {
        public final String a;
        public final String b;
        public final int c;
        public final boolean d;
        public final int e;

        public C0234a(String str, String str2, boolean z, int i) {
            this.a = str;
            this.b = str2;
            this.d = z;
            this.e = i;
            int i2 = 5;
            if (str2 != null) {
                String upperCase = str2.toUpperCase(Locale.US);
                if (upperCase.contains("INT")) {
                    i2 = 3;
                } else if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                    i2 = 2;
                } else if (!upperCase.contains("BLOB")) {
                    i2 = (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
                }
            }
            this.c = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0234a.class != obj.getClass()) {
                return false;
            }
            C0234a aVar = (C0234a) obj;
            return this.e == aVar.e && this.a.equals(aVar.a) && this.d == aVar.d && this.c == aVar.c;
        }

        public int hashCode() {
            return (((((this.a.hashCode() * 31) + this.c) * 31) + (this.d ? 1231 : 1237)) * 31) + this.e;
        }

        public String toString() {
            StringBuilder s = m0.b.a.a.a.s("Column{name='");
            s.append(this.a);
            s.append('\'');
            s.append(", type='");
            s.append(this.b);
            s.append('\'');
            s.append(", affinity='");
            s.append(this.c);
            s.append('\'');
            s.append(", notNull=");
            s.append(this.d);
            s.append(", primaryKeyPosition=");
            s.append(this.e);
            s.append('}');
            return s.toString();
        }
    }

    public static class b {
        public final String a;
        public final String b;
        public final String c;
        public final List<String> d;
        public final List<String> e;

        public b(String str, String str2, String str3, List<String> list, List<String> list2) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = Collections.unmodifiableList(list);
            this.e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.a.equals(bVar.a) && this.b.equals(bVar.b) && this.c.equals(bVar.c) && this.d.equals(bVar.d)) {
                return this.e.equals(bVar.e);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = this.b.hashCode();
            int hashCode2 = this.c.hashCode();
            int hashCode3 = this.d.hashCode();
            return this.e.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            StringBuilder s = m0.b.a.a.a.s("ForeignKey{referenceTable='");
            s.append(this.a);
            s.append('\'');
            s.append(", onDelete='");
            s.append(this.b);
            s.append('\'');
            s.append(", onUpdate='");
            s.append(this.c);
            s.append('\'');
            s.append(", columnNames=");
            s.append(this.d);
            s.append(", referenceColumnNames=");
            s.append(this.e);
            s.append('}');
            return s.toString();
        }
    }

    public static class c implements Comparable<c> {
        public final int f;
        public final int g;
        public final String h;
        public final String i;

        public c(int i2, int i3, String str, String str2) {
            this.f = i2;
            this.g = i3;
            this.h = str;
            this.i = str2;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public int compareTo(c cVar) {
            c cVar2 = cVar;
            int i2 = this.f - cVar2.f;
            return i2 == 0 ? this.g - cVar2.g : i2;
        }
    }

    public static class d {
        public final String a;
        public final boolean b;
        public final List<String> c;

        public d(String str, boolean z, List<String> list) {
            this.a = str;
            this.b = z;
            this.c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.b == dVar.b && this.c.equals(dVar.c)) {
                return this.a.startsWith("index_") ? dVar.a.startsWith("index_") : this.a.equals(dVar.a);
            }
            return false;
        }

        public int hashCode() {
            return this.c.hashCode() + ((((this.a.startsWith("index_") ? -1184239155 : this.a.hashCode()) * 31) + (this.b ? 1 : 0)) * 31);
        }

        public String toString() {
            StringBuilder s = m0.b.a.a.a.s("Index{name='");
            s.append(this.a);
            s.append('\'');
            s.append(", unique=");
            s.append(this.b);
            s.append(", columns=");
            s.append(this.c);
            s.append('}');
            return s.toString();
        }
    }

    public a(String str, Map<String, C0234a> map, Set<b> set, Set<d> set2) {
        this.a = str;
        this.b = Collections.unmodifiableMap(map);
        this.c = Collections.unmodifiableSet(set);
        this.d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public static List<c> a(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static d b(s0.w.a.b bVar, String str, boolean z) {
        Cursor g = ((s0.w.a.d.b) bVar).g(m0.b.a.a.a.i("PRAGMA index_xinfo(`", str, "`)"));
        try {
            int columnIndex = g.getColumnIndex("seqno");
            int columnIndex2 = g.getColumnIndex("cid");
            int columnIndex3 = g.getColumnIndex("name");
            if (!(columnIndex == -1 || columnIndex2 == -1)) {
                if (columnIndex3 != -1) {
                    TreeMap treeMap = new TreeMap();
                    while (g.moveToNext()) {
                        if (g.getInt(columnIndex2) >= 0) {
                            int i = g.getInt(columnIndex);
                            treeMap.put(Integer.valueOf(i), g.getString(columnIndex3));
                        }
                    }
                    ArrayList arrayList = new ArrayList(treeMap.size());
                    arrayList.addAll(treeMap.values());
                    d dVar = new d(str, z, arrayList);
                    g.close();
                    return dVar;
                }
            }
            return null;
        } finally {
            g.close();
        }
    }

    public boolean equals(Object obj) {
        Set<d> set;
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.a;
        if (str == null ? aVar.a != null : !str.equals(aVar.a)) {
            return false;
        }
        Map<String, C0234a> map = this.b;
        if (map == null ? aVar.b != null : !map.equals(aVar.b)) {
            return false;
        }
        Set<b> set2 = this.c;
        if (set2 == null ? aVar.c != null : !set2.equals(aVar.c)) {
            return false;
        }
        Set<d> set3 = this.d;
        if (set3 == null || (set = aVar.d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, C0234a> map = this.b;
        int hashCode2 = (hashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set<b> set = this.c;
        if (set != null) {
            i = set.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("TableInfo{name='");
        s.append(this.a);
        s.append('\'');
        s.append(", columns=");
        s.append(this.b);
        s.append(", foreignKeys=");
        s.append(this.c);
        s.append(", indices=");
        s.append(this.d);
        s.append('}');
        return s.toString();
    }
}
