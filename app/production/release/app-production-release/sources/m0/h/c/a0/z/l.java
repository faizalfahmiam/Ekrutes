package m0.h.c.a0.z;

import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import m0.h.c.c0.b;
import m0.h.c.c0.c;
import m0.h.c.i;
import m0.h.c.v;
import m0.h.c.x;
import m0.h.c.y;

public final class l extends x<Time> {
    public static final y b = new a();
    public final DateFormat a = new SimpleDateFormat("hh:mm:ss a");

    public class a implements y {
        @Override // m0.h.c.y
        public <T> x<T> b(i iVar, m0.h.c.b0.a<T> aVar) {
            if (aVar.a == Time.class) {
                return new l();
            }
            return null;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // m0.h.c.x
    public Time a(m0.h.c.c0.a aVar) {
        synchronized (this) {
            if (aVar.g0() == b.NULL) {
                aVar.c0();
                return null;
            }
            try {
                return new Time(this.a.parse(aVar.e0()).getTime());
            } catch (ParseException e) {
                throw new v(e);
            }
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [m0.h.c.c0.c, java.lang.Object] */
    @Override // m0.h.c.x
    public void b(c cVar, Time time) {
        Time time2 = time;
        synchronized (this) {
            cVar.b0(time2 == null ? null : this.a.format(time2));
        }
    }
}
