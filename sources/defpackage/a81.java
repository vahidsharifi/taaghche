package defpackage;

import defpackage.da0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public final class a81 extends da0.a {
    public final y71 a;

    public a81(y71 y71Var) {
        this.a = y71Var;
    }

    @Override // da0.a
    public final da0 a(Type type) {
        return new b81(this.a, this.a.e(new rp3(type)));
    }

    @Override // da0.a
    public final da0<qx2, ?> b(Type type, Annotation[] annotationArr, hy2 hy2Var) {
        return new fk4(this.a, this.a.e(new rp3(type)));
    }
}
