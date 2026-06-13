package defpackage;

import android.content.Context;
import androidx.activity.contextaware.OnContextAvailableListener;
import ir.mservices.mybook.reader.pdf.NewPDFReaderActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class gc1 implements OnContextAvailableListener {
    public final /* synthetic */ hc1 a;

    public gc1(hc1 hc1Var) {
        this.a = hc1Var;
    }

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public final void onContextAvailable(Context context) {
        hc1 hc1Var = this.a;
        if (hc1Var.c) {
            return;
        }
        hc1Var.c = true;
        ((h92) hc1Var.i()).d((NewPDFReaderActivity) hc1Var);
    }
}
