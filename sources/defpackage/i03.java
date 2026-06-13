package defpackage;

import defpackage.du;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class i03 extends du.a {
    public final v13 a = null;

    @Override // du.a
    public final du a(Type type, Annotation[] annotationArr) {
        Type type2;
        boolean z;
        boolean z2;
        Type typeE;
        Class<?> clsF = xs3.f(type);
        if (clsF == m60.class) {
            return new h03(Void.class, this.a, false, true, false, false, false, true);
        }
        boolean z3 = true;
        boolean z4 = clsF == a11.class;
        boolean z5 = clsF == ob3.class;
        boolean z6 = clsF == k12.class;
        if (clsF != xa2.class && !z4 && !z5 && !z6) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z4 ? z5 ? "Single" : "Observable" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type typeE2 = xs3.e(0, (ParameterizedType) type);
        Class<?> clsF2 = xs3.f(typeE2);
        if (clsF2 == ox2.class) {
            if (!(typeE2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
            typeE = xs3.e(0, (ParameterizedType) typeE2);
            z3 = false;
        } else {
            if (clsF2 != by2.class) {
                type2 = typeE2;
                z = false;
                z2 = true;
                return new h03(type2, this.a, z, z2, z4, z5, z6, false);
            }
            if (!(typeE2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
            }
            typeE = xs3.e(0, (ParameterizedType) typeE2);
        }
        type2 = typeE;
        z = z3;
        z2 = false;
        return new h03(type2, this.a, z, z2, z4, z5, z6, false);
    }
}
