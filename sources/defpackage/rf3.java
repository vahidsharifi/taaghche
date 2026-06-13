package defpackage;

import io.realm.a;
import io.realm.internal.OsList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class rf3 extends pz1<String> {
    public rf3(a aVar, OsList osList, Class<String> cls) {
        super(aVar, osList, cls);
    }

    @Override // defpackage.pz1
    public final void a(Object obj) {
        this.b.i((String) obj);
    }

    @Override // defpackage.pz1
    public final void b(Object obj) {
        if (obj != null && !(obj instanceof String)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "java.lang.String", obj.getClass().getName()));
        }
    }

    @Override // defpackage.pz1
    public final String c(int i) {
        return (String) this.b.m(i);
    }

    @Override // defpackage.pz1
    public final void e(int i, Object obj) {
        this.b.v(i, (String) obj);
    }

    @Override // defpackage.pz1
    public final void g(int i, Object obj) {
        this.b.J(i, (String) obj);
    }
}
