package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.hq;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class fq extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public FragmentActivity a;
    public qm b;
    public pk0 c;
    public String d;
    public String e;

    public fq(FragmentActivity fragmentActivity, qm qmVar) {
        this.a = fragmentActivity;
        b(qmVar, false, null, this.d, this.e);
    }

    public final void b(qm qmVar, boolean z, pk0 pk0Var, String str, String str2) {
        if (qmVar == null) {
            qmVar = new qm();
        }
        this.b = qmVar;
        if (pk0Var == null) {
            pk0Var = new pk0();
        }
        this.c = pk0Var;
        if (str == null) {
            str = "";
        }
        this.d = str;
        if (str2 == null) {
            str2 = "";
        }
        this.e = str2;
        if (z) {
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        qm qmVar = this.b;
        if (qmVar == null) {
            return 0;
        }
        return (qmVar.getBooks().length / 5) + (this.b.getBooks().length % 5 != 0 ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = i * 5;
        int i3 = this.b.getBooks().length > i2 ? i2 : -1;
        int i4 = i2 + 1;
        if (this.b.getBooks().length <= i4) {
            i4 = -1;
        }
        int i5 = i2 + 2;
        if (this.b.getBooks().length <= i5) {
            i5 = -1;
        }
        int i6 = i2 + 3;
        if (this.b.getBooks().length <= i6) {
            i6 = -1;
        }
        int i7 = i2 + 4;
        if (this.b.getBooks().length <= i7) {
            i7 = -1;
        }
        hq hqVar = (hq) viewHolder;
        ArrayList arrayList = new ArrayList(Arrays.asList(this.b.getBooks()));
        pk0 pk0Var = this.c;
        String str = this.e;
        if (i3 != -1) {
            hq.a.a(hqVar.c, arrayList, i3, pk0Var, str);
            hqVar.c.a.setVisibility(0);
        } else {
            hqVar.c.a.setVisibility(8);
        }
        if (i4 != -1) {
            hq.a.a(hqVar.d, arrayList, i4, pk0Var, str);
            hqVar.d.a.setVisibility(0);
        } else {
            hqVar.d.a.setVisibility(8);
        }
        if (i5 != -1) {
            hq.a.a(hqVar.e, arrayList, i5, pk0Var, str);
            hqVar.e.a.setVisibility(0);
        } else {
            hqVar.e.a.setVisibility(8);
        }
        if (i6 != -1) {
            hq.a.a(hqVar.f, arrayList, i6, pk0Var, str);
            hqVar.f.a.setVisibility(0);
        } else {
            hqVar.f.a.setVisibility(8);
        }
        if (i7 == -1) {
            hqVar.g.a.setVisibility(8);
        } else {
            hq.a.a(hqVar.g, arrayList, i7, pk0Var, str);
            hqVar.g.a.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new hq(this.a, LayoutInflater.from(this.a).inflate(R.layout.item_vitrin_fill_row, viewGroup, false));
    }
}
