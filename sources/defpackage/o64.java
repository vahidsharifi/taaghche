package defpackage;

import com.google.android.gms.internal.places.a;

/* JADX INFO: loaded from: classes2.dex */
public final class o64 {
    public static final k64<?> a = new a();
    public static final k64<?> b;

    static {
        k64<?> k64Var;
        try {
            k64Var = (k64) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            k64Var = null;
        }
        b = k64Var;
    }
}
