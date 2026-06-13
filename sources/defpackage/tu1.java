package defpackage;

import android.location.Location;
import android.view.View;
import androidx.core.location.LocationManagerCompat;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import defpackage.um;
import ir.taaghche.features.search.ui.SearchQuickLinksView;
import ir.taaghche.generics.base.d;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tu1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tu1(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                LocationManagerCompat.l lVar = (LocationManagerCompat.l) this.b;
                List<Location> list = (List) this.c;
                LocationManagerCompat.k kVar = lVar.a;
                if (kVar != null) {
                    kVar.b.onLocationChanged(list);
                    break;
                }
                break;
            case 1:
                ((AudioRendererEventListener.EventDispatcher) this.b).lambda$decoderReleased$5((String) this.c);
                break;
            case 2:
                ((DrmSessionEventListener.EventDispatcher) this.b).lambda$drmKeysLoaded$1((DrmSessionEventListener) this.c);
                break;
            case 3:
                um umVar = (um) this.b;
                um.d dVar = (um.d) this.c;
                umVar.getClass();
                if (dVar.d.size() == 0) {
                    umVar.d.remove(dVar);
                    umVar.notifyDataSetChanged();
                }
                break;
            case 4:
                xs2 xs2Var = (xs2) this.b;
                SearchQuickLinksView searchQuickLinksView = (SearchQuickLinksView) this.c;
                kb.f(xs2Var, "$slideIn");
                kb.f(searchQuickLinksView, "this$0");
                if (!xs2Var.a) {
                    xs2Var.a = true;
                    SearchQuickLinksView.b bVar = searchQuickLinksView.f;
                    if (bVar != null) {
                        bVar.a(true, searchQuickLinksView.getParentCategory());
                    }
                    break;
                }
                break;
            case 5:
                d dVar2 = (d) this.b;
                View view = (View) this.c;
                int i = d.j;
                dVar2.v2(view);
                dVar2.e.setVisibility(0);
                break;
            default:
                wt2 wt2Var = (wt2) this.b;
                pk0 pk0Var = (pk0) this.c;
                kb.f(wt2Var, "this$0");
                kb.f(pk0Var, "$destination");
                wt2Var.a.a();
                wt2Var.a.h1(pk0Var);
                break;
        }
    }
}
