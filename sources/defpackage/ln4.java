package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ln4 {
    public static final jn4<?> a = new kn4();
    public static final jn4<?> b;

    static {
        jn4<?> jn4Var;
        try {
            jn4Var = (jn4) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            jn4Var = null;
        }
        b = jn4Var;
    }
}
