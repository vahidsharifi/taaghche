package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.lp0;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class st1 extends eu3 {
    public MainActivity b;
    public View c;
    public TextView d;
    public TextView e;
    public ImageView f;
    public View g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st1(MainActivity mainActivity) {
        super(mainActivity);
        kb.f(mainActivity, "activity");
        this.b = mainActivity;
        View viewInflate = this.a.inflate(R.layout.item_library_list_category, (ViewGroup) null, false);
        kb.e(viewInflate, "inflater.inflate(R.layou…st_category, null, false)");
        this.c = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.txtTitle);
        kb.e(viewFindViewById, "root.findViewById(R.id.txtTitle)");
        this.d = (TextView) viewFindViewById;
        View viewFindViewById2 = this.c.findViewById(R.id.txtSubtitle);
        kb.e(viewFindViewById2, "root.findViewById(R.id.txtSubtitle)");
        this.e = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.c.findViewById(R.id.imgEdit);
        kb.e(viewFindViewById3, "root.findViewById(R.id.imgEdit)");
        this.f = (ImageView) viewFindViewById3;
        View viewFindViewById4 = this.c.findViewById(R.id.bottom_divider);
        kb.e(viewFindViewById4, "root.findViewById(R.id.bottom_divider)");
        this.g = viewFindViewById4;
        this.f.setColorFilter(ViewCompat.MEASURED_STATE_MASK);
        mc mcVarB = qk3.b();
        if (mcVarB != null) {
            this.c.setBackgroundColor(mcVarB.S1(this.b));
            this.g.setBackgroundColor(mcVarB.u0(this.b));
            this.d.setTextColor(mcVarB.Q1(this.b));
            this.e.setTextColor(mcVarB.S(this.b));
            this.f.setColorFilter(mcVarB.A(this.b));
        }
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.c;
    }

    public final void b(final qs1 qs1Var, final lp0.a aVar) {
        kb.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.d.setText(qs1Var.getTitle());
        this.e.setText(tf3.b(qs1Var.getBookCount() + ' ' + this.b.getString(R.string.library_book)));
        this.f.setOnClickListener(new View.OnClickListener() { // from class: rt1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                st1 st1Var = this.a;
                qs1 qs1Var2 = qs1Var;
                lp0.a aVar2 = aVar;
                kb.f(st1Var, "this$0");
                kb.f(aVar2, "$listener");
                MainActivity mainActivity = st1Var.b;
                mainActivity.getClass();
                if (!wv2.m()) {
                    mainActivity.U(null, mainActivity.getString(R.string.network_error_message_library_category), mainActivity.getString(R.string.ok), null);
                    return;
                }
                lp0 lp0Var = new lp0();
                Bundle bundle = new Bundle();
                bundle.putSerializable("USER_CATEGORY", qs1Var2);
                bundle.putSerializable("ON_DELETE", aVar2);
                lp0Var.setArguments(bundle);
                lp0Var.show(mainActivity.getSupportFragmentManager(), "");
            }
        });
        this.c.setOnClickListener(new wk1(this, qs1Var, 1));
    }
}
