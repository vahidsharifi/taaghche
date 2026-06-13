package defpackage;

import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes3.dex */
public final class yo2 {
    public static final v90[] a;

    static {
        Object[] array = g83.y(c83.u(ServiceLoader.load(v90.class, v90.class.getClassLoader()).iterator())).toArray(new v90[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        a = (v90[]) array;
    }
}
