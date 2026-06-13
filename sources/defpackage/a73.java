package defpackage;

import android.widget.Toast;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.SendCommentNewFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class a73 implements dk2 {
    public final /* synthetic */ SendCommentNewFragment a;

    public a73(SendCommentNewFragment sendCommentNewFragment) {
        this.a = sendCommentNewFragment;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        ((MainActivity) this.a.getContext()).Y();
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(this.a.getContext(), str, 0);
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        ((MainActivity) this.a.getActivity()).Y();
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(this.a.getActivity(), str, 0);
        SendCommentNewFragment sendCommentNewFragment = this.a;
        sendCommentNewFragment.E = true;
        sendCommentNewFragment.h.onBackPressed();
    }
}
