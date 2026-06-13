package defpackage;

import android.view.View;
import defpackage.cw3;
import ir.mservices.mybook.fragments.SendCommentNewFragment;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x63 implements View.OnClickListener {
    public static final /* synthetic */ x63 b = new x63(0);
    public static final /* synthetic */ x63 c = new x63(1);
    public final /* synthetic */ int a;

    public /* synthetic */ x63(int i) {
        this.a = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                int i = SendCommentNewFragment.P;
                break;
            default:
                cw3.a aVar = cw3.E;
                break;
        }
    }
}
