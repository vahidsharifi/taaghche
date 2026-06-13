package defpackage;

import androidx.activity.ComponentActivity;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.viewholder.QuoteViewHolder;
import ir.mservices.presentation.views.MyEllipsizeTextView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d70 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d70(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((ComponentActivity) this.b).invalidateMenu();
                break;
            case 1:
                ((DashMediaSource) this.b).lambda$new$0();
                break;
            case 2:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                mainActivity.L(0);
                break;
            case 3:
                w00 w00Var = (w00) this.b;
                int i2 = w00.a0;
                w00Var.X2(true);
                break;
            case 4:
                nr1 nr1Var = (nr1) this.b;
                int i3 = nr1.h;
                kb.f(nr1Var, "this$0");
                nr1Var.a.D0(new mr1(nr1Var), null);
                break;
            case 5:
                QuoteViewHolder quoteViewHolder = (QuoteViewHolder) this.b;
                MyEllipsizeTextView myEllipsizeTextView = quoteViewHolder.quoteBodyText;
                if (myEllipsizeTextView.getText().toString().endsWith(myEllipsizeTextView.g)) {
                    quoteViewHolder.c(true);
                }
                break;
            default:
                xq0 xq0Var = (xq0) this.b;
                if (xq0Var.m.isRefreshing()) {
                    xq0Var.m.setRefreshing(false);
                }
                break;
        }
    }
}
