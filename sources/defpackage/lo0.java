package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.DropDown;
import defpackage.qn3;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lo0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ RecyclerView.ViewHolder c;

    public /* synthetic */ lo0(Object obj, RecyclerView.ViewHolder viewHolder, int i) {
        this.a = i;
        this.b = obj;
        this.c = viewHolder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        en3 transactionBook;
        switch (this.a) {
            case 0:
                DropDown.d dVar = (DropDown.d) this.b;
                DropDown.e eVar = (DropDown.e) this.c;
                dVar.getClass();
                dVar.b(eVar.itemView, eVar.getAdapterPosition());
                break;
            default:
                cn3 cn3Var = (cn3) this.b;
                qn3 qn3Var = (qn3) this.c;
                qn3.a aVar = qn3.d;
                kb.f(cn3Var, "$transaction");
                kb.f(qn3Var, "this$0");
                Integer type = cn3Var.getType();
                if (type != null && type.intValue() == 0 && (transactionBook = cn3Var.getTransactionBook()) != null) {
                    qn3Var.b.w0(transactionBook.getId());
                }
                break;
        }
    }
}
