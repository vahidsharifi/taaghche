package ir.mservices.mybook.fragments;

import defpackage.in2;
import ir.mservices.mybook.fragments.QuoteCommentsListFragment;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Callback<in2> {
    public final /* synthetic */ QuoteCommentsListFragment.c.C0146c a;

    public d(QuoteCommentsListFragment.c.C0146c c0146c) {
        this.a = c0146c;
    }

    @Override // retrofit.Callback
    public final void failure(RetrofitError retrofitError) {
        if (QuoteCommentsListFragment.this.isAdded()) {
            QuoteCommentsListFragment.c cVar = QuoteCommentsListFragment.c.this;
            cVar.f = false;
            cVar.e = false;
            cVar.notifyDataSetChanged();
        }
    }

    @Override // retrofit.Callback
    public final void success(in2 in2Var, Response response) {
        in2 in2Var2 = in2Var;
        if (!QuoteCommentsListFragment.this.isAdded()) {
            QuoteCommentsListFragment.c.C0146c.a(this.a);
            QuoteCommentsListFragment.c.this.notifyDataSetChanged();
            return;
        }
        if (in2Var2 == null || in2Var2.comments == null) {
            QuoteCommentsListFragment.c.C0146c.a(this.a);
            QuoteCommentsListFragment.c.this.notifyDataSetChanged();
            return;
        }
        if (!in2Var2.hasMore) {
            QuoteCommentsListFragment.c.C0146c.a(this.a);
        }
        if (in2Var2.comments.size() > 0) {
            QuoteCommentsListFragment.this.z.divider.setVisibility(0);
            QuoteCommentsListFragment.c.this.c.addAll(in2Var2.comments);
            this.a.a = in2Var2.lastId;
        }
        QuoteCommentsListFragment.c cVar = QuoteCommentsListFragment.c.this;
        cVar.f = false;
        cVar.notifyDataSetChanged();
    }
}
