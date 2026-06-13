package defpackage;

import android.app.PendingIntent;
import androidx.activity.ComponentDialog;
import com.google.android.gms.common.GoogleApiAvailability;
import defpackage.cw3;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.SendCommentNewFragment;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e70 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e70(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ComponentDialog.m0onBackPressedDispatcher$lambda1((ComponentDialog) this.b);
                break;
            case 1:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                mainActivity.getClass();
                try {
                    GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
                    if (googleApiAvailability.isUserResolvableError(mainActivity.e0)) {
                        googleApiAvailability.getErrorResolutionPendingIntent(mainActivity, mainActivity.e0, 0).send();
                    }
                } catch (PendingIntent.CanceledException | NullPointerException e) {
                    pa.d(e);
                    pa.i(e);
                    return;
                }
                break;
            case 2:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                sendCommentNewFragment.E = true;
                sendCommentNewFragment.h.onBackPressed();
                break;
            case 3:
                w00 w00Var = (w00) this.b;
                w00Var.S.checkInBoxHolder.c(w00Var.O);
                break;
            case 4:
                cw3 cw3Var = (cw3) this.b;
                cw3.a aVar = cw3.E;
                kb.f(cw3Var, "this$0");
                cw3Var.z = false;
                cw3Var.h.onBackPressed();
                break;
            default:
                ((xq0) this.b).k.setSelection(r0.o.getCount() - 1);
                break;
        }
    }
}
