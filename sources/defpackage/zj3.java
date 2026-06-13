package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import defpackage.dk;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zj3 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ RecyclerView.ViewHolder b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zj3(RecyclerView.ViewHolder viewHolder, Object obj, int i) {
        this.a = i;
        this.b = viewHolder;
        this.c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                dk3 dk3Var = (dk3) this.b;
                an anVar = (an) this.c;
                dk3Var.getClass();
                if (anVar.eventName != null) {
                    da.b(dk3Var.k.getId(), dk3Var.j.e.d().id);
                }
                dk3Var.j.H(anVar.destination);
                break;
            default:
                yu2 yu2Var = (yu2) this.b;
                wu2 wu2Var = (wu2) this.c;
                int i = yu2.f;
                kb.f(yu2Var, "this$0");
                kb.f(wu2Var, "$item");
                dk.a aVar = yu2Var.c;
                if (aVar != null) {
                    aVar.i1(yu2Var.getAdapterPosition(), (MaterialCardView) yu2Var.b.getRoot().findViewById(R.id.cvRemindingDayCard));
                }
                yu2Var.a(wu2Var.c);
                break;
        }
    }
}
