package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import defpackage.dk;
import defpackage.xi2;
import ir.mservices.mybook.R;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class wi2 extends dk<zn> {
    public final xi2.a c;
    public final fg1 d;
    public final jp e;
    public final AudioPlayerFragmentViewModel f;
    public final boolean g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi2(xi2.a aVar, fg1 fg1Var, jp jpVar, AudioPlayerFragmentViewModel audioPlayerFragmentViewModel, boolean z) {
        super(aVar);
        kb.f(fg1Var, "onItemDlClick");
        kb.f(audioPlayerFragmentViewModel, "viewModel");
        this.c = aVar;
        this.d = fg1Var;
        this.e = jpVar;
        this.f = audioPlayerFragmentViewModel;
        this.g = z;
        this.h = -1;
    }

    @Override // defpackage.dk
    public final void c(RecyclerView.ViewHolder viewHolder, int i) {
        kb.d(viewHolder, "null cannot be cast to non-null type ir.taaghche.player.ui.viewholder.playerindex.PlayerIndexSelectedItemViewHolder");
        Object obj = this.b.get(i);
        kb.e(obj, "itemsList[position]");
        ((xi2) viewHolder).a((zn) obj);
    }

    @Override // defpackage.dk
    public final void e(RecyclerView.ViewHolder viewHolder, int i) {
        kb.d(viewHolder, "null cannot be cast to non-null type ir.taaghche.player.ui.viewholder.playerindex.PlayerIndexHeaderViewHolder");
        ui2 ui2Var = (ui2) viewHolder;
        Object obj = this.b.get(i);
        kb.e(obj, "itemsList[position]");
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        Context context = ui2Var.b.getRoot().getContext();
        ((ConstraintLayout) ui2Var.b.getRoot().findViewById(R.id.clPlayerIndxeHeaderRoot)).setBackgroundColor(mcVarB.w1(context));
        ui2Var.b.getRoot().findViewById(R.id.vIndexRowBottomLine).setBackgroundColor(mcVarB.r1(context));
        int iH1 = mcVarB.H1(context);
        TextView[] textViewArr = {(AppCompatTextView) ui2Var.b.getRoot().findViewById(R.id.txtSampleFullIndexHeaderTitle)};
        for (int i2 = 0; i2 < 1; i2++) {
            TextView textView = textViewArr[i2];
            if (textView != null) {
                textView.setTextColor(iH1);
            }
        }
    }

    @Override // defpackage.dk
    public final void f(RecyclerView.ViewHolder viewHolder, int i) {
        kb.d(viewHolder, "null cannot be cast to non-null type ir.taaghche.player.ui.viewholder.playerindex.PlayerIndexItemViewHolder");
        Object obj = this.b.get(i);
        kb.e(obj, "itemsList[position]");
        ((vi2) viewHolder).a((zn) obj);
    }

    @Override // defpackage.dk
    public final qk<zn> j(ViewGroup viewGroup, dk.a aVar) {
        kb.f(viewGroup, "parent");
        return new xi2(this.e, !this.g ? xl1.a(LayoutInflater.from(viewGroup.getContext()), viewGroup) : yl1.a(LayoutInflater.from(viewGroup.getContext()), viewGroup), this.f, this.c, this.d, this.g);
    }

    @Override // defpackage.dk
    public final qk l(ViewGroup viewGroup) {
        kb.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_player_index_sample_header, viewGroup, false);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        int i = R.id.txtSampleFullIndexHeaderTitle;
        if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtSampleFullIndexHeaderTitle)) != null) {
            i = R.id.vIndexRowBottomLine;
            View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, R.id.vIndexRowBottomLine);
            if (viewFindChildViewById != null) {
                return new ui2(new zl1(constraintLayout, viewFindChildViewById));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.dk
    public final qk<zn> m(ViewGroup viewGroup, dk.a aVar) {
        kb.f(viewGroup, "parent");
        return new vi2(this.e, !this.g ? xl1.a(LayoutInflater.from(viewGroup.getContext()), viewGroup) : yl1.a(LayoutInflater.from(viewGroup.getContext()), viewGroup), this.f, aVar, this.d, this.g);
    }

    @Override // defpackage.dk
    public final int n(int i) {
        ((zn) this.b.get(i)).isPlayable();
        Object obj = this.b.get(i);
        kb.e(obj, "itemsList[position]");
        zn znVar = (zn) obj;
        if (znVar.getDownloadId() == -123456 && znVar.getType() == -123456) {
            return 0;
        }
        return i == this.h ? 4 : 1;
    }
}
