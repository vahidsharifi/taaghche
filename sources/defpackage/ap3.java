package defpackage;

import android.net.Uri;
import androidx.browser.trusted.TrustedWebActivityServiceConnectionPool;
import androidx.core.location.LocationManagerCompat;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ap3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ap3(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((TrustedWebActivityServiceConnectionPool) this.b).lambda$connect$0((Uri) this.c);
                break;
            case 1:
                LocationManagerCompat.i iVar = (LocationManagerCompat.i) this.b;
                if (iVar.c == ((Executor) this.c)) {
                    iVar.b.onStopped();
                    break;
                }
                break;
            case 2:
                ((DownloadHelper) this.b).lambda$onMediaPreparationFailed$5((IOException) this.c);
                break;
            case 3:
                ((VideoRendererEventListener.EventDispatcher) this.b).lambda$disabled$8((DecoderCounters) this.c);
                break;
            default:
                rm0 rm0Var = (rm0) this.b;
                wm0 wm0Var = (wm0) this.c;
                rm0Var.f.d(new ve(rm0Var.e(wm0Var).intValue(), rm0Var.d(wm0Var).intValue()));
                break;
        }
    }
}
