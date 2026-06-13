package defpackage;

import android.content.Intent;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Observer;
import androidx.webkit.internal.AssetHelper;
import ir.mservices.mybook.reader.pdf.NewPDFReaderActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zk1 implements Observer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zk1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                bl1 bl1Var = (bl1) this.b;
                String str = (String) obj;
                int i = bl1.A;
                kb.f(bl1Var, "this$0");
                kb.e(str, zn.COL_LINK);
                Intent intent = new Intent("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.TEXT", str);
                intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
                bl1Var.h.startActivity(intent);
                break;
            default:
                WindowInsetsControllerCompat windowInsetsControllerCompat = (WindowInsetsControllerCompat) this.b;
                int i2 = NewPDFReaderActivity.s;
                if (!((Boolean) obj).booleanValue()) {
                    windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.statusBars());
                } else {
                    windowInsetsControllerCompat.show(WindowInsetsCompat.Type.statusBars());
                }
                break;
        }
    }
}
