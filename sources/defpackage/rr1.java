package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.FrameLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class rr1 extends RecyclerView.Adapter<a> {
    public Context a;
    public ArrayList<qr1> b;
    public View c;

    public final class a extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int f = 0;
        public View a;
        public final TextView b;
        public final TextView c;
        public final ImageView d;

        public a(View view) {
            super(view);
            this.a = view;
            View viewFindViewById = view.findViewById(R.id.frame);
            kb.e(viewFindViewById, "view.findViewById(R.id.frame)");
            View viewFindViewById2 = this.a.findViewById(R.id.txtCount);
            kb.e(viewFindViewById2, "view.findViewById(R.id.txtCount)");
            TextView textView = (TextView) viewFindViewById2;
            this.b = textView;
            View viewFindViewById3 = this.a.findViewById(R.id.txtTitle);
            kb.e(viewFindViewById3, "view.findViewById(R.id.txtTitle)");
            TextView textView2 = (TextView) viewFindViewById3;
            this.c = textView2;
            View viewFindViewById4 = this.a.findViewById(R.id.imgCategory);
            kb.e(viewFindViewById4, "view.findViewById(R.id.imgCategory)");
            this.d = (ImageView) viewFindViewById4;
            mc mcVarB = qk3.b();
            kb.e(mcVarB, "getCurrentTheme()");
            ((FrameLayout) viewFindViewById).setBackgroundColor(mcVarB.S1(rr1.this.a));
            textView2.setTextColor(mcVarB.Q1(rr1.this.a));
            textView.setTextColor(mcVarB.S(rr1.this.a));
        }
    }

    public rr1(Context context, ArrayList<qr1> arrayList) {
        kb.f(context, "context");
        kb.f(arrayList, FirebaseAnalytics.Param.ITEMS);
        this.a = context;
        this.b = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        kb.f(aVar, "holder");
        qr1 qr1Var = this.b.get(i);
        kb.e(qr1Var, "items[position]");
        qr1 qr1Var2 = qr1Var;
        int i2 = qr1Var2.c;
        if (i2 == -1) {
            aVar.b.setText("-");
        } else {
            aVar.b.setText(tf3.b(String.valueOf(i2)));
        }
        aVar.c.setText(qr1Var2.b);
        aVar.d.setImageResource(qr1Var2.d);
        aVar.a.setOnClickListener(new t31(rr1.this, qr1Var2, 2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(this.a).inflate(R.layout.item_library_default_category, viewGroup, false);
        kb.e(viewInflate, "from(context).inflate(R.…_category, parent, false)");
        this.c = viewInflate;
        viewInflate.getLayoutParams().width = ap.n();
        View view = this.c;
        if (view == null) {
            kb.m("root");
            throw null;
        }
        view.getLayoutParams().height = ap.n() * 1;
        View view2 = this.c;
        if (view2 != null) {
            return new a(view2);
        }
        kb.m("root");
        throw null;
    }
}
