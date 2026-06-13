package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import ir.mservices.mybook.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class fv3<T extends View, Z> extends ik<Z> {
    public final T a;
    public final a b;

    @VisibleForTesting
    public static final class a {

        @Nullable
        @VisibleForTesting
        public static Integer d;
        public final View a;
        public final List<fc3> b = new ArrayList();

        @Nullable
        public ViewTreeObserverOnPreDrawListenerC0136a c;

        /* JADX INFO: renamed from: fv3$a$a, reason: collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC0136a implements ViewTreeObserver.OnPreDrawListener {
            public final WeakReference<a> a;

            public ViewTreeObserverOnPreDrawListenerC0136a(@NonNull a aVar) {
                this.a = new WeakReference<>(aVar);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<fc3>] */
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                a aVar = this.a.get();
                if (aVar == null || aVar.b.isEmpty()) {
                    return true;
                }
                int iD = aVar.d();
                int iC = aVar.c();
                if (!aVar.e(iD, iC)) {
                    return true;
                }
                Iterator it = new ArrayList(aVar.b).iterator();
                while (it.hasNext()) {
                    ((fc3) it.next()).a(iD, iC);
                }
                aVar.a();
                return true;
            }
        }

        public a(@NonNull View view) {
            this.a = view;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<fc3>] */
        public final void a() {
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.c);
            }
            this.c = null;
            this.b.clear();
        }

        public final int b(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            Context context = this.a.getContext();
            if (d == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                jk2.f(windowManager);
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                d = Integer.valueOf(Math.max(point.x, point.y));
            }
            return d.intValue();
        }

        public final int c() {
            int paddingBottom = this.a.getPaddingBottom() + this.a.getPaddingTop();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            return b(this.a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingBottom);
        }

        public final int d() {
            int paddingRight = this.a.getPaddingRight() + this.a.getPaddingLeft();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            return b(this.a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        }

        public final boolean e(int i, int i2) {
            if (i > 0 || i == Integer.MIN_VALUE) {
                return i2 > 0 || i2 == Integer.MIN_VALUE;
            }
            return false;
        }
    }

    public fv3(@NonNull T t) {
        jk2.f(t);
        this.a = t;
        this.b = new a(t);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<fc3>] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList, java.util.List<fc3>] */
    @Override // defpackage.mj3
    @CallSuper
    public final void a(@NonNull fc3 fc3Var) {
        a aVar = this.b;
        int iD = aVar.d();
        int iC = aVar.c();
        if (aVar.e(iD, iC)) {
            fc3Var.a(iD, iC);
            return;
        }
        if (!aVar.b.contains(fc3Var)) {
            aVar.b.add(fc3Var);
        }
        if (aVar.c == null) {
            ViewTreeObserver viewTreeObserver = aVar.a.getViewTreeObserver();
            a.ViewTreeObserverOnPreDrawListenerC0136a viewTreeObserverOnPreDrawListenerC0136a = new a.ViewTreeObserverOnPreDrawListenerC0136a(aVar);
            aVar.c = viewTreeObserverOnPreDrawListenerC0136a;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0136a);
        }
    }

    @Override // defpackage.mj3
    public final void d(@Nullable zv2 zv2Var) {
        this.a.setTag(R.id.glide_custom_view_target_tag, zv2Var);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<fc3>] */
    @Override // defpackage.mj3
    @CallSuper
    public final void f(@NonNull fc3 fc3Var) {
        this.b.b.remove(fc3Var);
    }

    @Override // defpackage.mj3
    @Nullable
    public final zv2 i() {
        Object tag = this.a.getTag(R.id.glide_custom_view_target_tag);
        if (tag == null) {
            return null;
        }
        if (tag instanceof zv2) {
            return (zv2) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public final String toString() {
        StringBuilder sbA = p12.a("Target for: ");
        sbA.append(this.a);
        return sbA.toString();
    }
}
