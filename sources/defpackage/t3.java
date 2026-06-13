package defpackage;

import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t3 implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ DialogFragment b;

    public /* synthetic */ t3(DialogFragment dialogFragment, int i) {
        this.a = i;
        this.b = dialogFragment;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                AddPhoneDialogFragment addPhoneDialogFragment = (AddPhoneDialogFragment) this.b;
                int i = AddPhoneDialogFragment.y;
                addPhoneDialogFragment.getClass();
                if (motionEvent.getAction() == 1) {
                    addPhoneDialogFragment.F2();
                }
                return true;
            default:
                return !((hl) this.b).o;
        }
    }
}
