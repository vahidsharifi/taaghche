package defpackage;

import android.view.View;
import android.widget.Toast;
import ir.mservices.mybook.R;
import ir.mservices.mybook.viewholder.QuoteViewHolder;
import ir.mservices.presentation.views.ActionBarPopupWindow;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class un2 implements View.OnClickListener {
    public final /* synthetic */ ActionBarPopupWindow a;
    public final /* synthetic */ MservicesActivity b;
    public final /* synthetic */ eo2 c;
    public final /* synthetic */ QuoteViewHolder d;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: un2$a$a, reason: collision with other inner class name */
        public class C0194a implements dk2 {
            public C0194a() {
            }

            @Override // defpackage.dk2
            public final void b(String str) {
                MservicesActivity mservicesActivity = un2.this.b;
                if (mservicesActivity == null) {
                    return;
                }
                mservicesActivity.Y();
                if (ma0.m(str)) {
                    return;
                }
                Toast.makeText(un2.this.b, str, 0).show();
            }

            @Override // defpackage.dk2
            public final void c(String str) {
                MservicesActivity mservicesActivity = un2.this.b;
                if (mservicesActivity == null) {
                    return;
                }
                mservicesActivity.Y();
                if (!ma0.m(str)) {
                    Toast.makeText(un2.this.b, str, 0).show();
                }
                Runnable runnable = un2.this.d.h;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            un2.this.b.W();
            un2 un2Var = un2.this;
            un2Var.d.s.b.X(un2Var.c.id, new C0194a());
        }
    }

    public un2(QuoteViewHolder quoteViewHolder, ActionBarPopupWindow actionBarPopupWindow, MservicesActivity mservicesActivity, eo2 eo2Var) {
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
        mservicesActivity.Q(mservicesActivity.getResources().getString(R.string.remove_quote), "حذف", null, new a());
    }
}
