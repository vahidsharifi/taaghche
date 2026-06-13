package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class np4 {
    public static final mp4 a;
    public static final mp4 b;

    static {
        mp4 mp4Var;
        try {
            mp4Var = (mp4) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            mp4Var = null;
        }
        a = mp4Var;
        b = new mp4();
    }
}
