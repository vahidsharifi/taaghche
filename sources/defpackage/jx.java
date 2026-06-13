package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.presentation.components.carousel.manager.CarouselLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public class jx extends RecyclerView {
    public static boolean i = false;
    public CarouselLayoutManager a;
    public f b;
    public boolean c;
    public boolean d;
    public boolean e;
    public float f;
    public boolean g;
    public a h;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0) {
                float fE = jx.this.a.e();
                int iRound = Math.round(fE);
                jx jxVar = jx.this;
                if (!jxVar.c || jxVar.a.c() == 0.0f) {
                    boolean z = jx.this.g;
                } else {
                    if (Math.abs(fE - iRound) > 0.1f) {
                        jx jxVar2 = jx.this;
                        e eVar = jxVar2.a.r;
                        float f = fE - jxVar2.f;
                        ((w92) eVar).getClass();
                        Object[] objArr = {Float.valueOf(fE - jx.this.f), Float.valueOf(f)};
                        if (jx.i) {
                            String.format("> scroll idle %f %f", objArr);
                        }
                        jx jxVar3 = jx.this;
                        e eVar2 = jxVar3.a.r;
                        float f2 = fE - jxVar3.f;
                        ((w92) eVar2).getClass();
                        iRound = (int) (f2 > 0.0f ? Math.ceil(fE) : Math.floor(fE));
                    }
                    jx.this.smoothScrollToPosition(iRound);
                }
                jx.this.g = false;
            } else if (i == 1) {
                jx jxVar4 = jx.this;
                jxVar4.f = jxVar4.a.e();
            }
            jx jxVar5 = jx.this;
            boolean z2 = jx.i;
            jxVar5.getClass();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            jx jxVar = jx.this;
            boolean z = jx.i;
            jxVar.getClass();
        }
    }

    public class b implements d {
        public b() {
        }
    }

    @Deprecated
    public enum c {
        /* JADX INFO: Fake field, exist only in values array */
        Horizontal,
        /* JADX INFO: Fake field, exist only in values array */
        Wheel,
        /* JADX INFO: Fake field, exist only in values array */
        CoverFlow,
        /* JADX INFO: Fake field, exist only in values array */
        TimeMachine,
        /* JADX INFO: Fake field, exist only in values array */
        InverseTimeMachine,
        /* JADX INFO: Fake field, exist only in values array */
        Parameterized,
        /* JADX INFO: Fake field, exist only in values array */
        Custom
    }

    public interface d {
    }

    public interface e {
    }

    public interface f {
        void a(CarouselLayoutManager carouselLayoutManager);

        void b(View view, float f);
    }

    public jx(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = CarouselLayoutManager.s;
        this.f = 0.0f;
        this.h = new a();
        a();
    }

    public static void setDebug(boolean z) {
        i = z;
    }

    private void setLayoutManagerInternal(CarouselLayoutManager carouselLayoutManager) {
        if (carouselLayoutManager == null) {
            throw new NullPointerException("CarouselLayoutManager cannot be null");
        }
        super.setLayoutManager((RecyclerView.LayoutManager) carouselLayoutManager);
        this.a = carouselLayoutManager;
        carouselLayoutManager.b = false;
        carouselLayoutManager.d = 1;
        setItemViewCacheSize(7);
        this.a.a = new b();
    }

    private void setTransformerInternal(f fVar) {
        this.b = fVar;
        this.a.j(fVar);
    }

    public final void a() {
        this.c = true;
        this.d = true;
        this.e = true;
        setLayoutManagerInternal(new CarouselLayoutManager());
        super.setOnScrollListener(this.h);
    }

    public int getCurrentAdapterPosition() {
        CarouselLayoutManager carouselLayoutManager = this.a;
        return carouselLayoutManager.k(carouselLayoutManager.d());
    }

    public float getCurrentOffset() {
        return this.a.c();
    }

    public int getCurrentPosition() {
        return this.a.d();
    }

    public float getCurrentPositionPoint() {
        return this.a.e();
    }

    public int getExtraVisibleChilds() {
        return this.a.d;
    }

    public int getGravity() {
        return this.a.e;
    }

    public float getLastScrollStartPositionPoint() {
        return this.f;
    }

    public f getTransformer() {
        return this.a.q;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        scrollToPosition(this.a.d());
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        StringBuilder sbA = p12.a("CarouselView onMeasure ");
        sbA.append(getMeasuredWidth());
        sbA.append(", ");
        sbA.append(getMeasuredHeight());
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (MotionEventCompat.getActionMasked(motionEvent) != 1) {
            this.g = true;
        } else if (!this.d) {
            motionEvent.setAction(3);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void scrollToPosition(int i2) {
        CarouselLayoutManager carouselLayoutManager = this.a;
        int itemCount = carouselLayoutManager.getItemCount();
        if (itemCount != 0 && (carouselLayoutManager.b || (i2 >= 0 && i2 < itemCount))) {
            super.scrollToPosition(i2);
        }
    }

    @Deprecated
    public void setDisplayMode(c cVar) {
        switch (cVar) {
            case Horizontal:
                setTransformerInternal(new jt1());
                return;
            case Wheel:
                setTransformerInternal(new uw3());
                return;
            case CoverFlow:
            case TimeMachine:
            case InverseTimeMachine:
            case Parameterized:
                return;
            case Custom:
                setTransformerInternal(this.b);
                return;
            default:
                throw new UnsupportedOperationException("Mode " + cVar + " is not supported");
        }
    }

    public void setGravity(int i2) {
        CarouselLayoutManager carouselLayoutManager = this.a;
        carouselLayoutManager.e = i2;
        carouselLayoutManager.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        throw new UnsupportedOperationException("CarouselView doesn't support setLayoutManager(LayoutManager)");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    @Deprecated
    public void setOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
        throw new UnsupportedOperationException("setOnScrollListener(RecyclerView.OnScrollListener) is not supported, use setOnScrollListener(CarouselView.OnScrollListener) instead.");
    }

    public void setTransformer(f fVar) {
        setTransformerInternal(fVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void smoothScrollToPosition(int i2) {
        CarouselLayoutManager carouselLayoutManager = this.a;
        int itemCount = carouselLayoutManager.getItemCount();
        if (itemCount != 0 && (carouselLayoutManager.b || (i2 >= 0 && i2 < itemCount))) {
            this.g = false;
            super.smoothScrollToPosition(i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public CarouselLayoutManager getLayoutManager() {
        return this.a;
    }

    public void setLayoutManager(CarouselLayoutManager carouselLayoutManager) {
        if (carouselLayoutManager != null) {
            throw new UnsupportedOperationException("setLayoutManager(CarouselLayoutManager) is not yet supported.");
        }
        throw new NullPointerException("CarouselLayoutManager cannot be null");
    }

    public jx(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.b = CarouselLayoutManager.s;
        this.f = 0.0f;
        this.h = new a();
        a();
    }
}
