package defpackage;

import defpackage.da0;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes3.dex */
@IgnoreJRERequirement
public final class pc2 extends da0.a {
    public static final pc2 a = new pc2();

    @IgnoreJRERequirement
    public static final class a<T> implements da0<qx2, Optional<T>> {
        public final da0<qx2, T> a;

        public a(da0<qx2, T> da0Var) {
            this.a = da0Var;
        }

        @Override // defpackage.da0
        public final Object convert(qx2 qx2Var) {
            return Optional.ofNullable(this.a.convert(qx2Var));
        }
    }

    @Override // da0.a
    public final da0<qx2, ?> b(Type type, Annotation[] annotationArr, hy2 hy2Var) {
        if (xs3.f(type) != Optional.class) {
            return null;
        }
        return new a(hy2Var.e(xs3.e(0, (ParameterizedType) type), annotationArr));
    }
}
