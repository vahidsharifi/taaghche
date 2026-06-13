package defpackage;

import android.content.Context;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.taaghche.features.search.databinding.ItemQuickLinksShimmerBinding;
import ir.taaghche.features.search.databinding.ItemSearchSuggestionBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class m43 extends rk {
    public final /* synthetic */ int c = 1;
    public final Context d;
    public final ViewDataBinding e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m43(Context context, ItemQuickLinksShimmerBinding itemQuickLinksShimmerBinding, m41 m41Var) {
        super(context, itemQuickLinksShimmerBinding, m41Var);
        kb.f(context, "context");
        kb.f(itemQuickLinksShimmerBinding, "binding");
        this.d = context;
        this.e = itemQuickLinksShimmerBinding;
    }

    @Override // defpackage.rk
    public final void a(x42 x42Var) {
        switch (this.c) {
            case 0:
                Object obj = x42Var.a;
                if (obj instanceof l32) {
                    kb.d(obj, "null cannot be cast to non-null type ir.taaghche.dataprovider.data.MiniSearchItem");
                    ((ItemSearchSuggestionBinding) this.e).txtTitle.setText(((l32) obj).getSearchValue());
                    ItemSearchSuggestionBinding itemSearchSuggestionBinding = (ItemSearchSuggestionBinding) this.e;
                    itemSearchSuggestionBinding.imgBook.setVisibility(8);
                    itemSearchSuggestionBinding.imgSrc.setVisibility(0);
                    qk2.f(this.d).m(Integer.valueOf(R.drawable.ic_search_input)).B(itemSearchSuggestionBinding.imgSrc);
                    mc mcVarB = qk3.b();
                    kb.e(mcVarB, "getCurrentTheme()");
                    b(mcVarB);
                    break;
                }
                break;
            default:
                if (x42Var.a instanceof hy) {
                    mc mcVarB2 = qk3.b();
                    kb.e(mcVarB2, "getCurrentTheme()");
                    b(mcVarB2);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.rk
    public final void b(mc mcVar) {
        switch (this.c) {
            case 0:
                ((ItemSearchSuggestionBinding) this.e).parent.setBackground(mcVar.t2(this.d));
                ((ItemSearchSuggestionBinding) this.e).txtTitle.setTextColor(mcVar.o1(this.d));
                ((ItemSearchSuggestionBinding) this.e).imgSrc.setColorFilter(mcVar.T(this.d));
                break;
            default:
                ItemQuickLinksShimmerBinding itemQuickLinksShimmerBinding = (ItemQuickLinksShimmerBinding) this.e;
                itemQuickLinksShimmerBinding.getRoot().setBackgroundColor(mcVar.w1(this.d));
                itemQuickLinksShimmerBinding.shmrImgBook.setBackgroundColor(mcVar.r1(this.d));
                itemQuickLinksShimmerBinding.shmrTxtTitle.setBackgroundColor(mcVar.r1(this.d));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m43(Context context, ItemSearchSuggestionBinding itemSearchSuggestionBinding, m41 m41Var) {
        super(context, itemSearchSuggestionBinding, m41Var);
        kb.f(context, "context");
        this.d = context;
        this.e = itemSearchSuggestionBinding;
    }
}
