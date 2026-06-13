package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import defpackage.cw3;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ud2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ud2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                br3 br3Var = (br3) this.b;
                if (!br3Var.d) {
                    throw new IllegalStateException("bindService must be called before unbind");
                }
                br3Var.d = false;
                br3Var.c.unbindService(br3Var);
                return;
            case 1:
                View view = (View) this.b;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 2:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                mainActivity.L(4);
                return;
            case 3:
                qk2.z(((ks1) this.b).D0);
                return;
            case 4:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                int i2 = SendCommentNewFragment.P;
                sendCommentNewFragment.T2();
                return;
            case 5:
                je jeVar = (je) this.b;
                jeVar.q.bookDetailsAuthorScroll.setSmoothScrollingEnabled(false);
                jeVar.q.bookDetailsAuthorScroll.fullScroll(66);
                return;
            case 6:
                sm smVar = (sm) this.b;
                ((MainActivity) smVar.b).getClass();
                AudioPlayerService.a aVar = AudioPlayerService.G;
                if (AudioPlayerService.H) {
                    ((MainActivity) smVar.b).j0();
                    ((MainActivity) smVar.b).i0();
                    return;
                }
                return;
            case 7:
                w00 w00Var = (w00) this.b;
                int i3 = w00.a0;
                w00Var.U2();
                return;
            case 8:
                cw3 cw3Var = (cw3) this.b;
                cw3.a aVar2 = cw3.E;
                kb.f(cw3Var, "this$0");
                cw3Var.z = false;
                cw3Var.a();
                return;
            default:
                AudioPlayerActivity audioPlayerActivity = (AudioPlayerActivity) this.b;
                kb.f(audioPlayerActivity, "this$0");
                audioPlayerActivity.j0();
                audioPlayerActivity.i0();
                return;
        }
    }
}
