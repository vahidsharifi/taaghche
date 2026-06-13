package defpackage;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.core.MainActivity;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public final class io2 extends ym {
    public final MainActivity k;
    public ArrayList<jp> l;
    public pk0 m;
    public um1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io2(MainActivity mainActivity, ArrayList<jp> arrayList, pk0 pk0Var) {
        super(mainActivity, arrayList, pk0Var);
        kb.f(arrayList, qs1.COL_BOOKS);
        this.k = mainActivity;
        this.l = arrayList;
        this.m = pk0Var;
        Collections.reverse(arrayList);
    }

    @Override // defpackage.ym, defpackage.wi
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> d(int i) {
        if (s() && i == 0) {
            return new jn(this.k, this.m);
        }
        return s() ? new um(this.k, this.l.get(i - 1)) : new um(this.k, this.l.get(i));
    }

    @Override // defpackage.wi
    public final void k(int i) {
        if (i != -1) {
            if (this.k.f.a.getBoolean("PREFS_BD_SCROLL_END_FLAG", false)) {
                z6.b(this.k.f.a, "PREFS_BD_SCROLL_END_FLAG", false);
                return;
            }
            jp jpVar = this.l.get(i - (s() ? 1 : 0));
            kb.e(jpVar, "books[position - (if (ha…inationCard()) 1 else 0)]");
            jp jpVar2 = jpVar;
            String title = jpVar2.getTitle();
            String str = jpVar2.isAudioBook() ? "Audio" : "Text";
            int id = jpVar2.getId();
            int iE = this.k.e.e();
            xm xmVar = da.e;
            if (xmVar != null) {
                Bundle bundleD = xmVar.d(id, iE, str);
                bundleD.putString("title", title);
                xmVar.c("bd_scroll_end", bundleD);
            }
        }
    }

    @Override // defpackage.ym, defpackage.wi
    public final void m(int i, View view) {
        if (s() && i == 0) {
            return;
        }
        Object tag = view.getTag();
        kb.d(tag, "null cannot be cast to non-null type ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsActionbarViewHolder");
        ((sm) tag).b(this.l.get(i - (s() ? 1 : 0)));
    }
}
