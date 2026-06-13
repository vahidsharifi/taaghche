package defpackage;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class bh0 extends hp3<Date> {
    public final Class<? extends Date> a;
    public final List<DateFormat> b;

    public bh0(Class<? extends Date> cls, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        c(cls);
        this.a = cls;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (rm1.a >= 9) {
            arrayList.add(t81.l(i, i2));
        }
    }

    public static Class<? extends Date> c(Class<? extends Date> cls) {
        if (cls == Date.class || cls == java.sql.Date.class || cls == Timestamp.class) {
            return cls;
        }
        throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + cls);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        r4 = defpackage.ig1.b(r4, new java.text.ParsePosition(0));
     */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<java.text.DateFormat>] */
    @Override // defpackage.hp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Date a(defpackage.ln1 r4) throws java.io.IOException {
        /*
            r3 = this;
            int r0 = r4.i0()
            r1 = 9
            if (r0 != r1) goto Ld
            r4.e0()
            r4 = 0
            goto L5b
        Ld:
            java.lang.String r4 = r4.g0()
            java.util.List<java.text.DateFormat> r0 = r3.b
            monitor-enter(r0)
            java.util.List<java.text.DateFormat> r1 = r3.b     // Catch: java.lang.Throwable -> L69
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L69
        L1a:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L69
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L69
            java.text.DateFormat r2 = (java.text.DateFormat) r2     // Catch: java.lang.Throwable -> L69
            java.util.Date r4 = r2.parse(r4)     // Catch: java.text.ParseException -> L1a java.lang.Throwable -> L69
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L69
            goto L37
        L2c:
            java.text.ParsePosition r1 = new java.text.ParsePosition     // Catch: java.text.ParseException -> L62 java.lang.Throwable -> L69
            r2 = 0
            r1.<init>(r2)     // Catch: java.text.ParseException -> L62 java.lang.Throwable -> L69
            java.util.Date r4 = defpackage.ig1.b(r4, r1)     // Catch: java.text.ParseException -> L62 java.lang.Throwable -> L69
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L69
        L37:
            java.lang.Class<? extends java.util.Date> r0 = r3.a
            java.lang.Class<java.util.Date> r1 = java.util.Date.class
            if (r0 != r1) goto L3e
            goto L5b
        L3e:
            java.lang.Class<java.sql.Timestamp> r1 = java.sql.Timestamp.class
            if (r0 != r1) goto L4d
            java.sql.Timestamp r0 = new java.sql.Timestamp
            long r1 = r4.getTime()
            r0.<init>(r1)
        L4b:
            r4 = r0
            goto L5b
        L4d:
            java.lang.Class<java.sql.Date> r1 = java.sql.Date.class
            if (r0 != r1) goto L5c
            java.sql.Date r0 = new java.sql.Date
            long r1 = r4.getTime()
            r0.<init>(r1)
            goto L4b
        L5b:
            return r4
        L5c:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            r4.<init>()
            throw r4
        L62:
            r1 = move-exception
            com.google.gson.JsonSyntaxException r2 = new com.google.gson.JsonSyntaxException     // Catch: java.lang.Throwable -> L69
            r2.<init>(r4, r1)     // Catch: java.lang.Throwable -> L69
            throw r2     // Catch: java.lang.Throwable -> L69
        L69:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L69
            goto L6d
        L6c:
            throw r4
        L6d:
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh0.a(ln1):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<java.text.DateFormat>] */
    @Override // defpackage.hp3
    public final void b(rn1 rn1Var, Date date) throws IOException {
        Date date2 = date;
        if (date2 == null) {
            rn1Var.R();
            return;
        }
        synchronized (this.b) {
            rn1Var.e0(((DateFormat) this.b.get(0)).format(date2));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<java.text.DateFormat>] */
    public final String toString() {
        DateFormat dateFormat = (DateFormat) this.b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            StringBuilder sbA = p12.a("DefaultDateTypeAdapter(");
            sbA.append(((SimpleDateFormat) dateFormat).toPattern());
            sbA.append(')');
            return sbA.toString();
        }
        StringBuilder sbA2 = p12.a("DefaultDateTypeAdapter(");
        sbA2.append(dateFormat.getClass().getSimpleName());
        sbA2.append(')');
        return sbA2.toString();
    }
}
