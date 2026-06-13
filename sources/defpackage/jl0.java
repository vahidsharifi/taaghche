package defpackage;

import androidx.lifecycle.DispatchQueue;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jl0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jl0(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                DispatchQueue.m17dispatchAndEnqueue$lambda2$lambda1((DispatchQueue) this.b, (Runnable) this.c);
                break;
            case 1:
                ((AudioRendererEventListener.EventDispatcher) this.b).lambda$enabled$0((DecoderCounters) this.c);
                break;
            default:
                tu tuVar = (tu) this.b;
                z13 z13Var = (z13) this.c;
                int i = z13.b;
                tuVar.h(z13Var);
                break;
        }
    }
}
