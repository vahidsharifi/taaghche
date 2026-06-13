package defpackage;

import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.firebase.installations.FirebaseInstallations;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tf(Object obj, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) this.c).lambda$skipSilenceEnabledChanged$7(this.b);
                break;
            default:
                ((FirebaseInstallations) this.c).lambda$doRegistrationOrRefresh$2(this.b);
                break;
        }
    }
}
