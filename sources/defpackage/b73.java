package defpackage;

import android.widget.Toast;
import defpackage.g13;
import ir.mservices.mybook.fragments.SendCommentNewFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class b73 extends g13.a {
    public final /* synthetic */ SendCommentNewFragment b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b73(SendCommentNewFragment sendCommentNewFragment) {
        super();
        this.b = sendCommentNewFragment;
    }

    @Override // g13.a
    public final void d(String str) {
        SendCommentNewFragment sendCommentNewFragment = this.b;
        int i = SendCommentNewFragment.P;
        sendCommentNewFragment.getClass();
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(sendCommentNewFragment.getActivity(), str, 0).show();
    }

    @Override // g13.a
    public final void e(String str) {
        SendCommentNewFragment sendCommentNewFragment = this.b;
        int i = SendCommentNewFragment.P;
        if (!ma0.m(str)) {
            Toast.makeText(sendCommentNewFragment.getActivity(), str, 0).show();
        }
        sendCommentNewFragment.E = true;
    }
}
