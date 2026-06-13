package defpackage;

import io.realm.a;
import io.realm.internal.OsList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class xw1<T> extends pz1<T> {
    public xw1(a aVar, OsList osList, Class<T> cls) {
        super(aVar, osList, cls);
    }

    @Override // defpackage.pz1
    public final void a(Object obj) {
        this.b.f(((Number) obj).longValue());
    }

    @Override // defpackage.pz1
    public final void b(Object obj) {
        if (obj != null && !(obj instanceof Number)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "java.lang.Long, java.lang.Integer, java.lang.Short, java.lang.Byte", obj.getClass().getName()));
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Long] */
    @Override // defpackage.pz1
    public final T c(int i) {
        ?? r4 = (T) ((Long) this.b.m(i));
        if (r4 == 0) {
            return null;
        }
        Class<T> cls = this.c;
        if (cls == Long.class) {
            return r4;
        }
        if (cls == Integer.class) {
            return cls.cast(Integer.valueOf(r4.intValue()));
        }
        if (cls == Short.class) {
            return cls.cast(Short.valueOf(r4.shortValue()));
        }
        if (cls == Byte.class) {
            return cls.cast(Byte.valueOf(r4.byteValue()));
        }
        StringBuilder sbA = p12.a("Unexpected element type: ");
        sbA.append(this.c.getName());
        throw new IllegalStateException(sbA.toString());
    }

    @Override // defpackage.pz1
    public final void e(int i, Object obj) {
        this.b.s(i, ((Number) obj).longValue());
    }

    @Override // defpackage.pz1
    public final void g(int i, Object obj) {
        this.b.G(i, ((Number) obj).longValue());
    }
}
