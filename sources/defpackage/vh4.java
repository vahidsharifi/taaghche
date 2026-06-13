package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vh4 {
    public static final th4 a;
    public static final th4 b;

    static {
        th4 th4Var;
        try {
            th4Var = (th4) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            th4Var = null;
        }
        a = th4Var;
        b = new th4();
    }
}
