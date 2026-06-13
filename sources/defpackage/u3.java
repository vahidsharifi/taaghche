package defpackage;

import android.view.MotionEvent;
import android.view.View;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u3 implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                AddPhoneDialogFragment addPhoneDialogFragment = (AddPhoneDialogFragment) this.b;
                int i = AddPhoneDialogFragment.y;
                addPhoneDialogFragment.getClass();
                if (motionEvent.getAction() == 1) {
                    addPhoneDialogFragment.E2();
                }
                break;
            default:
                rw1 rw1Var = (rw1) this.b;
                kb.f(rw1Var, "this$0");
                if (motionEvent.getX() < qk2.c(33.0f, rw1Var.b.getContext())) {
                    if (motionEvent.getAction() == 1) {
                        rw1Var.b.setText("");
                        rw1Var.a.setError(null);
                    }
                }
                break;
        }
        return true;
    }
}
