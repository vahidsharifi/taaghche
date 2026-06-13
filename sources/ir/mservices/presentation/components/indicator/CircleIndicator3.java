package ir.mservices.presentation.components.indicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import ir.mservices.presentation.components.indicator.a;

/* JADX INFO: loaded from: classes2.dex */
public class CircleIndicator3 extends ir.mservices.presentation.components.indicator.a {
    public ViewPager2 l;
    public final a m;
    public final b n;

    public class a extends ViewPager2.OnPageChangeCallback {
        public a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageSelected(int i) {
            View childAt;
            CircleIndicator3 circleIndicator3 = CircleIndicator3.this;
            if (i == circleIndicator3.j || circleIndicator3.l.getAdapter() == null || CircleIndicator3.this.l.getAdapter().getItemCount() <= 0) {
                return;
            }
            CircleIndicator3 circleIndicator32 = CircleIndicator3.this;
            if (circleIndicator32.j == i) {
                return;
            }
            if (circleIndicator32.g.isRunning()) {
                circleIndicator32.g.end();
                circleIndicator32.g.cancel();
            }
            if (circleIndicator32.f.isRunning()) {
                circleIndicator32.f.end();
                circleIndicator32.f.cancel();
            }
            int i2 = circleIndicator32.j;
            if (i2 >= 0 && (childAt = circleIndicator32.getChildAt(i2)) != null) {
                childAt.setBackgroundResource(circleIndicator32.e);
                circleIndicator32.g.setTarget(childAt);
                circleIndicator32.g.start();
            }
            View childAt2 = circleIndicator32.getChildAt(i);
            if (childAt2 != null) {
                childAt2.setBackgroundResource(circleIndicator32.d);
                circleIndicator32.f.setTarget(childAt2);
                circleIndicator32.f.start();
            }
            circleIndicator32.j = i;
        }
    }

    public CircleIndicator3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = new a();
        this.n = new b();
    }

    public final void c() {
        RecyclerView.Adapter adapter = this.l.getAdapter();
        a(adapter == null ? 0 : adapter.getItemCount(), this.l.getCurrentItem());
    }

    public RecyclerView.AdapterDataObserver getAdapterDataObserver() {
        return this.n;
    }

    @Override // ir.mservices.presentation.components.indicator.a
    public /* bridge */ /* synthetic */ void setIndicatorCreatedListener(@Nullable a.InterfaceC0149a interfaceC0149a) {
        super.setIndicatorCreatedListener(interfaceC0149a);
    }

    public void setViewPager(@Nullable ViewPager2 viewPager2) {
        this.l = viewPager2;
        if (viewPager2 == null || viewPager2.getAdapter() == null) {
            return;
        }
        this.j = -1;
        c();
        this.l.unregisterOnPageChangeCallback(this.m);
        this.l.registerOnPageChangeCallback(this.m);
        this.m.onPageSelected(this.l.getCurrentItem());
    }

    public class b extends RecyclerView.AdapterDataObserver {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            super.onChanged();
            ViewPager2 viewPager2 = CircleIndicator3.this.l;
            if (viewPager2 == null) {
                return;
            }
            RecyclerView.Adapter adapter = viewPager2.getAdapter();
            int itemCount = adapter != null ? adapter.getItemCount() : 0;
            if (itemCount == CircleIndicator3.this.getChildCount()) {
                return;
            }
            CircleIndicator3 circleIndicator3 = CircleIndicator3.this;
            if (circleIndicator3.j < itemCount) {
                circleIndicator3.j = circleIndicator3.l.getCurrentItem();
            } else {
                circleIndicator3.j = -1;
            }
            CircleIndicator3.this.c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2) {
            super.onItemRangeChanged(i, i2);
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i, int i2) {
            super.onItemRangeInserted(i, i2);
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i, int i2, int i3) {
            super.onItemRangeMoved(i, i2, i3);
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i, int i2) {
            super.onItemRangeRemoved(i, i2);
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2, @Nullable Object obj) {
            super.onItemRangeChanged(i, i2, obj);
            onChanged();
        }
    }

    public CircleIndicator3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = new a();
        this.n = new b();
    }
}
