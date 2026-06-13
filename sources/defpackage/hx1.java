package defpackage;

import android.content.Context;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class hx1 implements Callable<qx1<cx1>> {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;

    public hx1(WeakReference weakReference, Context context, int i) {
        this.a = weakReference;
        this.b = context;
        this.c = i;
    }

    @Override // java.util.concurrent.Callable
    public final qx1<cx1> call() {
        Context context = (Context) this.a.get();
        if (context == null) {
            context = this.b;
        }
        int i = this.c;
        try {
            return ex1.b(context.getResources().openRawResource(i), ex1.f(context, i));
        } catch (Resources.NotFoundException e) {
            return new qx1<>((Throwable) e);
        }
    }
}
