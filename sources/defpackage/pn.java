package defpackage;

import android.view.View;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsQuoteViewHolder;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pn implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pn(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                BookDetailsQuoteViewHolder bookDetailsQuoteViewHolder = (BookDetailsQuoteViewHolder) this.b;
                jp jpVar = (jp) this.c;
                int i = BookDetailsQuoteViewHolder.g;
                bookDetailsQuoteViewHolder.getClass();
                String str = jpVar.isAudioBook() ? "Audio" : "Text";
                int id = jpVar.getId();
                int i2 = bookDetailsQuoteViewHolder.b.e.d().id;
                xm xmVar = da.e;
                if (xmVar != null) {
                    xmVar.c("bd_click_quotes", xmVar.d(id, i2, str));
                }
                ((MainActivity) bookDetailsQuoteViewHolder.b).V0(0, 0, jpVar.getId(), jpVar.getTitle());
                break;
            default:
                MservicesActivity mservicesActivity = (MservicesActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                mservicesActivity.y.dismiss();
                if (runnable != null) {
                    runnable.run();
                }
                break;
        }
    }
}
