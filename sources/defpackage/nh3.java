package defpackage;

import android.content.Context;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.recyclerview.widget.DiffUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class nh3 extends ek implements Filterable {
    public static final DiffUtil.ItemCallback<x42> g = new a();
    public ArrayList<bp1> c;
    public int d;
    public String e;
    public final b f;

    public static final class a extends DiffUtil.ItemCallback<x42> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(x42 x42Var, x42 x42Var2) {
            kb.f(x42Var, "oldItem");
            kb.f(x42Var2, "newItem");
            return false;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(x42 x42Var, x42 x42Var2) {
            kb.f(x42Var, "oldItem");
            kb.f(x42Var2, "newItem");
            return false;
        }
    }

    public static final class b extends Filter {
        public b() {
        }

        @Override // android.widget.Filter
        public final Filter.FilterResults performFiltering(CharSequence charSequence) {
            List arrayList;
            bp1 bp1Var;
            ArrayList<n43> suggestions;
            nh3 nh3Var = nh3.this;
            ArrayList<bp1> arrayList2 = nh3Var.c;
            if (arrayList2 == null || (bp1Var = arrayList2.get(nh3Var.d)) == null || (suggestions = bp1Var.getSuggestions()) == null) {
                arrayList = new ArrayList();
            } else {
                nh3 nh3Var2 = nh3.this;
                ArrayList arrayList3 = new ArrayList(g50.s(suggestions, 10));
                for (n43 n43Var : suggestions) {
                    n43Var.term = nh3Var2.e;
                    arrayList3.add(new x42(n43Var, 0));
                }
                arrayList = j50.H(arrayList3);
            }
            Filter.FilterResults filterResults = new Filter.FilterResults();
            filterResults.values = arrayList;
            filterResults.count = arrayList.size();
            return filterResults;
        }

        @Override // android.widget.Filter
        public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            nh3 nh3Var = nh3.this;
            Object obj = filterResults != null ? filterResults.values : null;
            kb.d(obj, "null cannot be cast to non-null type kotlin.collections.MutableList<ir.mservices.presentation.recyclerview.base.multiview.MultiItemData>");
            if ((obj instanceof xn1) && !(obj instanceof zn1)) {
                qp3.c(obj, "kotlin.collections.MutableList");
                throw null;
            }
            try {
                nh3Var.submitList((List) obj);
            } catch (ClassCastException e) {
                kb.k(e, qp3.class.getName());
                throw e;
            }
        }
    }

    public nh3(Context context, oh3 oh3Var) {
        super(context, oh3Var, g);
        this.e = "";
        this.f = new b();
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        return this.f;
    }
}
