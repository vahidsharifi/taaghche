package ir.mservices.presentation.components.stickyListHeaders;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SectionIndexer;
import defpackage.ff3;
import defpackage.fm1;
import defpackage.o53;
import defpackage.qx3;
import ir.mservices.mybook.R;
import ir.mservices.presentation.components.stickyListHeaders.a;
import ir.mservices.presentation.components.stickyListHeaders.f;

/* JADX INFO: loaded from: classes3.dex */
public class StickyListHeadersListView extends FrameLayout {
    public static final /* synthetic */ int E = 0;
    public g A;
    public d B;
    public Drawable C;
    public int D;
    public boolean a;
    public ir.mservices.presentation.components.stickyListHeaders.f b;
    public View c;
    public Long d;
    public Integer e;
    public Integer f;
    public AbsListView.OnScrollListener g;
    public ir.mservices.presentation.components.stickyListHeaders.a h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public float q;
    public boolean r;
    public float s;
    public f y;
    public h z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            StickyListHeadersListView stickyListHeadersListView = StickyListHeadersListView.this;
            f fVar = stickyListHeadersListView.y;
            stickyListHeadersListView.e.intValue();
            StickyListHeadersListView.this.d.longValue();
            fVar.b();
        }
    }

    public class b implements View.OnLongClickListener {
        public b() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            StickyListHeadersListView stickyListHeadersListView = StickyListHeadersListView.this;
            f fVar = stickyListHeadersListView.y;
            stickyListHeadersListView.e.intValue();
            StickyListHeadersListView.this.d.longValue();
            return fVar.a();
        }
    }

    public class c implements View.OnTouchListener {
        public final /* synthetic */ View.OnTouchListener a;

        public c(View.OnTouchListener onTouchListener) {
            this.a = onTouchListener;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return this.a.onTouch(StickyListHeadersListView.this, motionEvent);
        }
    }

    public class d extends DataSetObserver {
        public d() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            StickyListHeadersListView stickyListHeadersListView = StickyListHeadersListView.this;
            int i = StickyListHeadersListView.E;
            stickyListHeadersListView.c();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            StickyListHeadersListView stickyListHeadersListView = StickyListHeadersListView.this;
            int i = StickyListHeadersListView.E;
            stickyListHeadersListView.c();
        }
    }

    public class e implements a.b {
        public e() {
        }
    }

    public interface f {
        boolean a();

        void b();
    }

    public interface g {
        void a();
    }

    public interface h {
        void a();
    }

    public class i implements AbsListView.OnScrollListener {
        public i() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
            AbsListView.OnScrollListener onScrollListener = StickyListHeadersListView.this.g;
            if (onScrollListener != null) {
                onScrollListener.onScroll(absListView, i, i2, i3);
            }
            StickyListHeadersListView stickyListHeadersListView = StickyListHeadersListView.this;
            stickyListHeadersListView.j(stickyListHeadersListView.b.getFirstVisiblePosition());
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i) {
            AbsListView.OnScrollListener onScrollListener = StickyListHeadersListView.this.g;
            if (onScrollListener != null) {
                onScrollListener.onScrollStateChanged(absListView, i);
            }
        }
    }

    public class j implements f.a {
        public j() {
        }
    }

    public StickyListHeadersListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.stickyListHeadersListViewStyle);
    }

    @SuppressLint({"NewApi"})
    private void setHeaderOffet(int i2) {
        Integer num = this.f;
        if (num == null || num.intValue() != i2) {
            this.f = Integer.valueOf(i2);
            this.c.setTranslationY(r2.intValue());
            h hVar = this.z;
            if (hVar != null) {
                this.f.intValue();
                hVar.a();
            }
        }
    }

    public final void c() {
        View view = this.c;
        if (view != null) {
            removeView(view);
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.b.c = 0;
            i();
        }
    }

    @Override // android.view.View
    @TargetApi(14)
    public final boolean canScrollVertically(int i2) {
        return this.b.canScrollVertically(i2);
    }

    public final void d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        } else if (layoutParams.height == -1 || layoutParams.width == -2) {
            layoutParams.height = -2;
            layoutParams.width = -1;
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.b.getVisibility() == 0 || this.b.getAnimation() != null) {
            drawChild(canvas, this.b, 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r12) {
        /*
            r11 = this;
            int r0 = r12.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            if (r0 != 0) goto L28
            float r0 = r12.getY()
            r11.q = r0
            android.view.View r2 = r11.c
            if (r2 == 0) goto L25
            int r2 = r2.getHeight()
            java.lang.Integer r3 = r11.f
            int r3 = r3.intValue()
            int r3 = r3 + r2
            float r2 = (float) r3
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L25
            r0 = 1
            goto L26
        L25:
            r0 = 0
        L26:
            r11.r = r0
        L28:
            boolean r0 = r11.r
            if (r0 == 0) goto L86
            android.view.View r0 = r11.c
            if (r0 == 0) goto L48
            float r0 = r11.q
            float r2 = r12.getY()
            float r0 = r0 - r2
            float r0 = java.lang.Math.abs(r0)
            float r2 = r11.s
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L48
            android.view.View r0 = r11.c
            boolean r12 = r0.dispatchTouchEvent(r12)
            goto L8c
        L48:
            android.view.View r0 = r11.c
            if (r0 == 0) goto L5c
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r12)
            r2 = 3
            r0.setAction(r2)
            android.view.View r2 = r11.c
            r2.dispatchTouchEvent(r0)
            r0.recycle()
        L5c:
            long r3 = r12.getDownTime()
            long r5 = r12.getEventTime()
            int r7 = r12.getAction()
            float r8 = r12.getX()
            float r9 = r11.q
            int r10 = r12.getMetaState()
            android.view.MotionEvent r12 = android.view.MotionEvent.obtain(r3, r5, r7, r8, r9, r10)
            r12.setAction(r1)
            ir.mservices.presentation.components.stickyListHeaders.f r0 = r11.b
            boolean r0 = r0.dispatchTouchEvent(r12)
            r12.recycle()
            r11.r = r1
            r12 = r0
            goto L8c
        L86:
            ir.mservices.presentation.components.stickyListHeaders.f r0 = r11.b
            boolean r12 = r0.dispatchTouchEvent(r12)
        L8c:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final int e(int i2) {
        int iMax = Math.max(0, i2 - getHeaderViewsCount());
        boolean z = true;
        if (iMax != 0 && this.h.b(iMax) == this.h.b(iMax - 1)) {
            z = false;
        }
        if (z) {
            return 0;
        }
        View viewA = this.h.a(i2, null, this.b);
        if (viewA == null) {
            throw new NullPointerException("header may not be null");
        }
        d(viewA);
        f(viewA);
        return viewA.getMeasuredHeight();
    }

    public final void f(View view) {
        if (view != null) {
            measureChild(view, View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - this.m) - this.o, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
    }

    public final boolean g(int i2) {
        return Build.VERSION.SDK_INT >= i2;
    }

    public ff3 getAdapter() {
        ir.mservices.presentation.components.stickyListHeaders.a aVar = this.h;
        if (aVar == null) {
            return null;
        }
        return aVar.b;
    }

    @Deprecated
    public boolean getAreHeadersSticky() {
        return this.i;
    }

    @TargetApi(11)
    public int getCheckedItemCount() {
        if (g(11)) {
            return this.b.getCheckedItemCount();
        }
        return 0;
    }

    @TargetApi(8)
    public long[] getCheckedItemIds() {
        if (g(8)) {
            return this.b.getCheckedItemIds();
        }
        return null;
    }

    @TargetApi(11)
    public int getCheckedItemPosition() {
        return this.b.getCheckedItemPosition();
    }

    @TargetApi(11)
    public SparseBooleanArray getCheckedItemPositions() {
        return this.b.getCheckedItemPositions();
    }

    public int getCount() {
        return this.b.getCount();
    }

    public Drawable getDivider() {
        return this.C;
    }

    public int getDividerHeight() {
        return this.D;
    }

    public View getEmptyView() {
        return this.b.getEmptyView();
    }

    public int getFirstVisiblePosition() {
        return this.b.getFirstVisiblePosition();
    }

    public int getFooterViewsCount() {
        return this.b.getFooterViewsCount();
    }

    public int getHeaderViewsCount() {
        return this.b.getHeaderViewsCount();
    }

    public int getLastVisiblePosition() {
        return this.b.getLastVisiblePosition();
    }

    public int getListChildCount() {
        return this.b.getChildCount();
    }

    @Override // android.view.View
    @TargetApi(9)
    public int getOverScrollMode() {
        if (g(9)) {
            return this.b.getOverScrollMode();
        }
        return 0;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return this.p;
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return this.m;
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return this.o;
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return this.n;
    }

    @Override // android.view.View
    public int getScrollBarStyle() {
        return this.b.getScrollBarStyle();
    }

    public int getStickyHeaderTopOffset() {
        return this.l;
    }

    public ListView getWrappedList() {
        return this.b;
    }

    public final int h() {
        return this.l + (this.j ? this.n : 0);
    }

    public final void i() {
        int iH = h();
        int childCount = this.b.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.b.getChildAt(i2);
            if (childAt instanceof qx3) {
                qx3 qx3Var = (qx3) childAt;
                View view = qx3Var.d;
                if ((view != null) && this.a) {
                    if (qx3Var.getTop() < iH) {
                        if (view.getVisibility() != 4) {
                            view.setVisibility(4);
                        }
                    } else if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean isHorizontalScrollBarEnabled() {
        return this.b.isHorizontalScrollBarEnabled();
    }

    @Override // android.view.View
    public final boolean isVerticalScrollBarEnabled() {
        return this.b.isVerticalScrollBarEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0125  */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(int r9) {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView.j(int):void");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        ir.mservices.presentation.components.stickyListHeaders.f fVar = this.b;
        fVar.layout(0, 0, fVar.getMeasuredWidth(), getHeight());
        View view = this.c;
        if (view != null) {
            int i6 = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin;
            View view2 = this.c;
            view2.layout(this.m, i6, view2.getMeasuredWidth() + this.m, this.c.getMeasuredHeight() + i6);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        f(this.c);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.b.onRestoreInstanceState(savedState.a);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.b.onSaveInstanceState());
    }

    public void setAdapter(ff3 ff3Var) {
        if (ff3Var == null) {
            ir.mservices.presentation.components.stickyListHeaders.a aVar = this.h;
            if (aVar instanceof o53) {
                ((o53) aVar).i = null;
            }
            if (aVar != null) {
                aVar.b = null;
            }
            this.b.setAdapter((ListAdapter) null);
            c();
            return;
        }
        ir.mservices.presentation.components.stickyListHeaders.a aVar2 = this.h;
        if (aVar2 != null) {
            aVar2.unregisterDataSetObserver(this.B);
        }
        if (ff3Var instanceof SectionIndexer) {
            this.h = new o53(getContext(), ff3Var);
        } else {
            this.h = new ir.mservices.presentation.components.stickyListHeaders.a(getContext(), ff3Var, this.a);
        }
        d dVar = new d();
        this.B = dVar;
        this.h.registerDataSetObserver(dVar);
        if (this.y != null) {
            this.h.g = new e();
        } else {
            this.h.g = null;
        }
        this.h.e(this.C, this.D);
        this.b.setAdapter((ListAdapter) this.h);
        c();
    }

    public void setAreHeadersSticky(boolean z) {
        this.i = z;
        if (z) {
            j(this.b.getFirstVisiblePosition());
        } else {
            c();
        }
        this.b.invalidate();
    }

    public void setBlockLayoutChildren(boolean z) {
        this.b.f = z;
    }

    @TargetApi(11)
    public void setChoiceMode(int i2) {
        this.b.setChoiceMode(i2);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        ir.mservices.presentation.components.stickyListHeaders.f fVar = this.b;
        if (fVar != null) {
            fVar.setClipToPadding(z);
        }
        this.j = z;
    }

    public void setDivider(Drawable drawable) {
        this.C = drawable;
        ir.mservices.presentation.components.stickyListHeaders.a aVar = this.h;
        if (aVar != null) {
            aVar.e(drawable, this.D);
        }
    }

    public void setDividerHeight(int i2) {
        this.D = i2;
        ir.mservices.presentation.components.stickyListHeaders.a aVar = this.h;
        if (aVar != null) {
            aVar.e(this.C, i2);
        }
    }

    public void setDrawingListUnderStickyHeader(boolean z) {
        this.k = z;
        this.b.c = 0;
    }

    public void setEmptyView(View view) {
        this.b.setEmptyView(view);
    }

    @TargetApi(11)
    public void setFastScrollAlwaysVisible(boolean z) {
        if (g(11)) {
            this.b.setFastScrollAlwaysVisible(z);
        }
    }

    public void setFastScrollEnabled(boolean z) {
        this.b.setFastScrollEnabled(z);
    }

    public void setHasDivider(boolean z) {
        this.a = z;
    }

    @Override // android.view.View
    public void setHorizontalScrollBarEnabled(boolean z) {
        this.b.setHorizontalScrollBarEnabled(z);
    }

    @TargetApi(11)
    public void setMultiChoiceModeListener(AbsListView.MultiChoiceModeListener multiChoiceModeListener) {
        if (g(11)) {
            this.b.setMultiChoiceModeListener(multiChoiceModeListener);
        }
    }

    @Override // android.view.View
    public void setOnCreateContextMenuListener(View.OnCreateContextMenuListener onCreateContextMenuListener) {
        this.b.setOnCreateContextMenuListener(onCreateContextMenuListener);
    }

    public void setOnHeaderClickListener(f fVar) {
        this.y = fVar;
        ir.mservices.presentation.components.stickyListHeaders.a aVar = this.h;
        if (aVar != null) {
            if (fVar == null) {
                aVar.g = null;
                return;
            }
            aVar.g = new e();
            View view = this.c;
            if (view != null) {
                view.setOnClickListener(new a());
                this.c.setOnLongClickListener(new b());
            }
        }
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.b.setOnItemClickListener(onItemClickListener);
    }

    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.b.setOnItemLongClickListener(onItemLongClickListener);
    }

    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.g = onScrollListener;
    }

    public void setOnStickyHeaderChangedListener(g gVar) {
        this.A = gVar;
    }

    public void setOnStickyHeaderOffsetChangedListener(h hVar) {
        this.z = hVar;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        if (onTouchListener != null) {
            this.b.setOnTouchListener(new c(onTouchListener));
        } else {
            this.b.setOnTouchListener(null);
        }
    }

    @Override // android.view.View
    @TargetApi(9)
    public void setOverScrollMode(int i2) {
        ir.mservices.presentation.components.stickyListHeaders.f fVar;
        if (!g(9) || (fVar = this.b) == null) {
            return;
        }
        fVar.setOverScrollMode(i2);
    }

    @Override // android.view.View
    public final void setPadding(int i2, int i3, int i4, int i5) {
        this.m = i2;
        this.n = i3;
        this.o = i4;
        this.p = i5;
        ir.mservices.presentation.components.stickyListHeaders.f fVar = this.b;
        if (fVar != null) {
            fVar.setPadding(i2, i3, i4, i5);
        }
        super.setPadding(0, 0, 0, 0);
        requestLayout();
    }

    @Override // android.view.View
    public void setScrollBarStyle(int i2) {
        this.b.setScrollBarStyle(i2);
    }

    public void setSelection(int i2) {
        this.b.setSelectionFromTop(i2, ((this.h == null ? 0 : e(i2)) + 0) - (this.j ? 0 : this.n));
    }

    public void setSelector(Drawable drawable) {
        this.b.setSelector(drawable);
    }

    public void setStackFromBottom(boolean z) {
        this.b.setStackFromBottom(z);
    }

    public void setStickyHeaderTopOffset(int i2) {
        this.l = i2;
        j(this.b.getFirstVisiblePosition());
    }

    public void setTranscriptMode(int i2) {
        this.b.setTranscriptMode(i2);
    }

    @Override // android.view.View
    public void setVerticalScrollBarEnabled(boolean z) {
        this.b.setVerticalScrollBarEnabled(z);
    }

    @Override // android.view.View
    public final boolean showContextMenu() {
        return this.b.showContextMenu();
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public Parcelable a;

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

        public SavedState(Parcelable parcelable, Parcelable parcelable2) {
            super(parcelable);
            this.a = parcelable2;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.a, i);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readParcelable(null);
        }
    }

    @TargetApi(11)
    public StickyListHeadersListView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = false;
        this.i = true;
        this.j = true;
        this.k = true;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.s = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        ir.mservices.presentation.components.stickyListHeaders.f fVar = new ir.mservices.presentation.components.stickyListHeaders.f(context);
        this.b = fVar;
        this.C = fVar.getDivider();
        this.D = this.b.getDividerHeight();
        this.b.setDivider(null);
        this.b.setDividerHeight(0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, fm1.r, i2, 0);
            try {
                int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
                this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, dimensionPixelSize);
                this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
                this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
                int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, dimensionPixelSize);
                this.p = dimensionPixelSize2;
                setPadding(this.m, this.n, this.o, dimensionPixelSize2);
                this.j = typedArrayObtainStyledAttributes.getBoolean(8, true);
                super.setClipToPadding(true);
                this.b.setClipToPadding(this.j);
                int i3 = typedArrayObtainStyledAttributes.getInt(6, 512);
                this.b.setVerticalScrollBarEnabled((i3 & 512) != 0);
                this.b.setHorizontalScrollBarEnabled((i3 & 256) != 0);
                this.b.setOverScrollMode(typedArrayObtainStyledAttributes.getInt(19, 0));
                ir.mservices.presentation.components.stickyListHeaders.f fVar2 = this.b;
                fVar2.setFadingEdgeLength(typedArrayObtainStyledAttributes.getDimensionPixelSize(7, fVar2.getVerticalFadingEdgeLength()));
                int i4 = typedArrayObtainStyledAttributes.getInt(21, 0);
                if (i4 == 4096) {
                    this.b.setVerticalFadingEdgeEnabled(false);
                    this.b.setHorizontalFadingEdgeEnabled(true);
                } else if (i4 == 8192) {
                    this.b.setVerticalFadingEdgeEnabled(true);
                    this.b.setHorizontalFadingEdgeEnabled(false);
                } else {
                    this.b.setVerticalFadingEdgeEnabled(false);
                    this.b.setHorizontalFadingEdgeEnabled(false);
                }
                ir.mservices.presentation.components.stickyListHeaders.f fVar3 = this.b;
                fVar3.setCacheColorHint(typedArrayObtainStyledAttributes.getColor(14, fVar3.getCacheColorHint()));
                ir.mservices.presentation.components.stickyListHeaders.f fVar4 = this.b;
                fVar4.setChoiceMode(typedArrayObtainStyledAttributes.getInt(17, fVar4.getChoiceMode()));
                this.b.setDrawSelectorOnTop(typedArrayObtainStyledAttributes.getBoolean(10, false));
                ir.mservices.presentation.components.stickyListHeaders.f fVar5 = this.b;
                fVar5.setFastScrollEnabled(typedArrayObtainStyledAttributes.getBoolean(18, fVar5.isFastScrollEnabled()));
                ir.mservices.presentation.components.stickyListHeaders.f fVar6 = this.b;
                fVar6.setFastScrollAlwaysVisible(typedArrayObtainStyledAttributes.getBoolean(20, fVar6.isFastScrollAlwaysVisible()));
                this.b.setScrollBarStyle(typedArrayObtainStyledAttributes.getInt(0, 0));
                if (typedArrayObtainStyledAttributes.hasValue(9)) {
                    this.b.setSelector(typedArrayObtainStyledAttributes.getDrawable(9));
                }
                ir.mservices.presentation.components.stickyListHeaders.f fVar7 = this.b;
                fVar7.setScrollingCacheEnabled(typedArrayObtainStyledAttributes.getBoolean(12, fVar7.isScrollingCacheEnabled()));
                if (typedArrayObtainStyledAttributes.hasValue(15)) {
                    this.C = typedArrayObtainStyledAttributes.getDrawable(15);
                }
                this.b.setStackFromBottom(typedArrayObtainStyledAttributes.getBoolean(11, false));
                this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, this.D);
                this.b.setTranscriptMode(typedArrayObtainStyledAttributes.getInt(13, 0));
                this.i = typedArrayObtainStyledAttributes.getBoolean(22, true);
                this.k = typedArrayObtainStyledAttributes.getBoolean(23, true);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        ir.mservices.presentation.components.stickyListHeaders.f fVar8 = this.b;
        fVar8.a = new j();
        fVar8.setOnScrollListener(new i());
        addView(this.b);
    }

    public void setSelector(int i2) {
        this.b.setSelector(i2);
    }
}
