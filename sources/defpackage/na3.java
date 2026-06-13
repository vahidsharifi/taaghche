package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import ir.mservices.mybook.databinding.FragmentSharedTextBinding;
import ir.mservices.mybook.reader.epub.ui.shareText.SharedTextViewModel;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class na3 extends z41 implements y31<p50, jq3> {
    public na3(Object obj) {
        super(1, obj, oa3.class, "onItemClicked", "onItemClicked(Lir/mservices/mybook/reader/epub/ui/shareText/ColorsModel;)V");
    }

    @Override // defpackage.y31
    public final jq3 invoke(p50 p50Var) {
        p50 p50Var2 = p50Var;
        kb.f(p50Var2, "p0");
        oa3 oa3Var = (oa3) this.b;
        int i = oa3.m;
        oa3Var.A2(oa3Var.z2().c);
        oa3Var.B2(p50Var2);
        SharedTextViewModel sharedTextViewModelZ2 = oa3Var.z2();
        sharedTextViewModelZ2.getClass();
        sharedTextViewModelZ2.d = p50Var2;
        Bitmap bitmapX2 = oa3Var.x2();
        ew2<Drawable> ew2VarC = qk2.f(oa3Var.a).c();
        ew2VarC.K = bitmapX2;
        ew2VarC.M = true;
        ew2<Drawable> ew2VarX = ew2VarC.x(sw2.x(el0.a));
        FragmentSharedTextBinding fragmentSharedTextBinding = oa3Var.g;
        kb.c(fragmentSharedTextBinding);
        ew2VarX.B(fragmentSharedTextBinding.ivQuoteCardPreview);
        return jq3.a;
    }
}
