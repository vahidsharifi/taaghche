package defpackage;

import io.realm.a;
import io.realm.internal.OsList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class ml extends pz1<byte[]> {
    public ml(a aVar, OsList osList, Class<byte[]> cls) {
        super(aVar, osList, cls);
    }

    @Override // defpackage.pz1
    public final void a(Object obj) {
        this.b.a((byte[]) obj);
    }

    @Override // defpackage.pz1
    public final void b(Object obj) {
        if (obj != null && !(obj instanceof byte[])) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "byte[]", obj.getClass().getName()));
        }
    }

    @Override // defpackage.pz1
    public final byte[] c(int i) {
        return (byte[]) this.b.m(i);
    }

    @Override // defpackage.pz1
    public final void e(int i, Object obj) {
        this.b.n(i, (byte[]) obj);
    }

    @Override // defpackage.pz1
    public final void g(int i, Object obj) {
        this.b.B(i, (byte[]) obj);
    }
}
