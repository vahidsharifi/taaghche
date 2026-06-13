package carbon.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import carbon.widget.AutoCompleteEditText;
import carbon.widget.RecyclerView;
import defpackage.a70;
import defpackage.c7;
import defpackage.cm0;
import defpackage.d7;
import defpackage.h61;
import defpackage.hv;
import defpackage.i6;
import defpackage.uz2;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public class a extends LinearLayout {
    public AutoCompleteEditText U;
    public RecyclerView V;
    public uz2<AutoCompleteEditText.b> W;

    /* JADX INFO: renamed from: carbon.widget.a$a, reason: collision with other inner class name */
    public static class C0058a implements a70<AutoCompleteEditText.b> {
        public final TextView a;
        public final View b;

        public C0058a(ViewGroup viewGroup) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.carbon_autocompletelayout_row, viewGroup, false);
            this.b = viewInflate;
            this.a = (TextView) viewInflate.findViewById(R.id.carbon_autoCompleteLayoutRowText);
        }

        @Override // defpackage.a70
        public final void a(AutoCompleteEditText.b bVar) {
            this.a.setText(bVar.c.toString());
        }

        @Override // defpackage.a70
        public final View getView() {
            return this.b;
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.d, R.attr.carbon_autoCompleteLayoutStyle, 0), attributeSet, R.attr.carbon_autoCompleteLayoutStyle);
        this.W = new uz2<>(AutoCompleteEditText.b.class, d7.c);
        n();
    }

    public final void n() {
        View.inflate(getContext(), R.layout.carbon_autocompletelayout, this);
        setOrientation(1);
        this.U = (AutoCompleteEditText) findViewById(R.id.carbon_autoCompleteSearch);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.carbon_autoCompleteResults);
        this.V = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.V.addItemDecoration(new cm0(new ColorDrawable(hv.g(getContext(), R.attr.carbon_dividerColor)), getResources().getDimensionPixelSize(R.dimen.carbon_1dip)));
        this.V.setAdapter(this.W);
        this.U.setOnFilterListener(new i6(this));
        this.W.a = new RecyclerView.b() { // from class: gg
            @Override // carbon.widget.RecyclerView.b
            public final void a(Object obj, int i) {
                this.a.U.t(((AutoCompleteEditText.b) obj).b.toString());
            }
        };
    }

    public void setDataProvider(AutoCompleteEditText.a aVar) {
        this.U.setDataProvider(aVar);
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.d, R.attr.carbon_autoCompleteLayoutStyle, 0), attributeSet, i);
        this.W = new uz2<>(AutoCompleteEditText.b.class, c7.d);
        n();
    }
}
