package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.tp;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class up extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public MainActivity a;
    public qm b;
    public pk0 c;
    public String d;
    public String e;

    public up(MainActivity mainActivity, qm qmVar) {
        this.a = mainActivity;
        b(qmVar, false, null, this.e, this.d);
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
        if (str2 == null) {
            str2 = "";
        }
        this.d = str2;
        if (str == null) {
            str = "";
        }
        this.e = str;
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
        return (qmVar.getBooks().length / 3) + (this.b.getBooks().length % 3 != 0 ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        int i2;
        int i3;
        pk0 pk0Var;
        boolean z;
        ArrayList arrayList;
        String str2 = this.b.getRankTitles().length > i ? this.b.getRankTitles()[i] : null;
        int i4 = i * 3;
        int i5 = this.b.getBooks().length > i4 ? i4 : -1;
        int i6 = i4 + 1;
        int i7 = this.b.getBooks().length > i6 ? i6 : -1;
        int i8 = i4 + 2;
        if (this.b.getBooks().length <= i8) {
            i8 = -1;
        }
        tp tpVar = (tp) viewHolder;
        ArrayList arrayList2 = new ArrayList(Arrays.asList(this.b.getBooks()));
        int i9 = this.b.getRankTitles().length == 0 ? i5 + 1 : 1;
        boolean z2 = this.b.showPrice;
        pk0 pk0Var2 = this.c;
        String str3 = this.d;
        String.valueOf(this.a.e.d().id);
        if (ma0.m(str2)) {
            tpVar.d.setVisibility(8);
        } else {
            tpVar.b.setText(str2);
            tpVar.d.setVisibility(0);
        }
        if (i5 != -1) {
            i2 = 0;
            i3 = 8;
            str = str3;
            tp.a.a(tpVar.e, arrayList2, i5, i9, z2, pk0Var2, str3);
            tpVar.e.a.setVisibility(0);
        } else {
            str = str3;
            i2 = 0;
            i3 = 8;
            tpVar.e.a.setVisibility(8);
        }
        if (i7 != -1) {
            int i10 = i7;
            pk0Var = pk0Var2;
            z = z2;
            arrayList = arrayList2;
            tp.a.a(tpVar.f, arrayList2, i10, i9 + 1, z2, pk0Var, str);
            tpVar.f.a.setVisibility(i2);
        } else {
            pk0Var = pk0Var2;
            z = z2;
            arrayList = arrayList2;
            tpVar.f.a.setVisibility(i3);
        }
        if (i8 == -1) {
            tpVar.g.a.setVisibility(i3);
        } else {
            tp.a.a(tpVar.g, arrayList, i8, i9 + 2, z, pk0Var, str);
            tpVar.g.a.setVisibility(i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new tp(this.a, LayoutInflater.from(this.a).inflate(R.layout.item_ranked_column, viewGroup, false));
    }
}
