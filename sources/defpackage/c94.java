package defpackage;

import com.google.android.gms.internal.clearcut.c;

/* JADX INFO: loaded from: classes2.dex */
public final class c94 {
    public static final v84<?> a = new c();
    public static final v84<?> b;

    static {
        v84<?> v84Var;
        try {
            v84Var = (v84) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            v84Var = null;
        }
        b = v84Var;
    }
}
