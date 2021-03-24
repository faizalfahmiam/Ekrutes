package o0.h.c.a0.z;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import o0.h.c.a0.p;
import o0.h.c.c0.b;
import o0.h.c.i;
import o0.h.c.v;
import o0.h.c.x;
import o0.h.c.y;

public final class c extends x<Date> {
    public static final y b = new a();
    public final List<DateFormat> a;

    public class a implements y {
        @Override // o0.h.c.y
        public <T> x<T> b(i iVar, o0.h.c.b0.a<T> aVar) {
            if (aVar.a == Date.class) {
                return new c();
            }
            return null;
        }
    }

    public c() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (p.a >= 9) {
            arrayList.add(new SimpleDateFormat("MMM d, yyyy" + " " + "h:mm:ss a", locale));
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // o0.h.c.x
    public Date a(o0.h.c.c0.a aVar) {
        Date date;
        if (aVar.g0() == b.NULL) {
            aVar.c0();
            return null;
        }
        String e0 = aVar.e0();
        synchronized (this) {
            Iterator<DateFormat> it = this.a.iterator();
            while (true) {
                if (it.hasNext()) {
                    try {
                        date = it.next().parse(e0);
                        break;
                    } catch (ParseException unused) {
                    }
                } else {
                    try {
                        date = o0.h.c.a0.z.t.a.b(e0, new ParsePosition(0));
                        break;
                    } catch (ParseException e) {
                        throw new v(e0, e);
                    }
                }
            }
        }
        return date;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [o0.h.c.c0.c, java.lang.Object] */
    @Override // o0.h.c.x
    public void b(o0.h.c.c0.c cVar, Date date) {
        Date date2 = date;
        synchronized (this) {
            if (date2 == null) {
                cVar.N();
            } else {
                cVar.b0(this.a.get(0).format(date2));
            }
        }
    }
}
