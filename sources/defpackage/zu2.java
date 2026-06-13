package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.dk;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.ItemReadingReminderTimeBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class zu2 extends dk<wu2> {
    public int c;

    public zu2(dk.a aVar) {
        super(aVar);
    }

    @Override // defpackage.dk
    public final void f(RecyclerView.ViewHolder viewHolder, int i) {
        this.c = i % this.b.size();
        kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.readingtime.ui.viewholder.RemindingTimeViewHolder");
        av2 av2Var = (av2) viewHolder;
        Object obj = this.b.get(this.c);
        kb.e(obj, "itemsList[itemPosition]");
        ((AppCompatTextView) av2Var.b.getRoot().findViewById(R.id.txtPickerValue)).setText(((wu2) obj).a);
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        int iH1 = mcVarB.H1(av2Var.b.getRoot().getContext());
        TextView[] textViewArr = {(AppCompatTextView) av2Var.b.getRoot().findViewById(R.id.txtPickerValue)};
        for (int i2 = 0; i2 < 1; i2++) {
            TextView textView = textViewArr[i2];
            if (textView != null) {
                textView.setTextColor(iH1);
            }
        }
    }

    @Override // defpackage.dk, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return Integer.MAX_VALUE;
    }

    @Override // defpackage.dk, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 1;
    }

    @Override // defpackage.dk
    public final qk<wu2> m(ViewGroup viewGroup, dk.a aVar) {
        kb.f(viewGroup, "parent");
        ItemReadingReminderTimeBinding itemReadingReminderTimeBindingInflate = ItemReadingReminderTimeBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
        kb.e(itemReadingReminderTimeBindingInflate, "inflate(LayoutInflater.from(parent.context))");
        return new av2(itemReadingReminderTimeBindingInflate, this.a);
    }
}
