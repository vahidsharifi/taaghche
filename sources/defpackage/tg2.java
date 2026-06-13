package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.dk;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class tg2 extends dk<wk0> {
    public final int c;
    public int d;

    public tg2(dk.a aVar, int i) {
        super(aVar);
        this.c = i;
        this.d = -1;
    }

    @Override // defpackage.dk
    public final void c(RecyclerView.ViewHolder viewHolder, int i) {
        kb.d(viewHolder, "null cannot be cast to non-null type ir.taaghche.player.ui.viewholder.playbackspeed.PlaybackSpeedDialogSelectedViewHolder");
        Object obj = this.b.get(i);
        kb.e(obj, "itemsList[position]");
        ((ug2) viewHolder).a((wk0) obj);
    }

    @Override // defpackage.dk
    public final void e(RecyclerView.ViewHolder viewHolder, int i) {
    }

    @Override // defpackage.dk
    public final void f(RecyclerView.ViewHolder viewHolder, int i) {
        kb.d(viewHolder, "null cannot be cast to non-null type ir.taaghche.player.ui.viewholder.playbackspeed.PlaybackSpeedDialogViewHolder");
        Object obj = this.b.get(i);
        kb.e(obj, "itemsList[position]");
        ((vg2) viewHolder).a((wk0) obj);
    }

    @Override // defpackage.dk
    public final qk<wk0> j(ViewGroup viewGroup, dk.a aVar) {
        kb.f(viewGroup, "parent");
        wl1 wl1VarA = wl1.a(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Context context = wl1VarA.a.getContext();
        kb.e(context, "viewBinding.root.context");
        return new ug2(wl1VarA, this.a, q(context));
    }

    @Override // defpackage.dk
    public final qk<wk0> m(ViewGroup viewGroup, dk.a aVar) {
        kb.f(viewGroup, "parent");
        wl1 wl1VarA = wl1.a(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Context context = wl1VarA.a.getContext();
        kb.e(context, "viewBinding.root.context");
        return new vg2(wl1VarA, this.a, q(context));
    }

    @Override // defpackage.dk
    public final int n(int i) {
        return i == this.d ? 4 : 1;
    }

    public final int q(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ContextWrapper contextWrapper = (ContextWrapper) context;
        Context baseContext = contextWrapper.getBaseContext();
        kb.d(baseContext, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) baseContext).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return (int) ((this.c - (h(contextWrapper.getResources().getDimension(R.dimen.item_default_speed_width) / displayMetrics.density, context) * this.b.size())) / (this.b.size() - 1));
    }
}
