package defpackage;

import io.realm.a;
import io.realm.internal.OsList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class mm0 extends pz1<Double> {
    public mm0(a aVar, OsList osList, Class<Double> cls) {
        super(aVar, osList, cls);
    }

    @Override // defpackage.pz1
    public final void a(Object obj) {
        this.b.d(((Number) obj).doubleValue());
    }

    @Override // defpackage.pz1
    public final void b(Object obj) {
        if (obj != null && !(obj instanceof Number)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "java.lang.Number", obj.getClass().getName()));
        }
    }

    @Override // defpackage.pz1
    public final Double c(int i) {
        return (Double) this.b.m(i);
    }

    @Override // defpackage.pz1
    public final void e(int i, Object obj) {
        this.b.q(i, ((Number) obj).doubleValue());
    }

    @Override // defpackage.pz1
    public final void g(int i, Object obj) {
        this.b.E(i, ((Number) obj).doubleValue());
    }
}
