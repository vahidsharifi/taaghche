package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fh4 {
    public static final ch4 a;
    public static final ch4 b;

    static {
        ch4 ch4Var;
        try {
            ch4Var = (ch4) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            ch4Var = null;
        }
        a = ch4Var;
        b = new ch4();
    }
}
