package defpackage;

import android.view.KeyEvent;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y3 implements TextView.OnEditorActionListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ y3(Fragment fragment, int i) {
        this.a = i;
        this.b = fragment;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                AddPhoneDialogFragment addPhoneDialogFragment = (AddPhoneDialogFragment) this.b;
                int i2 = AddPhoneDialogFragment.y;
                addPhoneDialogFragment.getClass();
                if (i == 6) {
                    addPhoneDialogFragment.F2();
                }
                break;
            default:
                o33 o33Var = (o33) this.b;
                int i3 = o33.B;
                o33Var.getClass();
                if (i == 4) {
                    if (o33Var.y != 2) {
                        o33Var.S2(2);
                    }
                }
                break;
        }
        return false;
    }
}
