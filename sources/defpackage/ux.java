package defpackage;

import android.content.Context;
import androidx.core.content.ContextCompat;
import ir.mservices.mybook.R;
import ir.taaghche.features.search.databinding.ItemSearchCategoryBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class ux extends ek {
    public int c;

    public ux(Context context, fy fyVar) {
        super(context, fyVar, new vx());
    }

    @Override // defpackage.ek, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b */
    public final void onBindViewHolder(rk rkVar, int i) {
        kb.f(rkVar, "holder");
        if (!(rkVar instanceof gy)) {
            if (rkVar instanceof va3) {
                x42 item = getItem(i);
                kb.d(item, "null cannot be cast to non-null type ir.mservices.presentation.recyclerview.base.multiview.MultiItemData");
                rkVar.a(item);
                ((va3) rkVar).c(i, getItemCount());
                return;
            }
            return;
        }
        gy gyVar = (gy) rkVar;
        x42 item2 = getItem(i);
        kb.d(item2, "null cannot be cast to non-null type ir.mservices.presentation.recyclerview.base.multiview.MultiItemData");
        x42 x42Var = item2;
        boolean z = this.c == i;
        Object obj = x42Var.a;
        if (obj instanceof String) {
            kb.d(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            ItemSearchCategoryBinding itemSearchCategoryBinding = (ItemSearchCategoryBinding) gyVar.d;
            if (z) {
                itemSearchCategoryBinding.txtCategory.setText(str);
                itemSearchCategoryBinding.txtCategory.setTextColor(ContextCompat.getColor(gyVar.c, R.color.green));
                itemSearchCategoryBinding.categoryFrame.setBackground(qk3.b().w(gyVar.c));
            } else {
                itemSearchCategoryBinding.txtCategory.setText(str);
                itemSearchCategoryBinding.txtCategory.setTextColor(qk3.b().S(gyVar.c));
                itemSearchCategoryBinding.categoryFrame.setBackground(qk3.b().g2(gyVar.c));
            }
        }
        gyVar.c(i, getItemCount());
    }
}
