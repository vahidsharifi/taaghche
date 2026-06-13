package defpackage;

import com.google.android.gms.internal.places.d;

/* JADX INFO: loaded from: classes2.dex */
public final class ua4 {
    public static final na4 a;
    public static final d b;

    static {
        na4 na4Var;
        try {
            na4Var = (na4) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            na4Var = null;
        }
        a = na4Var;
        b = new d();
    }
}
