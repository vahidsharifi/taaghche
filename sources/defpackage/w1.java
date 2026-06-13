package defpackage;

import android.app.Activity;
import androidx.core.app.ActivityCompat;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ActivityCompat.lambda$recreate$0((Activity) this.b);
                break;
            case 1:
                ((DashMediaSource) this.b).startLoadingManifest();
                break;
            case 2:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                mainActivity.L(2);
                break;
            case 3:
            default:
                xq0 xq0Var = (xq0) this.b;
                if (xq0Var.m.isRefreshing()) {
                    xq0Var.m.setRefreshing(false);
                }
                break;
            case 4:
                ((EpubReaderActivity) this.b).i = 0;
                break;
            case 5:
                oa3 oa3Var = (oa3) this.b;
                int i2 = oa3.m;
                kb.f(oa3Var, "this$0");
                oa3Var.y2();
                break;
        }
    }
}
