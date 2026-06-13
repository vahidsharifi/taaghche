package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import defpackage.dk;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.ItemReadingReminderDaysBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class xu2 extends dk<wu2> {
    public ViewGroup c;

    public xu2(dk.a aVar) {
        super(aVar);
    }

    @Override // defpackage.dk
    public final void f(RecyclerView.ViewHolder viewHolder, int i) {
        float f;
        float f2;
        float f3;
        wu2 item = getItem(i);
        kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.readingtime.ui.viewholder.RemindingDaysViewHolder");
        yu2 yu2Var = (yu2) viewHolder;
        ViewGroup viewGroup = this.c;
        if (viewGroup == null) {
            kb.m("parent");
            throw null;
        }
        Context context = viewGroup.getContext();
        kb.e(context, "parent.context");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            Display display = context.getDisplay();
            if (display != null) {
                display.getRealMetrics(displayMetrics);
            }
        } else {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            kb.d(baseContext, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) baseContext).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        int i3 = 1;
        if (context.getResources().getConfiguration().orientation != 2) {
            f = displayMetrics.widthPixels;
            f2 = f;
            f3 = 0.2f;
        } else {
            f = displayMetrics.widthPixels;
            f2 = f;
            f3 = 0.5f;
        }
        yu2Var.e = (int) (((f2 - (f * f3)) - (h(context.getResources().getDimension(R.dimen.reminding_day_item_width) / displayMetrics.density, context) * this.b.size())) / (this.b.size() - 1));
        kb.f(item, "item");
        Context context2 = yu2Var.b.getRoot().getContext();
        kb.e(context2, "context");
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        if (i2 >= 30) {
            Display display2 = context2.getDisplay();
            if (display2 != null) {
                display2.getRealMetrics(displayMetrics2);
            }
        } else {
            Context baseContext2 = ((ContextWrapper) context2).getBaseContext();
            kb.d(baseContext2, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) baseContext2).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics2);
        }
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams((int) context2.getResources().getDimension(R.dimen.reminding_day_item_width), 0);
        layoutParams.dimensionRatio = context2.getString(R.string.reminding_day_item_dimen_ration);
        layoutParams.leftToLeft = 0;
        layoutParams.topToTop = 0;
        if (yu2Var.getAdapterPosition() != yu2Var.d) {
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = yu2Var.e;
        }
        ((MaterialCardView) yu2Var.b.getRoot().findViewById(R.id.cvRemindingDayCard)).setLayoutParams(layoutParams);
        ((AppCompatTextView) yu2Var.b.getRoot().findViewById(R.id.txtDayName)).setText(item.a);
        yu2Var.a(item.c);
        ((MaterialCardView) yu2Var.b.getRoot().findViewById(R.id.cvRemindingDayCard)).setOnClickListener(new zj3(yu2Var, item, i3));
    }

    @Override // defpackage.dk
    public final qk<wu2> m(ViewGroup viewGroup, dk.a aVar) {
        kb.f(viewGroup, "parent");
        this.c = viewGroup;
        ItemReadingReminderDaysBinding itemReadingReminderDaysBindingInflate = ItemReadingReminderDaysBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
        kb.e(itemReadingReminderDaysBindingInflate, "inflate(LayoutInflater.from(parent.context))");
        return new yu2(itemReadingReminderDaysBindingInflate, aVar, this.b.size() - 1);
    }
}
