package defpackage;

import io.reactivex.exceptions.ProtocolViolationException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class eh3 implements yg3 {
    public static final eh3 a;
    public static final /* synthetic */ eh3[] b;

    static {
        eh3 eh3Var = new eh3();
        a = eh3Var;
        b = new eh3[]{eh3Var};
    }

    public static boolean a(long j) {
        if (j > 0) {
            return true;
        }
        j03.b(new IllegalArgumentException(v1.c("n > 0 required but it was ", j)));
        return false;
    }

    public static boolean b(yg3 yg3Var, yg3 yg3Var2) {
        if (yg3Var2 == null) {
            j03.b(new NullPointerException("next is null"));
            return false;
        }
        if (yg3Var == null) {
            return true;
        }
        yg3Var2.cancel();
        j03.b(new ProtocolViolationException("Subscription already set!"));
        return false;
    }

    public static eh3 valueOf(String str) {
        return (eh3) Enum.valueOf(eh3.class, str);
    }

    public static eh3[] values() {
        return (eh3[]) b.clone();
    }

    @Override // defpackage.yg3
    public final void c(long j) {
    }

    @Override // defpackage.yg3
    public final void cancel() {
    }
}
