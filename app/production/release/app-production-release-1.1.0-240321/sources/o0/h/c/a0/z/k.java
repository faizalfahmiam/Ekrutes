package o0.h.c.a0.z;

import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import o0.h.c.c0.b;
import o0.h.c.c0.c;
import o0.h.c.i;
import o0.h.c.v;
import o0.h.c.x;
import o0.h.c.y;

public final class k extends x<Date> {
    public static final y b = new a();
    public final DateFormat a = new SimpleDateFormat("MMM d, yyyy");

    public class a implements y {
        @Override // o0.h.c.y
        public <T> x<T> b(i iVar, o0.h.c.b0.a<T> aVar) {
            if (aVar.a == Date.class) {
                return new k();
            }
            return null;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // o0.h.c.x
    public Date a(o0.h.c.c0.a aVar) {
        Date date;
        synchronized (this) {
            if (aVar.g0() == b.NULL) {
                aVar.c0();
                date = null;
            } else {
                try {
                    date = new Date(this.a.parse(aVar.e0()).getTime());
                } catch (ParseException e) {
                    throw new v(e);
                }
            }
        }
        return date;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [o0.h.c.c0.c, java.lang.Object] */
    @Override // o0.h.c.x
    public void b(c cVar, Date date) {
        Date date2 = date;
        synchronized (this) {
            cVar.b0(date2 == null ? null : this.a.format(date2));
        }
    }
}
