package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import androidx.core.location.LocationManagerCompat;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.exoplayer2.video.VideoSize;
import ir.mservices.presentation.databinding.NoConnectionLayoutBinding;
import ir.taaghche.generics.base.d;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ru1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ru1(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                LocationManagerCompat.l lVar = (LocationManagerCompat.l) this.b;
                String str = (String) this.c;
                LocationManagerCompat.k kVar = lVar.a;
                if (kVar != null) {
                    kVar.b.onProviderEnabled(str);
                    break;
                }
                break;
            case 1:
                ((VideoRendererEventListener.EventDispatcher) this.b).lambda$videoSizeChanged$5((VideoSize) this.c);
                break;
            case 2:
                sj sjVar = (sj) this.b;
                NoConnectionLayoutBinding noConnectionLayoutBinding = (NoConnectionLayoutBinding) this.c;
                int i = sj.z;
                kb.f(sjVar, "this$0");
                kb.f(noConnectionLayoutBinding, "$this_with");
                sjVar.T2().getClass();
                if (wv2.m()) {
                    sjVar.b3();
                }
                noConnectionLayoutBinding.retry.a();
                break;
            default:
                d dVar = (d) this.b;
                View view = (View) this.c;
                int i2 = d.j;
                dVar.getClass();
                View view2 = new View(dVar.h);
                view2.setLayoutParams(new LinearLayout.LayoutParams(-1, view.getHeight()));
                dVar.b.addView(view2);
                break;
        }
    }
}
