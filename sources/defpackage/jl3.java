package defpackage;

import com.google.gson.JsonSyntaxException;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public final class jl3 extends hp3<Time> {
    public static final a b = new a();
    public final SimpleDateFormat a = new SimpleDateFormat("hh:mm:ss a");

    public class a implements ip3 {
        @Override // defpackage.ip3
        public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
            if (rp3Var.a == Time.class) {
                return new jl3();
            }
            return null;
        }
    }

    @Override // defpackage.hp3
    public final Time a(ln1 ln1Var) {
        synchronized (this) {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
                return null;
            }
            try {
                return new Time(this.a.parse(ln1Var.g0()).getTime());
            } catch (ParseException e) {
                throw new JsonSyntaxException(e);
            }
        }
    }

    @Override // defpackage.hp3
    public final void b(rn1 rn1Var, Time time) {
        Time time2 = time;
        synchronized (this) {
            rn1Var.e0(time2 == null ? null : this.a.format((Date) time2));
        }
    }
}
