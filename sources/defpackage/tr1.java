package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tr1 extends eu3 {
    public Context b;
    public ArrayList<qr1> c;
    public final View d;
    public final RecyclerView e;

    public static final class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
            kb.f(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            kb.f(recyclerView, "recyclerView");
            tr1 tr1Var = tr1.this;
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            tr1Var.b(layoutManager != null ? layoutManager.onSaveInstanceState() : null);
            super.onScrolled(recyclerView, i, i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr1(Context context, ArrayList<qr1> arrayList) {
        super(context);
        kb.f(context, "context");
        this.b = context;
        this.c = arrayList;
        View viewInflate = this.a.inflate(R.layout.item_library_default_category_root, (ViewGroup) null, false);
        kb.e(viewInflate, "inflater.inflate(R.layou…tegory_root, null, false)");
        this.d = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.headerContentTitle);
        kb.e(viewFindViewById, "root.findViewById(R.id.headerContentTitle)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.rcvLayout);
        kb.e(viewFindViewById2, "root.findViewById(R.id.rcvLayout)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.e = recyclerView;
        recyclerView.addItemDecoration(new sr1(this.b));
        recyclerView.setLayoutManager(new LinearLayoutManager(this.b, 0, true));
        recyclerView.setAdapter(new rr1(this.b, this.c));
        recyclerView.addOnScrollListener(new a());
        textView.setText(this.b.getString(R.string.default_library_category));
        mc mcVarB = qk3.b();
        if (mcVarB != null) {
            viewInflate.setBackground(mcVarB.L(this.b));
            textView.setTextColor(mcVarB.Q1(this.b));
        }
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.d;
    }

    public abstract void b(Parcelable parcelable);

    public final void c(Parcelable parcelable) {
        if (parcelable != null) {
            RecyclerView.LayoutManager layoutManager = this.e.getLayoutManager();
            kb.c(layoutManager);
            layoutManager.onRestoreInstanceState(parcelable);
        } else {
            RecyclerView.LayoutManager layoutManager2 = this.e.getLayoutManager();
            kb.c(layoutManager2);
            layoutManager2.scrollToPosition(0);
        }
    }
}
