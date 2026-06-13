package defpackage;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes3.dex */
public final class hc3 implements gc3 {
    public static final hc3 a = new hc3();

    @Override // java.lang.annotation.Annotation
    public final Class<? extends Annotation> annotationType() {
        return gc3.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        return obj instanceof gc3;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        StringBuilder sbA = p12.a("@");
        sbA.append(gc3.class.getName());
        sbA.append("()");
        return sbA.toString();
    }
}
