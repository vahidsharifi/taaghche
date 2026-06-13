package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.taaghche.generics.base.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ds3 extends ud1 {
    public static final /* synthetic */ int C = 0;
    public View A;
    public View B;
    public oi3 p;
    public jp q;
    public List<qs1> r;
    public View s;
    public TextView y;
    public View z;

    @Override // ir.taaghche.generics.base.d
    public final void A2(mc mcVar) {
        View view = this.s;
        if (view != null) {
            view.setBackgroundColor(mcVar.k1(this.h));
            this.y.setTextColor(mcVar.S(this.h));
            this.z.setBackgroundColor(mcVar.u0(this.h));
            this.B.setBackgroundColor(mcVar.u0(this.h));
            this.A.setBackgroundColor(mcVar.u0(this.h));
        }
    }

    @Override // ir.taaghche.generics.base.d, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.q = jp.deserialize(arguments);
        this.r = (List) new y71().d(arguments.getString("BUNDLE"), new cs3().b);
    }

    @Override // ir.taaghche.generics.base.d
    public final String w2() {
        return getString(R.string.add_book_to_userCategory);
    }

    @Override // ir.taaghche.generics.base.d
    public final List<d.a> y2() {
        ArrayList arrayList = new ArrayList();
        for (qs1 qs1Var : this.r) {
            final int iIndexOf = this.r.indexOf(qs1Var);
            arrayList.add(new d.b(qs1Var.getTitle(), qs1Var.isChecked(), new CompoundButton.OnCheckedChangeListener() { // from class: as3
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    ds3 ds3Var = this.a;
                    ds3Var.r.get(iIndexOf).setChecked(z);
                }
            }));
        }
        return arrayList;
    }

    @Override // ir.taaghche.generics.base.d
    public final View z2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.item_sticky_footer_category_manager, viewGroup, false);
        this.s = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(R.id.addCategory);
        TextView textView2 = (TextView) this.s.findViewById(R.id.register);
        this.y = (TextView) this.s.findViewById(R.id.cancel);
        this.z = this.s.findViewById(R.id.topDivider);
        this.A = this.s.findViewById(R.id.bottomDivider);
        this.B = this.s.findViewById(R.id.midleDivider);
        int i = 2;
        textView.setOnClickListener(new ty(this, i));
        textView2.setOnClickListener(new sy(this, i));
        this.y.setOnClickListener(new yy(this, i));
        return this.s;
    }
}
