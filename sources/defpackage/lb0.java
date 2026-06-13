package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public final class lb0 extends eu3 {
    public Context b;
    public Runnable c;
    public View d;
    public ButtonWithLoading e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb0(Context context, Runnable runnable) {
        super(context);
        kb.f(context, "context");
        this.b = context;
        this.c = runnable;
        View viewInflate = this.a.inflate(R.layout.item_library_create_category, (ViewGroup) null, false);
        kb.e(viewInflate, "inflater.inflate(R.layou…te_category, null, false)");
        this.d = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.btnCreateCategory);
        kb.e(viewFindViewById, "root.findViewById(R.id.btnCreateCategory)");
        ButtonWithLoading buttonWithLoading = (ButtonWithLoading) viewFindViewById;
        this.e = buttonWithLoading;
        buttonWithLoading.setOnClickListener(new hm3(this, 2));
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        this.d.setBackgroundColor(mcVarB.S1(this.b));
        this.e.setBackground(mcVarB.X1(this.b));
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.d;
    }
}
