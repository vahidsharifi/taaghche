package defpackage;

import android.app.Dialog;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import ir.mservices.mybook.R;
import ir.taaghche.worker.myworkers.KeepUpdateWorker;
import ir.taaghche.worker.myworkers.a;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rf(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) this.b).lambda$audioCodecError$9((Exception) this.c);
                break;
            case 1:
                mq2 mq2Var = (mq2) this.b;
                xs2 xs2Var = (xs2) this.c;
                int i = mq2.l;
                kb.f(mq2Var, "this$0");
                kb.f(xs2Var, "$added");
                mq2Var.c();
                xs2Var.a = true;
                break;
            case 2:
                i53 i53Var = (i53) this.b;
                Dialog dialog = (Dialog) this.c;
                int i2 = i53.p;
                if (i53Var.isAdded()) {
                    i53Var.m.dialogSearchBackground.setBackgroundColor(ContextCompat.getColor(i53Var.getContext(), R.color.search_background));
                    dialog.getWindow().setSoftInputMode(4);
                    ((InputMethodManager) i53Var.a.getSystemService("input_method")).showSoftInput(i53Var.m.dialogSearchEditText, 0);
                }
                break;
            default:
                a aVar = (a) this.b;
                xl2 xl2Var = (xl2) this.c;
                aVar.getClass();
                pa.c("ReadingEventWorker::_onSuccess");
                aVar.b.a(true);
                xl2Var.b(KeepUpdateWorker.b.reading);
                break;
        }
    }
}
