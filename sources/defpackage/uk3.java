package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class uk3 {
    public static final uk3 a = null;
    public static final ThreadLocal<yt0> b = new ThreadLocal<>();

    public static final yt0 a() {
        ThreadLocal<yt0> threadLocal = b;
        yt0 yt0Var = threadLocal.get();
        if (yt0Var != null) {
            return yt0Var;
        }
        fm fmVar = new fm(Thread.currentThread());
        threadLocal.set(fmVar);
        return fmVar;
    }
}
