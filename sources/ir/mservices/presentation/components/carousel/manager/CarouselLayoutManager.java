package ir.mservices.presentation.components.carousel.manager;

import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.b52;
import defpackage.it1;
import defpackage.jh1;
import defpackage.jt1;
import defpackage.jx;
import defpackage.p12;
import defpackage.t6;
import defpackage.w92;
import defpackage.wc0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public class CarouselLayoutManager extends RecyclerView.LayoutManager {
    public static final jh1 s = new jh1(new jt1());
    public static final w92 t = new w92();
    public int c;
    public RecyclerView g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public int p;
    public jx.f q;
    public jx.e r;
    public jx.d a = null;
    public boolean b = true;
    public int d = 0;
    public int e = 1;
    public Queue<Runnable> f = new LinkedList();

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;

        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
        }

        public SavedState(Parcel parcel) {
            this.a = parcel.readInt();
        }
    }

    public class a implements Runnable {
        public final /* synthetic */ Queue a;

        public a(Queue queue) {
            this.a = queue;
        }

        @Override // java.lang.Runnable
        public final void run() {
            while (!this.a.isEmpty()) {
                ((Runnable) this.a.poll()).run();
            }
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            jx.d dVar = carouselLayoutManager.a;
            if (dVar != null) {
                int i = this.a;
                carouselLayoutManager.k(i);
                jx.b bVar = (jx.b) dVar;
                jx jxVar = jx.this;
                if (jxVar.e) {
                    jxVar.smoothScrollToPosition(i);
                }
                jx.this.getClass();
            }
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            CarouselLayoutManager.this.scrollToPosition(this.a);
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ RecyclerView a;
        public final /* synthetic */ RecyclerView.State b;
        public final /* synthetic */ int c;

        public d(RecyclerView recyclerView, RecyclerView.State state, int i) {
            this.a = recyclerView;
            this.b = state;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            CarouselLayoutManager.this.smoothScrollToPosition(this.a, this.b, this.c);
        }
    }

    public CarouselLayoutManager() {
        this.c = 1;
        new Handler();
        this.g = null;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = false;
        this.o = false;
        this.p = 0;
        this.q = s;
        j(null);
        this.r = t;
        this.c = 1;
    }

    public static void f(String str, Object... objArr) {
        if (!jx.i || objArr.length <= 0) {
            return;
        }
        String.format(str, objArr);
    }

    public static void g(String str, Object... objArr) {
        if (!jx.i || objArr.length <= 0) {
            return;
        }
        String.format(str, objArr);
    }

    public final void a(int i, b52<View> b52Var, RecyclerView.Recycler recycler, RecyclerView.State state) {
        View view;
        g(String.format("drawChild (%d)", Integer.valueOf(i)), new Object[0]);
        int iK = k(i);
        ArrayList<View> arrayList = b52Var.a.get(iK);
        if (arrayList == null || arrayList.size() <= 0) {
            view = null;
        } else {
            view = arrayList.get(0);
            arrayList.remove(0);
        }
        View viewForPosition = view;
        if (viewForPosition == null) {
            viewForPosition = recycler.getViewForPosition(iK);
            viewForPosition.setOnClickListener(new b(i));
            addView(viewForPosition);
            g(String.format("addView (%d [%d]) %s", Integer.valueOf(i), Integer.valueOf(iK), viewForPosition), new Object[0]);
        } else {
            attachView(viewForPosition);
        }
        measureChildWithMargins(viewForPosition, 0, 0);
        if (state.isPreLayout()) {
            return;
        }
        int i2 = this.j;
        int i3 = this.k;
        layoutDecorated(viewForPosition, i2, i3, i2 + this.h, i3 + this.i);
        this.q.b(viewForPosition, -(i(this.p) - i));
    }

    public final void b(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        g("fillChildrenView ==============", new Object[0]);
        b52<View> b52Var = new b52<>(getChildCount());
        StringBuilder sbA = p12.a("getChildCount() = ");
        sbA.append(getChildCount());
        g(sbA.toString(), new Object[0]);
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            ArrayList<View> arrayList = b52Var.a.get(position);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(childAt);
            b52Var.a.put(position, arrayList);
            g(String.format("viewCache[%d] = %s", Integer.valueOf(position), childAt), new Object[0]);
            detachView(childAt);
        }
        int iFloor = ((int) Math.floor(i(this.p - (((this.l - getPaddingRight()) - getPaddingLeft()) / 2)))) - this.d;
        if (!this.b) {
            iFloor = Math.max(iFloor, 0);
        }
        int iCeil = ((int) Math.ceil(i((((this.l - getPaddingRight()) - getPaddingLeft()) / 2) + this.p))) + this.d;
        int i2 = -1;
        if (!this.b) {
            iCeil = Math.min(iCeil, getItemCount() - 1);
        }
        int iD = d();
        if (iFloor <= iCeil) {
            int iB = t6.b(this.c);
            if (iB == 0 || iB == 1) {
                if (this.c == 2) {
                    int i3 = iCeil;
                    iCeil = iFloor;
                    iFloor = i3;
                } else {
                    i2 = 1;
                }
                int i4 = iFloor - i2;
                do {
                    i4 += i2;
                    a(i4, b52Var, recycler, state);
                } while (i4 != iCeil);
            } else if (iB == 2) {
                while (true) {
                    i = iD - iFloor;
                    if (i <= iCeil - iD) {
                        break;
                    }
                    a(iFloor, b52Var, recycler, state);
                    iFloor++;
                }
                while (i < iCeil - iD) {
                    a(iCeil, b52Var, recycler, state);
                    iCeil--;
                }
                while (iFloor < iCeil) {
                    a(iFloor, b52Var, recycler, state);
                    a(iCeil, b52Var, recycler, state);
                    iFloor++;
                    iCeil--;
                }
                a(iD, b52Var, recycler, state);
            } else if (iB == 3) {
                a(iD, b52Var, recycler, state);
                int i5 = iD - 1;
                int i6 = iCeil;
                while (true) {
                    if (i5 < iFloor && i6 > iCeil) {
                        break;
                    }
                    if (i5 >= iFloor) {
                        a(i5, b52Var, recycler, state);
                        i5--;
                    }
                    if (i6 <= iCeil) {
                        a(i6, b52Var, recycler, state);
                        i6++;
                    }
                }
            }
        }
        for (int size = b52Var.a.size() - 1; size >= 0; size--) {
            g(String.format("recycleView (%d) %s", Integer.valueOf(b52Var.a.keyAt(size)), b52Var.a.valueAt(size)), new Object[0]);
            Iterator<View> it = b52Var.a.valueAt(size).iterator();
            while (it.hasNext()) {
                recycler.recycleView(it.next());
            }
        }
        StringBuilder sbA2 = p12.a("getChildCount() = ");
        sbA2.append(getChildCount());
        g(sbA2.toString(), new Object[0]);
        g("fillChildrenView ============== end", new Object[0]);
    }

    public final float c() {
        float fI = i(this.p);
        return Math.abs(fI - ((float) Math.floor(fI)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return false;
    }

    public final int d() {
        return Math.round(i(this.p));
    }

    public final float e() {
        return i(this.p);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public final void h(RecyclerView.Recycler recycler) {
        if (getItemCount() > 0) {
            if (getChildCount() == 0 || this.h * this.i == 0) {
                View viewForPosition = recycler.getViewForPosition(0);
                addView(viewForPosition);
                measureChildWithMargins(viewForPosition, 0, 0);
                this.h = getDecoratedMeasuredWidth(viewForPosition);
                this.i = getDecoratedMeasuredHeight(viewForPosition);
                StringBuilder sbA = p12.a("child width = ");
                sbA.append(this.h);
                sbA.append(", height = ");
                sbA.append(this.i);
                sbA.append(", my width = ");
                sbA.append(getWidth());
                f(sbA.toString(), new Object[0]);
                f("scrap width = " + viewForPosition.getMeasuredWidth() + ", height = " + viewForPosition.getMeasuredHeight(), new Object[0]);
                detachAndScrapView(viewForPosition, recycler);
            }
        }
    }

    public final float i(int i) {
        int i2 = this.h;
        if (i2 != 0) {
            return i / i2;
        }
        return 0.0f;
    }

    public final CarouselLayoutManager j(jx.f fVar) {
        jx.f fVar2 = this.q;
        jx.f fVar3 = fVar != null ? fVar : s;
        this.q = fVar3;
        if (fVar3 != fVar2) {
            this.r = t;
            this.c = 1;
            fVar.a(this);
        }
        return this;
    }

    public final int k(int i) {
        if (!this.b) {
            return i;
        }
        int itemCount = getItemCount();
        int i2 = i % itemCount;
        return i2 < 0 ? i2 + itemCount : i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void measureChildWithMargins(View view, int i, int i2) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        Rect rect = new Rect();
        calculateItemDecorationsForChild(view, rect);
        int i3 = rect.left + rect.right + i;
        int i4 = rect.top + rect.bottom + i2;
        RecyclerView recyclerView = this.g;
        int width = recyclerView != null ? recyclerView.getWidth() : this.l;
        RecyclerView recyclerView2 = this.g;
        view.measure(RecyclerView.LayoutManager.getChildMeasureSpec(width, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i3, ((ViewGroup.MarginLayoutParams) layoutParams).width, false), RecyclerView.LayoutManager.getChildMeasureSpec(recyclerView2 != null ? recyclerView2.getHeight() : this.m, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) layoutParams).height, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.g = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        this.g = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        this.n = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsChanged(RecyclerView recyclerView) {
        super.onItemsChanged(recyclerView);
        this.n = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        super.onItemsMoved(recyclerView, i, i2, i3);
        this.n = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        this.n = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        super.onItemsUpdated(recyclerView, i, i2);
        this.n = true;
        for (int i3 = 0; i3 < i2; i3++) {
            View viewFindViewByPosition = findViewByPosition(i + i3);
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.forceLayout();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Queue<Runnable> queue;
        if (getItemCount() == 0) {
            detachAndScrapAttachedViews(recycler);
            return;
        }
        g("onLayoutChildren ==============", new Exception());
        h(recycler);
        int i = this.e & 7;
        if (i == 3) {
            this.j = getPaddingLeft();
        } else if (i != 5) {
            this.j = getPaddingLeft() + ((((this.l - getPaddingLeft()) - getPaddingRight()) - this.h) / 2);
        } else {
            this.j = (this.l - getPaddingRight()) - this.h;
        }
        int i2 = this.e & 112;
        if (i2 == 16) {
            this.k = getPaddingTop() + ((((this.m - getPaddingTop()) - getPaddingBottom()) - this.i) / 2);
        } else if (i2 != 80) {
            this.k = getPaddingTop();
        } else {
            this.k = (this.m - getPaddingBottom()) - this.i;
        }
        if (state.didStructureChange() || this.n || this.o) {
            detachAndScrapAttachedViews(recycler);
            this.n = false;
            this.o = false;
        }
        b(recycler, state);
        g("onLayoutChildren : Queue Pending Tasks", new Object[0]);
        synchronized (this) {
            queue = this.f;
            this.f = new LinkedList();
        }
        a aVar = new a(queue);
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            recyclerView.post(aVar);
        }
        g("onLayoutChildren ============== end", new Object[0]);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        this.h = 0;
        this.i = 0;
        super.onMeasure(recycler, state, i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.l = 0;
        this.m = 0;
        h(recycler);
        int iMax = Math.max(this.h, getMinimumWidth());
        int iMax2 = Math.max(this.i, getMinimumHeight());
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(iMax, size);
        } else if (mode != 1073741824) {
            size = iMax;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(iMax2, size2);
        } else if (mode2 != 1073741824) {
            size2 = iMax2;
        }
        this.l = size;
        this.m = size2;
        setMeasuredDimension(size, size2);
        f("carousel width = " + this.l + ", height = " + this.m, new Object[0]);
        if (jx.i) {
            String.format("carousel onMeasure %d %d %d %d", Integer.valueOf(View.MeasureSpec.getMode(i)), Integer.valueOf(View.MeasureSpec.getMode(i2)), Integer.valueOf(View.MeasureSpec.getSize(i)), Integer.valueOf(View.MeasureSpec.getSize(i2)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        if (parcelable instanceof SavedState) {
            this.p = ((SavedState) parcelable).a;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.a = this.p;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int scrollHorizontallyBy(int r5, androidx.recyclerview.widget.RecyclerView.Recycler r6, androidx.recyclerview.widget.RecyclerView.State r7) {
        /*
            r4 = this;
            jx$e r0 = r4.r
            if (r0 == 0) goto L9
            w92 r0 = (defpackage.w92) r0
            r0.getClass()
        L9:
            boolean r0 = r4.b
            if (r0 != 0) goto L2e
            int r0 = r4.p
            int r1 = r0 + r5
            r2 = 0
            if (r1 >= 0) goto L1a
            if (r0 <= 0) goto L18
            int r5 = -r0
            goto L2e
        L18:
            r5 = 0
            goto L2e
        L1a:
            int r0 = r4.h
            int r1 = r4.getItemCount()
            int r1 = r1 + (-1)
            int r1 = r1 * r0
            int r0 = r4.p
            int r3 = r0 + r5
            if (r3 <= r1) goto L2e
            if (r0 >= r1) goto L18
            int r1 = r1 - r0
            r5 = r1
        L2e:
            if (r5 == 0) goto L38
            int r0 = r4.p
            int r0 = r0 + r5
            r4.p = r0
            r4.b(r6, r7)
        L38:
            jx$e r6 = r4.r
            if (r6 == 0) goto L41
            w92 r6 = (defpackage.w92) r6
            r6.getClass()
        L41:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.presentation.components.carousel.manager.CarouselLayoutManager.scrollHorizontallyBy(int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        RecyclerView recyclerView;
        if (this.h == 0 && getItemCount() > 0) {
            this.f.add(new c(i));
            return;
        }
        int i2 = this.h * i;
        StringBuilder sbE = wc0.e("scrollToPosition ", i, "scrollOffset ");
        sbE.append(this.p);
        sbE.append(" -> ");
        sbE.append(i2);
        f(sbE.toString(), new Object[0]);
        double dAbs = Math.abs(i2 - this.p);
        double d2 = this.h;
        Double.isNaN(d2);
        Double.isNaN(d2);
        if (dAbs > d2 * 1.5d) {
            this.o = true;
            f(it1.a("scrollToPosition ", i, "set mScrollPositionUpdated"), new Object[0]);
        }
        this.p = i2;
        if (Build.VERSION.SDK_INT < 18 || (recyclerView = this.g) == null || recyclerView.isInLayout()) {
            return;
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void setMeasuredDimension(int i, int i2) {
        super.setMeasuredDimension(i, i2);
        this.l = i;
        this.m = i2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        f("smoothScrollToPosition " + i + " " + recyclerView, new Object[0]);
        int itemCount = getItemCount();
        int i2 = this.h;
        if (i2 == 0 && itemCount > 0) {
            this.f.add(new d(recyclerView, state, i));
            return;
        }
        if (i2 * itemCount == 0) {
            return;
        }
        int iMax = !this.b ? Math.max(0, Math.min(itemCount - 1, i)) : i % itemCount;
        int i3 = Integer.MAX_VALUE;
        for (int i4 = -1; i4 <= 1; i4++) {
            if (this.b || i4 == 0) {
                int i5 = this.h;
                int i6 = (((i4 * itemCount) + iMax) * i5) - (this.p % (i5 * itemCount));
                if (Math.abs(i6) < Math.abs(i3)) {
                    i3 = i6;
                }
            }
        }
        recyclerView.smoothScrollBy(i3, 0);
    }
}
