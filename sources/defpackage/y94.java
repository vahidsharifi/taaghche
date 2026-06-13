package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y94 {
    public static final u94 a;
    public static final aa4 b;

    static {
        u94 u94Var;
        try {
            u94Var = (u94) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            u94Var = null;
        }
        a = u94Var;
        b = new aa4();
    }
}
