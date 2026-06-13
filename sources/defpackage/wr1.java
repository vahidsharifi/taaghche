package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.ItemLibraryFinishedBookBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class wr1 extends eu3 {
    public FragmentActivity b;
    public jr1 c;
    public ItemLibraryFinishedBookBinding d;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            wr1.this.c.getBinding().libraryBookMoreImage.callOnClick();
        }
    }

    public wr1(FragmentActivity fragmentActivity, int i) {
        super(fragmentActivity);
        this.b = fragmentActivity;
        this.d = ItemLibraryFinishedBookBinding.inflate(this.a);
        mc mcVarB = qk3.b();
        this.d.finishedBookTitle.setTextColor(mcVarB.Q1(this.b));
        this.d.finishedBookCloud.setColorFilter(mcVarB.Q1(this.b));
        this.d.finishedBookMoreBtn.setColorFilter(mcVarB.Q1(this.b));
        jr1 jr1Var = new jr1((MainActivity) fragmentActivity, 7, i);
        this.c = jr1Var;
        jr1Var.b.getLayoutParams().width = qk2.c(72.0f, jr1Var.f);
        jr1Var.b.getLayoutParams().height = qk2.c(107.0f, jr1Var.f);
        jr1Var.c.getLayoutParams().width = qk2.c(72.0f, jr1Var.f);
        jr1Var.c.getLayoutParams().height = qk2.c(107.0f, jr1Var.f);
        ((ViewGroup.MarginLayoutParams) jr1Var.b.getLayoutParams()).setMargins(jr1Var.f.getResources().getDimensionPixelSize(R.dimen.new_small_padding), jr1Var.f.getResources().getDimensionPixelSize(R.dimen.new_small_padding), jr1Var.f.getResources().getDimensionPixelSize(R.dimen.new_small_padding), jr1Var.f.getResources().getDimensionPixelSize(R.dimen.new_small_padding));
        ((ViewGroup.MarginLayoutParams) jr1Var.c.getLayoutParams()).setMargins(jr1Var.f.getResources().getDimensionPixelSize(R.dimen.new_small_padding), jr1Var.f.getResources().getDimensionPixelSize(R.dimen.new_small_padding), jr1Var.f.getResources().getDimensionPixelSize(R.dimen.new_small_padding), jr1Var.f.getResources().getDimensionPixelSize(R.dimen.new_small_padding));
        this.d.finishedBookCover.addView(this.c);
        this.d.finishedBookMoreBtn.setOnClickListener(new a());
        if (ap.q()) {
            this.d.finishedBookDate.getLayoutParams().width = qk2.c(80.0f, fragmentActivity);
        }
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.d.getRoot();
    }
}
