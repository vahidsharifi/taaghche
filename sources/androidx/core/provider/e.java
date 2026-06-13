package androidx.core.provider;

import android.content.Context;
import androidx.core.provider.f;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Callable<f.d> {
    public final /* synthetic */ String a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ FontRequest c;
    public final /* synthetic */ int d;

    public e(String str, Context context, FontRequest fontRequest, int i) {
        this.a = str;
        this.b = context;
        this.c = fontRequest;
        this.d = i;
    }

    @Override // java.util.concurrent.Callable
    public final f.d call() {
        return f.b(this.a, this.b, this.c, this.d);
    }
}
