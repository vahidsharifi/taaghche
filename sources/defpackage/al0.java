package defpackage;

import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class al0 implements Executor {
    public static final al0 a;
    public static final /* synthetic */ al0[] b;

    static {
        al0 al0Var = new al0();
        a = al0Var;
        b = new al0[]{al0Var};
    }

    public static al0 valueOf(String str) {
        return (al0) Enum.valueOf(al0.class, str);
    }

    public static al0[] values() {
        return (al0[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
