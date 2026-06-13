package ir.mservices.mybook.fragments;

import ir.mservices.mybook.fragments.QuoteCommentsListFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Runnable {
    public final /* synthetic */ QuoteCommentsListFragment.c a;

    public c(QuoteCommentsListFragment.c cVar) {
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QuoteCommentsListFragment.this.listView.setSelection(r0.c.size() - 1);
    }
}
