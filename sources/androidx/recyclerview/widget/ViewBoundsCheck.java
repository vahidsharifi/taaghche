package androidx.recyclerview.widget;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class ViewBoundsCheck {
    public final Callback a;
    public a b = new a();

    public interface Callback {
        View getChildAt(int i);

        int getChildEnd(View view);

        int getChildStart(View view);

        int getParentEnd();

        int getParentStart();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ViewBounds {
    }

    public static class a {
        public int a = 0;
        public int b;
        public int c;
        public int d;
        public int e;

        public final void a(int i) {
            this.a = i | this.a;
        }

        public final boolean b() {
            int i = this.a;
            if ((i & 7) != 0 && (i & (c(this.d, this.b) << 0)) == 0) {
                return false;
            }
            int i2 = this.a;
            if ((i2 & 112) != 0 && (i2 & (c(this.d, this.c) << 4)) == 0) {
                return false;
            }
            int i3 = this.a;
            if ((i3 & 1792) != 0 && (i3 & (c(this.e, this.b) << 8)) == 0) {
                return false;
            }
            int i4 = this.a;
            return (i4 & 28672) == 0 || (i4 & (c(this.e, this.c) << 12)) != 0;
        }

        public final int c(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }
    }

    public ViewBoundsCheck(Callback callback) {
        this.a = callback;
    }

    public final View a(int i, int i2, int i3, int i4) {
        int parentStart = this.a.getParentStart();
        int parentEnd = this.a.getParentEnd();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View childAt = this.a.getChildAt(i);
            int childStart = this.a.getChildStart(childAt);
            int childEnd = this.a.getChildEnd(childAt);
            a aVar = this.b;
            aVar.b = parentStart;
            aVar.c = parentEnd;
            aVar.d = childStart;
            aVar.e = childEnd;
            if (i3 != 0) {
                aVar.a = 0;
                aVar.a(i3);
                if (this.b.b()) {
                    return childAt;
                }
            }
            if (i4 != 0) {
                a aVar2 = this.b;
                aVar2.a = 0;
                aVar2.a(i4);
                if (this.b.b()) {
                    view = childAt;
                }
            }
            i += i5;
        }
        return view;
    }

    public final boolean b(View view) {
        a aVar = this.b;
        int parentStart = this.a.getParentStart();
        int parentEnd = this.a.getParentEnd();
        int childStart = this.a.getChildStart(view);
        int childEnd = this.a.getChildEnd(view);
        aVar.b = parentStart;
        aVar.c = parentEnd;
        aVar.d = childStart;
        aVar.e = childEnd;
        a aVar2 = this.b;
        aVar2.a = 0;
        aVar2.a(24579);
        return this.b.b();
    }
}
