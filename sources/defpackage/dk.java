package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class dk<T> extends RecyclerView.Adapter<qk<T>> {
    public a a;
    public ArrayList<T> b = new ArrayList<>();

    public interface a {
        void i1(int i, View view);
    }

    public dk(a aVar) {
        this.a = aVar;
    }

    public void b(RecyclerView.ViewHolder viewHolder, int i) {
    }

    public void c(RecyclerView.ViewHolder viewHolder, int i) {
    }

    public void d(RecyclerView.ViewHolder viewHolder, int i) {
    }

    public void e(RecyclerView.ViewHolder viewHolder, int i) {
    }

    public abstract void f(RecyclerView.ViewHolder viewHolder, int i);

    public void g(RecyclerView.ViewHolder viewHolder, int i) {
    }

    public final T getItem(int i) {
        return this.b.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return n(i);
    }

    public final float h(float f, Context context) {
        return (context.getResources().getDisplayMetrics().densityDpi / 160) * f;
    }

    public qk i(ViewGroup viewGroup) {
        kb.f(viewGroup, "parent");
        RecyclerView.ViewHolder viewHolderCreateViewHolder = super.createViewHolder(viewGroup, 0);
        kb.e(viewHolderCreateViewHolder, "super.createViewHolder(parent, 0)");
        return (qk) viewHolderCreateViewHolder;
    }

    public qk<T> j(ViewGroup viewGroup, a aVar) {
        kb.f(viewGroup, "parent");
        RecyclerView.ViewHolder viewHolderCreateViewHolder = super.createViewHolder(viewGroup, 0);
        kb.e(viewHolderCreateViewHolder, "super.createViewHolder(parent, 0)");
        return (qk) viewHolderCreateViewHolder;
    }

    public qk k(ViewGroup viewGroup) {
        kb.f(viewGroup, "parent");
        RecyclerView.ViewHolder viewHolderCreateViewHolder = super.createViewHolder(viewGroup, 0);
        kb.e(viewHolderCreateViewHolder, "super.createViewHolder(parent, 0)");
        return (qk) viewHolderCreateViewHolder;
    }

    public qk l(ViewGroup viewGroup) {
        kb.f(viewGroup, "parent");
        RecyclerView.ViewHolder viewHolderCreateViewHolder = super.createViewHolder(viewGroup, 0);
        kb.e(viewHolderCreateViewHolder, "super.createViewHolder(parent, 0)");
        return (qk) viewHolderCreateViewHolder;
    }

    public abstract qk<T> m(ViewGroup viewGroup, a aVar);

    public int n(int i) {
        return 1;
    }

    public qk<T> o(ViewGroup viewGroup, a aVar) {
        kb.f(viewGroup, "parent");
        RecyclerView.ViewHolder viewHolderCreateViewHolder = super.createViewHolder(viewGroup, 0);
        kb.e(viewHolderCreateViewHolder, "super.createViewHolder(parent, 0)");
        return (qk) viewHolderCreateViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        qk qkVar = (qk) viewHolder;
        kb.f(qkVar, "viewHolder");
        int itemViewType = getItemViewType(i);
        if (itemViewType == 0) {
            e(qkVar, i);
            return;
        }
        if (itemViewType == 1) {
            f(qkVar, i);
            return;
        }
        if (itemViewType == 2) {
            d(qkVar, i);
            return;
        }
        if (itemViewType == 3) {
            g(qkVar, i);
            return;
        }
        if (itemViewType == 4) {
            c(qkVar, i);
        } else if (itemViewType != 5) {
            f(qkVar, i);
        } else {
            b(qkVar, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "parent");
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? m(viewGroup, this.a) : i(viewGroup) : j(viewGroup, this.a) : o(viewGroup, this.a) : k(viewGroup) : m(viewGroup, this.a) : l(viewGroup);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void p(ArrayList<T> arrayList) {
        kb.f(arrayList, FirebaseAnalytics.Param.ITEMS);
        this.b = arrayList;
        notifyDataSetChanged();
    }
}
