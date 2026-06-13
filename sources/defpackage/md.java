package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class md<E> extends hp3<Object> {
    public static final a c = new a();
    public final Class<E> a;
    public final hp3<E> b;

    public class a implements ip3 {
        @Override // defpackage.ip3
        public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
            Type type = rp3Var.b;
            boolean z = type instanceof GenericArrayType;
            if (!z && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type genericComponentType = z ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
            return new md(y71Var, y71Var.e(new rp3<>(genericComponentType)), defpackage.a.e(genericComponentType));
        }
    }

    public md(y71 y71Var, hp3<E> hp3Var, Class<E> cls) {
        this.b = new jp3(y71Var, hp3Var, cls);
        this.a = cls;
    }

    @Override // defpackage.hp3
    public final Object a(ln1 ln1Var) throws IOException {
        if (ln1Var.i0() == 9) {
            ln1Var.e0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ln1Var.a();
        while (ln1Var.N()) {
            arrayList.add(this.b.a(ln1Var));
        }
        ln1Var.y();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.a, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }

    @Override // defpackage.hp3
    public final void b(rn1 rn1Var, Object obj) throws IOException {
        if (obj == null) {
            rn1Var.R();
            return;
        }
        rn1Var.b();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.b.b(rn1Var, (E) Array.get(obj, i));
        }
        rn1Var.y();
    }
}
