package defpackage;

import com.google.android.exoplayer2.source.ads.ServerSideAdInsertionMediaSource;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.common.collect.h;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n83 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n83(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((ServerSideAdInsertionMediaSource) this.b).lambda$setAdPlaybackStates$0((h) this.c);
                break;
            case 1:
                ((VideoRendererEventListener.EventDispatcher) this.b).lambda$decoderReleased$7((String) this.c);
                break;
            default:
                c60 c60Var = (c60) this.b;
                b60 b60Var = (b60) this.c;
                int i = c60.Z;
                c60Var.k3(b60Var);
                c60Var.g3();
                break;
        }
    }
}
