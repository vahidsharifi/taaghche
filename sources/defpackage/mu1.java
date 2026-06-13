package defpackage;

import android.location.Location;
import androidx.core.util.Consumer;
import defpackage.pp;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mu1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mu1(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((Consumer) this.b).accept((Location) this.c);
                break;
            case 1:
                MainActivity mainActivity = (MainActivity) this.b;
                qw0 qw0Var = (qw0) this.c;
                int i = MainActivity.s0;
                mainActivity.V(qw0Var);
                break;
            default:
                pp.b.a aVar = (pp.b.a) this.b;
                pp.b.c(pp.b.this, (ax3) this.c);
                break;
        }
    }
}
