package defpackage;

import io.realm.a;
import io.realm.internal.OsList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class kq extends pz1<Boolean> {
    public kq(a aVar, OsList osList, Class<Boolean> cls) {
        super(aVar, osList, cls);
    }

    @Override // defpackage.pz1
    public final void a(Object obj) {
        this.b.b(((Boolean) obj).booleanValue());
    }

    @Override // defpackage.pz1
    public final void b(Object obj) {
        if (obj != null && !(obj instanceof Boolean)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "java.lang.Boolean", obj.getClass().getName()));
        }
    }

    @Override // defpackage.pz1
    public final Boolean c(int i) {
        return (Boolean) this.b.m(i);
    }

    @Override // defpackage.pz1
    public final void e(int i, Object obj) {
        this.b.o(i, ((Boolean) obj).booleanValue());
    }

    @Override // defpackage.pz1
    public final void g(int i, Object obj) {
        this.b.C(i, ((Boolean) obj).booleanValue());
    }
}
