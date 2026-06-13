package defpackage;

import android.os.Bundle;
import com.facebook.c;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class fo2 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ Bundle b;

    public fo2(String str, Bundle bundle) {
        this.a = str;
        this.b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashSet<uv1> hashSet = c.a;
        at3.d();
        ub ubVarB = ub.b(c.i);
        ubVarB.a.d(this.a, this.b);
    }
}
