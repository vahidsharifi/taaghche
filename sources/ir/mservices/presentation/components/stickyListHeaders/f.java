package ir.mservices.presentation.components.stickyListHeaders;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ListView;
import defpackage.qx3;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends ListView {
    public a a;
    public List<View> b;
    public int c;
    public Rect d;
    public Field e;
    public boolean f;

    public interface a {
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public f(Context context) {
        super(context);
        this.d = new Rect();
        this.f = false;
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mSelectorRect");
            declaredField.setAccessible(true);
            this.d = (Rect) declaredField.get(this);
            Field declaredField2 = AbsListView.class.getDeclaredField("mSelectorPosition");
            this.e = declaredField2;
            declaredField2.setAccessible(true);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    @Override // android.widget.ListView
    public final void addFooterView(View view) {
        super.addFooterView(view);
        if (this.b == null) {
            this.b = new ArrayList();
        }
        this.b.add(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dispatchDraw(android.graphics.Canvas r6) {
        /*
            r5 = this;
            android.graphics.Rect r0 = r5.d
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 != 0) goto L56
            java.lang.reflect.Field r0 = r5.e
            if (r0 != 0) goto L2b
            r0 = 0
        Le:
            int r2 = r5.getChildCount()
            if (r0 >= r2) goto L39
            android.view.View r2 = r5.getChildAt(r0)
            int r2 = r2.getBottom()
            android.graphics.Rect r3 = r5.d
            int r3 = r3.bottom
            if (r2 != r3) goto L28
            int r2 = r5.getFirstVisiblePosition()
            int r2 = r2 + r0
            goto L3a
        L28:
            int r0 = r0 + 1
            goto Le
        L2b:
            int r2 = r0.getInt(r5)     // Catch: java.lang.IllegalAccessException -> L30 java.lang.IllegalArgumentException -> L35
            goto L3a
        L30:
            r0 = move-exception
            r0.printStackTrace()
            goto L39
        L35:
            r0 = move-exception
            r0.printStackTrace()
        L39:
            r2 = -1
        L3a:
            if (r2 < 0) goto L56
            int r0 = r5.getFirstVisiblePosition()
            int r2 = r2 - r0
            android.view.View r0 = r5.getChildAt(r2)
            boolean r2 = r0 instanceof defpackage.qx3
            if (r2 == 0) goto L56
            qx3 r0 = (defpackage.qx3) r0
            android.graphics.Rect r2 = r5.d
            int r3 = r0.getTop()
            int r0 = r0.e
            int r3 = r3 + r0
            r2.top = r3
        L56:
            int r0 = r5.c
            if (r0 == 0) goto L6f
            r6.save()
            android.graphics.Rect r0 = r6.getClipBounds()
            int r2 = r5.c
            r0.top = r2
            r6.clipRect(r0)
            super.dispatchDraw(r6)
            r6.restore()
            goto L72
        L6f:
            super.dispatchDraw(r6)
        L72:
            ir.mservices.presentation.components.stickyListHeaders.f$a r0 = r5.a
            ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView$j r0 = (ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView.j) r0
            ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView r2 = ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView.this
            android.view.View r3 = r2.c
            if (r3 == 0) goto La2
            boolean r4 = r2.j
            if (r4 == 0) goto L9f
            r6.save()
            ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView r2 = ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView.this
            int r3 = r2.n
            int r2 = r2.getRight()
            ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView r4 = ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView.this
            int r4 = r4.getBottom()
            r6.clipRect(r1, r3, r2, r4)
            ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView r0 = ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView.this
            android.view.View r1 = r0.c
            ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView.a(r0, r6, r1)
            r6.restore()
            goto La2
        L9f:
            ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView.b(r2, r6, r3)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.presentation.components.stickyListHeaders.f.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    public final void layoutChildren() {
        if (this.f) {
            return;
        }
        super.layoutChildren();
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView
    public final boolean performItemClick(View view, int i, long j) {
        if (view instanceof qx3) {
            view = ((qx3) view).a;
        }
        return super.performItemClick(view, i, j);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    @Override // android.widget.ListView
    public final boolean removeFooterView(View view) {
        if (!super.removeFooterView(view)) {
            return false;
        }
        this.b.remove(view);
        return true;
    }

    @Override // android.view.ViewGroup
    public final void setClipToPadding(boolean z) {
        super.setClipToPadding(z);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    @Override // android.widget.ListView
    public final void addFooterView(View view, Object obj, boolean z) {
        super.addFooterView(view, obj, z);
        if (this.b == null) {
            this.b = new ArrayList();
        }
        this.b.add(view);
    }
}
