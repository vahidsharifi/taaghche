package defpackage;

import com.google.gson.JsonSyntaxException;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes2.dex */
public final class de3 extends hp3<Date> {
    public static final a b = new a();
    public final SimpleDateFormat a = new SimpleDateFormat("MMM d, yyyy");

    public class a implements ip3 {
        @Override // defpackage.ip3
        public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
            if (rp3Var.a == Date.class) {
                return new de3();
            }
            return null;
        }
    }

    @Override // defpackage.hp3
    public final Date a(ln1 ln1Var) {
        Date date;
        synchronized (this) {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
                date = null;
            } else {
                try {
                    date = new Date(this.a.parse(ln1Var.g0()).getTime());
                } catch (ParseException e) {
                    throw new JsonSyntaxException(e);
                }
            }
        }
        return date;
    }

    @Override // defpackage.hp3
    public final void b(rn1 rn1Var, Date date) {
        Date date2 = date;
        synchronized (this) {
            rn1Var.e0(date2 == null ? null : this.a.format((java.util.Date) date2));
        }
    }
}
