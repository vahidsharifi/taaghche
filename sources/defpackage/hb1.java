package defpackage;

import android.content.Context;
import androidx.activity.contextaware.OnContextAvailableListener;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class hb1 implements OnContextAvailableListener {
    public final /* synthetic */ ib1 a;

    public hb1(ib1 ib1Var) {
        this.a = ib1Var;
    }

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public final void onContextAvailable(Context context) {
        ib1 ib1Var = this.a;
        if (ib1Var.c) {
            return;
        }
        ib1Var.c = true;
        ((js0) ib1Var.i()).e((EpubReaderActivity) ib1Var);
    }
}
