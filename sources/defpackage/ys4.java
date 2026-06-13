package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class ys4 extends gt4 {
    public final Callable<String> e;

    public /* synthetic */ ys4(Callable callable) {
        super(false, null, null);
        this.e = callable;
    }

    @Override // defpackage.gt4
    public final String a() {
        try {
            return this.e.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
