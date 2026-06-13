package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.viewholder.QuoteViewHolder;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sn extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final LayoutInflater a;
    public List<eo2> b;
    public MservicesActivity c;
    public Runnable d;
    public oi3 e;
    public boolean f;

    public class a extends RecyclerView.ViewHolder {
        public QuoteViewHolder a;

        public a(MservicesActivity mservicesActivity, View view) {
            super(view);
            this.a = new QuoteViewHolder(mservicesActivity, sn.this.e, view, 4);
        }
    }

    public sn(MservicesActivity mservicesActivity, oi3 oi3Var) {
        this.a = LayoutInflater.from(mservicesActivity);
        this.c = mservicesActivity;
        this.e = oi3Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof a) {
            a aVar = (a) viewHolder;
            eo2 eo2Var = this.b.get(i);
            aVar.getClass();
            qn qnVar = new qn(aVar, eo2Var);
            rn rnVar = new rn(aVar);
            QuoteViewHolder quoteViewHolder = aVar.a;
            quoteViewHolder.z = sn.this.f;
            quoteViewHolder.d(eo2Var, qnVar, rnVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(this.c, this.a.inflate(R.layout.item_quote, viewGroup, false));
    }
}
