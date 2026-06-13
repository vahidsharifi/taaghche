package defpackage;

import io.realm.a;
import io.realm.internal.OsList;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class pd0 extends pz1<Date> {
    public pd0(a aVar, OsList osList, Class<Date> cls) {
        super(aVar, osList, cls);
    }

    @Override // defpackage.pz1
    public final void a(Object obj) {
        this.b.c((Date) obj);
    }

    @Override // defpackage.pz1
    public final void b(Object obj) {
        if (obj != null && !(obj instanceof Date)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "java.util.Date", obj.getClass().getName()));
        }
    }

    @Override // defpackage.pz1
    public final Date c(int i) {
        return (Date) this.b.m(i);
    }

    @Override // defpackage.pz1
    public final void e(int i, Object obj) {
        this.b.p(i, (Date) obj);
    }

    @Override // defpackage.pz1
    public final void g(int i, Object obj) {
        this.b.D(i, (Date) obj);
    }
}
