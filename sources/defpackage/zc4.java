package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zc4 {
    public static final rc4 a;
    public static final wc4 b;

    static {
        rc4 rc4Var;
        try {
            rc4Var = (rc4) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            rc4Var = null;
        }
        a = rc4Var;
        b = new wc4();
    }
}
