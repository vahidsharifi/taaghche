package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import ir.taaghche.generics.base.d;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fo0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fo0(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((DrmSessionEventListener.EventDispatcher) this.b).lambda$drmSessionReleased$5((DrmSessionEventListener) this.c);
                break;
            case 1:
                ((VideoRendererEventListener.EventDispatcher) this.b).lambda$enabled$0((DecoderCounters) this.c);
                break;
            default:
                d dVar = (d) this.b;
                View view = (View) this.c;
                int i = d.j;
                dVar.getClass();
                View view2 = new View(dVar.h);
                view2.setLayoutParams(new LinearLayout.LayoutParams(-1, view.getHeight()));
                dVar.b.addView(view2, 0);
                break;
        }
    }
}
