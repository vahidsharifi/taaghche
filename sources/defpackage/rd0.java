package defpackage;

import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class rd0 extends hp3<Date> {
    public static final a b = new a();
    public final List<DateFormat> a;

    public class a implements ip3 {
        @Override // defpackage.ip3
        public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
            if (rp3Var.a == Date.class) {
                return new rd0();
            }
            return null;
        }
    }

    public rd0() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (rm1.a >= 9) {
            arrayList.add(t81.l(2, 2));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<java.text.DateFormat>] */
    @Override // defpackage.hp3
    public final Date a(ln1 ln1Var) throws IOException {
        if (ln1Var.i0() == 9) {
            ln1Var.e0();
            return null;
        }
        String strG0 = ln1Var.g0();
        synchronized (this) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                try {
                    return ((DateFormat) it.next()).parse(strG0);
                } catch (ParseException unused) {
                }
            }
            try {
                return ig1.b(strG0, new ParsePosition(0));
            } catch (ParseException e) {
                throw new JsonSyntaxException(strG0, e);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<java.text.DateFormat>] */
    @Override // defpackage.hp3
    public final void b(rn1 rn1Var, Date date) {
        Date date2 = date;
        synchronized (this) {
            if (date2 == null) {
                rn1Var.R();
            } else {
                rn1Var.e0(((DateFormat) this.a.get(0)).format(date2));
            }
        }
    }
}
