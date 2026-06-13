package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import ir.taaghche.worker.myworkers.KeepUpdateWorker;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qw3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qw3(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                rw3 rw3Var = (rw3) this.b;
                String str = (String) this.c;
                kb.f(rw3Var, "this$0");
                kb.f(str, "$param");
                rw3Var.b.R0(kb.a(str, "true"));
                break;
            case 1:
                ev3 ev3Var = (ev3) this.b;
                Runnable runnable = (Runnable) this.c;
                int[] iArr = new int[2];
                ev3Var.t.getLocationOnScreen(iArr);
                ev3Var.e = new Rect(iArr[0], iArr[1], ev3Var.t.getWidth() + iArr[0], ev3Var.t.getHeight() + iArr[1]);
                if (ev3Var.f == null && ev3Var.t.getWidth() > 0 && ev3Var.t.getHeight() > 0) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(ev3Var.t.getWidth(), ev3Var.t.getHeight(), Bitmap.Config.ARGB_8888);
                    ev3Var.t.draw(new Canvas(bitmapCreateBitmap));
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(ev3Var.t.getContext().getResources(), bitmapCreateBitmap);
                    ev3Var.f = bitmapDrawable;
                    bitmapDrawable.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), ev3Var.f.getIntrinsicHeight());
                }
                runnable.run();
                break;
            default:
                KeepUpdateWorker.a aVar = (KeepUpdateWorker.a) this.b;
                xl2 xl2Var = (xl2) this.c;
                aVar.getClass();
                pa.c("HighlightPushWorker::_onFail");
                KeepUpdateWorker.this.a(false);
                xl2Var.b(KeepUpdateWorker.b.highlight);
                break;
        }
    }
}
