package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class at2 {
    public static final ct2 a;
    public static final un1[] b;

    static {
        ct2 ct2Var = null;
        try {
            ct2Var = (ct2) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (ct2Var == null) {
            ct2Var = new ct2();
        }
        a = ct2Var;
        b = new un1[0];
    }

    public static un1 a(Class cls) {
        a.getClass();
        return new c40(cls);
    }
}
