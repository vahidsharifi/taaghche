package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.RelativeLayout;
import ir.mservices.mybook.R;
import ir.mservices.mybook.viewholder.CommentViewHolder;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zm extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final LayoutInflater a;
    public List<b60> b;
    public Runnable c;
    public oi3 d;

    public class a extends RecyclerView.ViewHolder {
        public CommentViewHolder a;

        public a(RelativeLayout relativeLayout) {
            super(relativeLayout);
            this.a = new CommentViewHolder(zm.this.d, relativeLayout, 4);
        }
    }

    public zm(Context context, oi3 oi3Var) {
        this.d = oi3Var;
        this.a = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<b60> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof a) {
            a aVar = (a) viewHolder;
            b60 b60Var = this.b.get(i);
            aVar.a.g(b60Var, new qu1(aVar, b60Var, 2));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a((RelativeLayout) this.a.inflate(R.layout.item_comment, viewGroup, false));
    }
}
