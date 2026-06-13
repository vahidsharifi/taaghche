package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.TextView;
import defpackage.y51;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d63 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public y51 a = new y51();
    public MutableLiveData<Boolean> b = new MutableLiveData<>();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.genres.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        kb.f(viewHolder, "holder");
        final p63 p63Var = (p63) viewHolder;
        final y51 y51Var = this.a;
        final MutableLiveData<Boolean> mutableLiveData = this.b;
        kb.f(y51Var, "response");
        kb.f(mutableLiveData, "isEnableButton");
        ViewGroup.LayoutParams layoutParams = p63Var.a.getLayoutParams();
        Context context = p63Var.a.getContext();
        kb.e(context, "view.context");
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.select_small_padding);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.select_large_padding);
        int iC = qk2.c(120.0f, context);
        qk2.c(40.0f, context);
        int iJ = qk2.j(context);
        if (iJ > qk2.i(context)) {
            iC = qk2.c(140.0f, context);
        }
        int i2 = iJ / ((iC + dimensionPixelSize2) + dimensionPixelSize);
        layoutParams.width = (iJ - ((dimensionPixelSize2 + dimensionPixelSize) * i2)) / i2;
        ViewGroup.LayoutParams layoutParams2 = p63Var.a.getLayoutParams();
        Context context2 = p63Var.a.getContext();
        kb.e(context2, "view.context");
        int dimensionPixelSize3 = context2.getResources().getDimensionPixelSize(R.dimen.select_small_padding);
        int dimensionPixelSize4 = context2.getResources().getDimensionPixelSize(R.dimen.select_large_padding);
        int iC2 = qk2.c(120.0f, context2);
        qk2.c(40.0f, context2);
        int iJ2 = qk2.j(context2);
        int i3 = qk2.i(context2);
        if (iJ2 > i3) {
            iC2 = qk2.c(140.0f, context2);
        }
        int i4 = iJ2 / ((iC2 + dimensionPixelSize4) + dimensionPixelSize3);
        layoutParams2.height = iJ2 > i3 ? qk2.c(60.0f, context2) : qk2.c(50.0f, context2);
        final List<y51.a> list = y51Var.genres;
        String str = list.get(i).title;
        boolean z = list.get(i).isSelected;
        ViewCompat.setAccessibilityDelegate(p63Var.a, new o63(list, i));
        final TextView textView = p63Var.b;
        final mc mcVarB = qk3.b();
        textView.setText(str);
        if (z) {
            textView.setBackground(mcVarB.m0(textView.getContext()));
            textView.setTextColor(mcVarB.E1(textView.getContext()));
        } else {
            textView.setBackground(mcVarB.F0(textView.getContext()));
            textView.setTextColor(mcVarB.A1(textView.getContext()));
        }
        p63Var.a.setOnClickListener(new View.OnClickListener() { // from class: n63
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                List list2 = list;
                int i5 = i;
                TextView textView2 = textView;
                mc mcVar = mcVarB;
                MutableLiveData mutableLiveData2 = mutableLiveData;
                p63 p63Var2 = p63Var;
                y51 y51Var2 = y51Var;
                kb.f(textView2, "$this_with");
                kb.f(mutableLiveData2, "$isEnableButton");
                kb.f(p63Var2, "this$0");
                kb.f(y51Var2, "$response");
                boolean z2 = ((y51.a) list2.get(i5)).isSelected;
                if (!z2) {
                    if (z2) {
                        return;
                    }
                    mutableLiveData2.setValue(Boolean.TRUE);
                    ((y51.a) list2.get(i5)).isSelected = true;
                    textView2.setBackground(mcVar.m0(textView2.getContext()));
                    textView2.setTextColor(mcVar.E1(textView2.getContext()));
                    textView2.announceForAccessibility("فعال شد");
                    return;
                }
                ((y51.a) list2.get(i5)).isSelected = false;
                textView2.setBackground(mcVar.F0(textView2.getContext()));
                textView2.setTextColor(mcVar.A1(textView2.getContext()));
                List<y51.a> list3 = y51Var2.genres;
                kb.e(list3, "genreResponse.genres");
                ArrayList arrayList = new ArrayList();
                for (Object obj : list3) {
                    if (((y51.a) obj).isSelected) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(g50.s(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Integer.valueOf(((y51.a) it.next()).Id));
                }
                mutableLiveData2.setValue(Boolean.valueOf(!arrayList2.isEmpty()));
                textView2.announceForAccessibility("غیر فعال شد");
            }
        });
        p63Var.b.setOnTouchListener(new y2(textView, 2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_select_interest, viewGroup, false);
        kb.e(viewInflate, "root");
        return new p63(viewInflate);
    }
}
