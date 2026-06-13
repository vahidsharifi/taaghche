package defpackage;

import android.view.MotionEvent;
import android.view.View;
import defpackage.cw3;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bw3 implements View.OnTouchListener {
    public static final /* synthetic */ bw3 a = new bw3();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        cw3.a aVar = cw3.E;
        int action = motionEvent.getAction();
        if ((action != 0 && action != 1) || view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }
}
