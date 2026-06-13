package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import ir.mservices.presentation.views.ActionBarPopupWindow;

/* JADX INFO: loaded from: classes2.dex */
public final class xn2 implements View.OnTouchListener {
    public final /* synthetic */ ActionBarPopupWindow a;
    public final /* synthetic */ Rect b;

    public xn2(ActionBarPopupWindow actionBarPopupWindow, Rect rect) {
        this.a = actionBarPopupWindow;
        this.b = rect;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ActionBarPopupWindow actionBarPopupWindow;
        if (motionEvent.getActionMasked() != 0 || (actionBarPopupWindow = this.a) == null || !actionBarPopupWindow.isShowing()) {
            return false;
        }
        view.getHitRect(this.b);
        if (this.b.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        this.a.dismiss();
        return false;
    }
}
