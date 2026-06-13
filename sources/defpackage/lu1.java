package defpackage;

import android.location.Location;
import androidx.core.location.LocationManagerCompat;
import ir.mservices.mybook.adapters.MyCategoriesListAdapter;
import ir.mservices.mybook.adapters.a;
import ir.mservices.presentation.databinding.NoConnectionLayoutBinding;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lu1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lu1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                LocationManagerCompat.f fVar = (LocationManagerCompat.f) this.b;
                fVar.f = null;
                fVar.onLocationChanged((Location) null);
                break;
            case 1:
                a aVar = (a) this.b;
                aVar.e = false;
                aVar.h(true);
                Runnable runnable = ((MyCategoriesListAdapter) aVar).q;
                if (runnable != null) {
                    runnable.run();
                }
                break;
            case 2:
                ((yq1) this.b).b.dismissAllowingStateLoss();
                break;
            case 3:
                je.this.t();
                break;
            case 4:
                NoConnectionLayoutBinding noConnectionLayoutBinding = (NoConnectionLayoutBinding) this.b;
                int i = bl1.A;
                kb.f(noConnectionLayoutBinding, "$this_with");
                noConnectionLayoutBinding.retry.a();
                break;
            default:
                z62 z62Var = (z62) this.b;
                z62Var.b.thumbGotoPage(z62Var.d);
                break;
        }
    }
}
