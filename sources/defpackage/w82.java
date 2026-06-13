package defpackage;

import com.google.protobuf.f0;

/* JADX INFO: loaded from: classes2.dex */
public final class w82 {
    public static final v82 a;
    public static final f0 b;

    static {
        v82 v82Var;
        try {
            v82Var = (v82) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            v82Var = null;
        }
        a = v82Var;
        b = new f0();
    }
}
