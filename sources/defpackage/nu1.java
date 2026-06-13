package defpackage;

import androidx.core.location.LocationManagerCompat;
import defpackage.pp;
import ir.mservices.mybook.core.MainActivity;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nu1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nu1(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                LocationManagerCompat.i iVar = (LocationManagerCompat.i) this.b;
                if (iVar.c == ((Executor) this.c)) {
                    iVar.b.onStarted();
                    break;
                }
                break;
            case 1:
                to toVar = (to) this.b;
                vt1 vt1Var = (vt1) this.c;
                boolean z = to.l0;
                MainActivity mainActivity = (MainActivity) toVar.h;
                int i = vt1Var.e.getBookData().overlayContentConfig.operationType;
                mainActivity.getClass();
                if (i == 1) {
                    mainActivity.F0(true);
                    break;
                }
                break;
            default:
                pp.b.a aVar = (pp.b.a) this.b;
                pp.b.c(pp.b.this, (ax3) this.c);
                break;
        }
    }
}
