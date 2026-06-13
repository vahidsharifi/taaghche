package defpackage;

import android.view.View;
import android.widget.Toast;
import ir.mservices.mybook.R;
import ir.mservices.mybook.viewholder.QuoteViewHolder;
import ir.mservices.presentation.views.ActionBarPopupWindow;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class wn2 implements View.OnClickListener {
    public final /* synthetic */ ActionBarPopupWindow a;
    public final /* synthetic */ MservicesActivity b;
    public final /* synthetic */ eo2 c;
    public final /* synthetic */ QuoteViewHolder d;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: wn2$a$a, reason: collision with other inner class name */
        public class C0198a implements dk2 {
            public C0198a() {
            }

            @Override // defpackage.dk2
            public final void b(String str) {
                MservicesActivity mservicesActivity = wn2.this.b;
                if (mservicesActivity == null) {
                    return;
                }
                mservicesActivity.Y();
                if (ma0.m(str)) {
                    return;
                }
                Toast.makeText(wn2.this.b, str, 0).show();
            }

            @Override // defpackage.dk2
            public final void c(String str) {
                MservicesActivity mservicesActivity = wn2.this.b;
                if (mservicesActivity == null) {
                    return;
                }
                mservicesActivity.Y();
                if (!ma0.m(str)) {
                    Toast.makeText(wn2.this.b, str, 0).show();
                }
                wn2 wn2Var = wn2.this;
                wn2Var.c.showComment = true;
                Runnable runnable = wn2Var.d.i;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            wn2.this.b.W();
            wn2 wn2Var = wn2.this;
            wn2Var.d.s.b.L(wn2Var.c.id, new C0198a());
        }
    }

    public wn2(QuoteViewHolder quoteViewHolder, ActionBarPopupWindow actionBarPopupWindow, MservicesActivity mservicesActivity, eo2 eo2Var) {
        this.d = quoteViewHolder;
        this.a = actionBarPopupWindow;
        this.b = mservicesActivity;
        this.c = eo2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ActionBarPopupWindow actionBarPopupWindow = this.a;
        if (actionBarPopupWindow != null) {
            actionBarPopupWindow.dismiss();
        }
        MservicesActivity mservicesActivity = this.b;
        mservicesActivity.Q(mservicesActivity.getResources().getString(R.string.open_commenting_question), this.b.getResources().getString(R.string.open_commenting), null, new a());
    }
}
