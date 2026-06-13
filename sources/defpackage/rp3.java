package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public class rp3<T> {
    public final Class<? super T> a;
    public final Type b;
    public final int c;

    public rp3() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        Type typeA = a.a(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        this.b = typeA;
        this.a = (Class<? super T>) a.e(typeA);
        this.c = typeA.hashCode();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof rp3) && a.c(this.b, ((rp3) obj).b);
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return a.i(this.b);
    }

    public rp3(Type type) {
        type.getClass();
        Type typeA = a.a(type);
        this.b = typeA;
        this.a = (Class<? super T>) a.e(typeA);
        this.c = typeA.hashCode();
    }
}
