package defpackage;

import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.offline.DownloadHelper;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eo0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eo0(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((DrmSessionEventListener.EventDispatcher) this.b).lambda$drmKeysRemoved$4((DrmSessionEventListener) this.c);
                break;
            default:
                ((DownloadHelper) this.b).lambda$prepare$3((DownloadHelper.Callback) this.c);
                break;
        }
    }
}
