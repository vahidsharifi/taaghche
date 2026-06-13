package defpackage;

import android.app.Activity;
import android.content.IntentSender;
import android.view.View;
import android.widget.Toast;
import com.google.android.gms.common.api.ResolvableApiException;
import defpackage.ap;
import defpackage.v62;
import ir.mservices.mybook.R;
import ir.mservices.mybook.adapters.showGenreBox.GenreBoxViewHolder;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.SendCommentNewFragment;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v51 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v51(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Runnable runnable;
        switch (this.a) {
            case 0:
                GenreBoxViewHolder genreBoxViewHolder = (GenreBoxViewHolder) this.b;
                GenreBoxViewHolder.a aVar = (GenreBoxViewHolder.a) this.c;
                genreBoxViewHolder.getClass();
                if (aVar == null || (runnable = ((ap.a) aVar).b) == null) {
                    return;
                }
                runnable.run();
                return;
            case 1:
                v62.b bVar = (v62.b) this.b;
                d92 d92Var = (d92) this.c;
                bVar.getClass();
                if (!wv2.m()) {
                    v62 v62Var = v62.this;
                    v62Var.L2(v62Var.getResources().getString(R.string.network_error), null);
                    return;
                }
                he0 he0Var = (he0) v62.this.a.c;
                synchronized (he0Var) {
                    d92Var.setSeen(true);
                    he0Var.N(d92Var, null);
                }
                ((MainActivity) bVar.a).H(d92Var.getDestination());
                return;
            case 2:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                SendCommentNewFragment.c cVar = (SendCommentNewFragment.c) this.c;
                int i = SendCommentNewFragment.P;
                sendCommentNewFragment.getClass();
                cVar.delete();
                if (!sendCommentNewFragment.A || sendCommentNewFragment.O == 0.0f || sendCommentNewFragment.B.id == -1) {
                    sendCommentNewFragment.E = true;
                    sendCommentNewFragment.h.onBackPressed();
                    return;
                } else {
                    if (!wv2.m()) {
                        Toast.makeText(sendCommentNewFragment.getContext(), sendCommentNewFragment.getActivity().getResources().getString(R.string.network_error), 0).show();
                    }
                    ((MainActivity) sendCommentNewFragment.getActivity()).W();
                    sendCommentNewFragment.a.b.D(sendCommentNewFragment.B.id, new a73(sendCommentNewFragment));
                    return;
                }
            default:
                c71 c71Var = (c71) this.b;
                Exception exc = (Exception) this.c;
                c71Var.getClass();
                try {
                    ((ResolvableApiException) exc).startResolutionForResult((Activity) c71Var.a, 1116);
                    return;
                } catch (IntentSender.SendIntentException unused) {
                    return;
                }
        }
    }
}
