package defpackage;

import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.location.LocationManagerCompat;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jx2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jx2(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((ResourcesCompat.FontCallback) this.b).lambda$callbackSuccessAsync$0((Typeface) this.c);
                break;
            case 1:
                LocationManagerCompat.m mVar = (LocationManagerCompat.m) this.b;
                if (mVar.b == ((Executor) this.c)) {
                    mVar.a.onStopped();
                    break;
                }
                break;
            case 2:
                ((AudioRendererEventListener.EventDispatcher) this.b).lambda$audioSinkError$8((Exception) this.c);
                break;
            default:
                ((SphericalGLSurfaceView) this.b).lambda$onSurfaceTextureAvailable$1((SurfaceTexture) this.c);
                break;
        }
    }
}
