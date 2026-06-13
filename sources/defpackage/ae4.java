package defpackage;

import com.google.android.gms.internal.clearcut.e;

/* JADX INFO: loaded from: classes2.dex */
public final class ae4 {
    public static final vd4 a;
    public static final e b;

    static {
        vd4 vd4Var;
        try {
            vd4Var = (vd4) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            vd4Var = null;
        }
        a = vd4Var;
        b = new e();
    }
}
