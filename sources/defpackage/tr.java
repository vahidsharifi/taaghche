package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tr extends eu3 {
    public RecyclerView b;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            tr.this.c(recyclerView.getLayoutManager().onSaveInstanceState());
            super.onScrolled(recyclerView, i, i2);
        }
    }

    public class b implements RecyclerView.OnItemTouchListener {
        public final /* synthetic */ RecyclerView a;
        public final /* synthetic */ float[] b;
        public final /* synthetic */ float[] c;

        public b(RecyclerView recyclerView, float[] fArr, float[] fArr2) {
            this.a = recyclerView;
            this.b = fArr;
            this.c = fArr2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final boolean onInterceptTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.a.getParent().requestDisallowInterceptTouchEvent(true);
            } else if (action == 2) {
                if (Math.abs(motionEvent.getX() - this.b[0]) > Math.abs(motionEvent.getY() - this.c[0])) {
                    this.a.getParent().requestDisallowInterceptTouchEvent(true);
                } else if (Math.abs(motionEvent.getY() - this.c[0]) > 10) {
                    this.a.getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            this.b[0] = motionEvent.getX();
            this.c[0] = motionEvent.getY();
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final void onRequestDisallowInterceptTouchEvent(boolean z) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final void onTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        }
    }

    public tr(Context context, RecyclerView recyclerView) {
        super(context);
        this.b = recyclerView;
        recyclerView.addOnScrollListener(new a());
        recyclerView.setNestedScrollingEnabled(false);
        this.b.addOnItemTouchListener(new b(recyclerView, new float[]{0.0f}, new float[]{0.0f}));
    }

    public final void b(Parcelable parcelable) {
        if (parcelable != null) {
            this.b.getLayoutManager().onRestoreInstanceState(parcelable);
        } else {
            this.b.getLayoutManager().scrollToPosition(0);
        }
    }

    public abstract void c(Parcelable parcelable);
}
