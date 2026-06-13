package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gf4 {
    public static final af4<?> a = new df4();
    public static final af4<?> b;

    static {
        af4<?> af4Var;
        try {
            af4Var = (af4) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            af4Var = null;
        }
        b = af4Var;
    }
}
