package defpackage;

import android.view.View;
import carbon.widget.DropDown;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ko0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ko0(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                DropDown.c cVar = (DropDown.c) this.b;
                DropDown.k kVar = (DropDown.k) this.c;
                cVar.getClass();
                cVar.b(kVar.itemView, kVar.getAdapterPosition());
                break;
            case 1:
                to toVar = (to) this.b;
                md3 md3Var = (md3) this.c;
                boolean z = to.l0;
                toVar.getClass();
                toVar.h0 = md3Var.id;
                toVar.f0.setText(md3Var.title);
                toVar.x3(md3Var.title);
                toVar.T.k = md3Var.id;
                toVar.n3();
                break;
            default:
                je jeVar = (je) this.b;
                bg bgVar = (bg) this.c;
                int i = je.r;
                jeVar.i(bgVar);
                break;
        }
    }
}
