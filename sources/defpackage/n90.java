package defpackage;

import androidx.core.widget.ContentLoadingProgressBar;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import ir.mservices.mybook.fragments.SendCommentNewFragment;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n90 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n90(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((ContentLoadingProgressBar) this.b).showOnUiThread();
                break;
            case 1:
                ((SphericalGLSurfaceView) this.b).lambda$onDetachedFromWindow$0();
                break;
            case 2:
                ((m62) this.b).d();
                break;
            case 3:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                int i = SendCommentNewFragment.P;
                sendCommentNewFragment.T2();
                break;
            case 4:
                dk3 dk3Var = (dk3) this.b;
                int i2 = dk3.s;
                dk3Var.i();
                dk3Var.m();
                break;
            default:
                rw3 rw3Var = (rw3) this.b;
                kb.f(rw3Var, "this$0");
                rw3Var.b.a();
                break;
        }
    }
}
