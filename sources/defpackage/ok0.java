package defpackage;

import android.content.Context;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import carbon.widget.FrameLayout;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ok0 extends qk<jp> {
    public final ViewBinding b;

    public ok0(ViewBinding viewBinding) {
        super(viewBinding, null);
        this.b = viewBinding;
    }

    public final void a(jp jpVar) {
        kb.f(jpVar, "item");
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        Context context = this.b.getRoot().getContext();
        ((MaterialCardView) this.b.getRoot().findViewById(R.id.cvShmrDeskBookContainer)).setCardBackgroundColor(mcVarB.w1(context));
        ((MaterialCardView) this.b.getRoot().findViewById(R.id.cvShmrDeskBookContainer)).setStrokeWidth(2);
        ((MaterialCardView) this.b.getRoot().findViewById(R.id.cvShmrDeskBookContainer)).setStrokeColor(mcVarB.l0(context));
        ((ConstraintLayout) this.b.getRoot().findViewById(R.id.clShmrDeskBookContainer)).setBackgroundColor(mcVarB.w1(context));
        ((FrameLayout) this.b.getRoot().findViewById(R.id.shmrDeskBookCover)).setBackgroundColor(mcVarB.B1(context));
        ((FrameLayout) this.b.getRoot().findViewById(R.id.shmrDeskBookLastRead)).setBackgroundColor(mcVarB.r1(context));
        int iR1 = mcVarB.r1(context);
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.b.getRoot().findViewById(R.id.shmrDeskBookPrg);
        kb.e(appCompatImageView, "viewBinding.root.shmrDeskBookPrg");
        ImageView[] imageViewArr = {appCompatImageView};
        for (int i = 0; i < 1; i++) {
            imageViewArr[i].setColorFilter(iR1);
        }
    }
}
