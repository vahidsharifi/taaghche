package defpackage;

import android.view.MotionEvent;
import android.view.View;
import ir.taaghche.register.webView.RegisterWebViewFragment;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qt2 implements View.OnTouchListener {
    public static final /* synthetic */ qt2 a = new qt2();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = RegisterWebViewFragment.B;
        int action = motionEvent.getAction();
        if ((action != 0 && action != 1) || view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }
}
