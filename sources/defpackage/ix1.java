package defpackage;

import java.io.InputStream;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class ix1 implements Callable<qx1<cx1>> {
    public final /* synthetic */ InputStream a;
    public final /* synthetic */ String b = null;

    public ix1(InputStream inputStream) {
        this.a = inputStream;
    }

    @Override // java.util.concurrent.Callable
    public final qx1<cx1> call() {
        return ex1.b(this.a, this.b);
    }
}
