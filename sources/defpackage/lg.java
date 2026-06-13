package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.dk;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class lg extends dk<wk0> {
    public int c;

    public lg(dk.a aVar) {
        super(aVar);
    }

    @Override // defpackage.dk
    public final void c(RecyclerView.ViewHolder viewHolder, int i) {
        kb.d(viewHolder, "null cannot be cast to non-null type ir.taaghche.player.ui.viewholder.autoturnoff.AutoTurnOffSelectedDialogViewHolder");
        ng ngVar = (ng) viewHolder;
        Object obj = this.b.get(i);
        kb.e(obj, "itemsList[position]");
        ((AppCompatImageView) ngVar.b.getRoot().findViewById(R.id.imgAutoTurnOffCheck)).setVisibility(0);
        ((AppCompatTextView) ngVar.b.getRoot().findViewById(R.id.txtRowTurnOffTime)).setText(((wk0) obj).a);
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        ngVar.b.getRoot().setBackgroundColor(mcVarB.w1(ngVar.b.getRoot().getContext()));
        ngVar.b.getRoot().findViewById(R.id.vPlaybackLineTop).setBackgroundColor(mcVarB.r1(ngVar.b.getRoot().getContext()));
        ((AppCompatTextView) ngVar.b.getRoot().findViewById(R.id.txtRowTurnOffTime)).setTextColor(mcVarB.Y(ngVar.b.getRoot().getContext()));
        int iY = mcVarB.Y(ngVar.b.getRoot().getContext());
        ImageView[] imageViewArr = {(AppCompatImageView) ngVar.b.getRoot().findViewById(R.id.imgAutoTurnOffCheck)};
        for (int i2 = 0; i2 < 1; i2++) {
            ImageView imageView = imageViewArr[i2];
            if (imageView != null) {
                imageView.setColorFilter(iY);
            }
        }
    }

    @Override // defpackage.dk
    public final void f(RecyclerView.ViewHolder viewHolder, int i) {
        kb.d(viewHolder, "null cannot be cast to non-null type ir.taaghche.player.ui.viewholder.autoturnoff.AutoTurnOffDialogViewHolder");
        mg mgVar = (mg) viewHolder;
        Object obj = this.b.get(i);
        kb.e(obj, "itemsList[position]");
        ((AppCompatImageView) mgVar.b.getRoot().findViewById(R.id.imgAutoTurnOffCheck)).setVisibility(8);
        ((AppCompatTextView) mgVar.b.getRoot().findViewById(R.id.txtRowTurnOffTime)).setText(((wk0) obj).a);
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        mgVar.b.getRoot().setBackgroundColor(mcVarB.w1(mgVar.b.getRoot().getContext()));
        int iH1 = mcVarB.H1(mgVar.b.getRoot().getContext());
        TextView[] textViewArr = {(AppCompatTextView) mgVar.b.getRoot().findViewById(R.id.txtRowTurnOffTime)};
        for (int i2 = 0; i2 < 1; i2++) {
            TextView textView = textViewArr[i2];
            if (textView != null) {
                textView.setTextColor(iH1);
            }
        }
        mgVar.b.getRoot().findViewById(R.id.vPlaybackLineTop).setBackgroundColor(mcVarB.r1(mgVar.b.getRoot().getContext()));
    }

    @Override // defpackage.dk
    public final qk<wk0> j(ViewGroup viewGroup, dk.a aVar) {
        kb.f(viewGroup, "parent");
        return new ng(ul1.a(LayoutInflater.from(viewGroup.getContext()), viewGroup), this.a);
    }

    @Override // defpackage.dk
    public final qk<wk0> m(ViewGroup viewGroup, dk.a aVar) {
        kb.f(viewGroup, "parent");
        return new mg(ul1.a(LayoutInflater.from(viewGroup.getContext()), viewGroup), this.a);
    }

    @Override // defpackage.dk
    public final int n(int i) {
        return i == this.c ? 4 : 1;
    }
}
