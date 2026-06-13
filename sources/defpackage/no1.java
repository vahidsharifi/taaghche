package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import defpackage.no1;

/* JADX INFO: loaded from: classes3.dex */
public final class no1 {
    public static boolean a = false;

    public interface a {
        void a();

        void b();
    }

    public static void a(final View view, final a aVar) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: mo1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                View view2 = view;
                no1.a aVar2 = aVar;
                Rect rect = new Rect();
                view2.getWindowVisibleDisplayFrame(rect);
                int height = view2.getRootView().getHeight();
                double d = height - rect.bottom;
                double d2 = height;
                Double.isNaN(d2);
                Double.isNaN(d2);
                Double.isNaN(d2);
                if (d > d2 * 0.15d) {
                    if (!no1.a) {
                        if (aVar2 != null) {
                            aVar2.b();
                        }
                        no1.a = true;
                    }
                    String.valueOf(true);
                    return;
                }
                if (no1.a) {
                    if (aVar2 != null) {
                        aVar2.a();
                    }
                    no1.a = false;
                }
                String.valueOf(false);
            }
        });
    }
}
