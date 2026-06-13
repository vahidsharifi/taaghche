package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gp4 {
    public static final fp4 a;
    public static final fp4 b;

    static {
        fp4 fp4Var;
        try {
            fp4Var = (fp4) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            fp4Var = null;
        }
        a = fp4Var;
        b = new fp4();
    }
}
