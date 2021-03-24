package m0.h.c.a0.z;

import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import m0.h.c.c0.b;
import m0.h.c.c0.c;
import m0.h.c.i;
import m0.h.c.v;
import m0.h.c.x;
import m0.h.c.y;

public final class k extends x<Date> {
    public static final y b = new a();
    public final DateFormat a = new SimpleDateFormat("MMM d, yyyy");

    public class a implements y {
        @Override // m0.h.c.y
        public <T> x<T> b(i iVar, m0.h.c.b0.a<T> aVar) {
            if (aVar.a == Date.class) {
                return new k();
            }
            return null;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // m0.h.c.x
    public Date a(m0.h.c.c0.a aVar) {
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

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
    @Override // m0.h.c.x
    public void b(c cVar, Date date) {
        Date date2 = date;
        synchronized (this) {
            cVar.b0(date2 == null ? null : this.a.format(date2));
        }
    }
}
