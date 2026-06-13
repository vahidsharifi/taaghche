package ir.mservices.mybook.checkInBox;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.motion.widget.Key;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.ap;
import defpackage.i00;
import defpackage.j00;
import defpackage.k00;
import defpackage.ma0;
import defpackage.zc;
import defpackage.zc3;
import ir.mservices.mybook.R;
import ir.mservices.mybook.checkInBox.a;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.LProgressWheel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CheckInBoxHolder extends FrameLayout implements a.InterfaceC0145a {
    public static final /* synthetic */ int j = 0;
    public View a;
    public Context b;
    public RecyclerView c;
    public LProgressWheel d;
    public List<zc> e;
    public k00 f;
    public zc3 g;
    public a h;
    public b i;

    public class a extends RecyclerView.OnScrollListener {
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            List list;
            int iFindFirstVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition();
            if (!(iFindFirstVisibleItemPosition != -1) || (list = this.a) == null || list.size() == 0 || this.a.get(iFindFirstVisibleItemPosition) == null || ((zc) this.a.get(iFindFirstVisibleItemPosition)).center == null || i != 0) {
                return;
            }
            ir.mservices.mybook.checkInBox.a.a().b(CheckInBoxHolder.a(CheckInBoxHolder.this, ((zc) this.a.get(iFindFirstVisibleItemPosition)).center));
        }
    }

    public class b extends RecyclerView.OnScrollListener {
        public final /* synthetic */ List a;

        public b(List list) {
            this.a = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            List list;
            View viewFindSnapView;
            zc3 zc3Var = CheckInBoxHolder.this.g;
            zc3Var.getClass();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            int position = (layoutManager == null || (viewFindSnapView = zc3Var.findSnapView(layoutManager)) == null) ? 0 : layoutManager.getPosition(viewFindSnapView);
            if (!(position != -1) || (list = this.a) == null || list.size() == 0 || this.a.get(position) == null || ((zc) this.a.get(position)).center == null || i != 0) {
                return;
            }
            ir.mservices.mybook.checkInBox.a.a().b(CheckInBoxHolder.a(CheckInBoxHolder.this, ((zc) this.a.get(position)).center));
        }
    }

    public CheckInBoxHolder(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = new ArrayList();
        b(context);
    }

    public static LatLng a(CheckInBoxHolder checkInBoxHolder, zc.a aVar) {
        checkInBoxHolder.getClass();
        return (ma0.m(aVar.lat) || ma0.m(aVar.lng)) ? new LatLng(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : new LatLng(aVar.lat(), aVar.lng());
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void V(zc zcVar) {
        int iIndexOf = this.e.indexOf(zcVar);
        RecyclerView recyclerView = this.c;
        if (recyclerView == null || iIndexOf == -1) {
            return;
        }
        recyclerView.smoothScrollToPosition(iIndexOf);
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void Y0(int i) {
    }

    public final void b(Context context) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        setLayoutParams(layoutParams);
        this.b = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_check_in_list, (ViewGroup) this, false);
        this.a = viewInflate;
        this.c = (RecyclerView) viewInflate.findViewById(R.id.recycler);
        this.d = (LProgressWheel) this.a.findViewById(R.id.progressBar);
        addView(this.a);
    }

    public final void c(List<zc> list) {
        ir.mservices.mybook.checkInBox.a.a().c(this);
        this.e = list;
        this.g = new zc3();
        this.h = new a(list);
        this.i = new b(list);
        if (ap.p()) {
            this.c.setLayoutManager(new LinearLayoutManager(this.b, 0, true));
            this.f = new k00(this.b, true);
            this.g.attachToRecyclerView(null);
            this.c.setAdapter(this.f);
            this.c.addOnScrollListener(this.h);
        } else {
            this.c.setLayoutManager(new LinearLayoutManager(this.b, 0, true));
            this.f = new k00(this.b, true);
            this.c.setOnFlingListener(null);
            this.g.attachToRecyclerView(this.c);
            this.c.setAdapter(this.f);
            this.c.addOnScrollListener(this.i);
        }
        this.f.b(list);
        this.c.setVisibility(0);
        ((MainActivity) ((ContextWrapper) this.b).getBaseContext()).getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.c, Key.TRANSLATION_X, r9.widthPixels, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.addListener(new i00(this));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.d, Key.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.addListener(new j00(this));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
        animatorSet.setDuration(150L);
        animatorSet.start();
    }

    public View getView() {
        return this.a;
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void k2(LatLng latLng) {
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void m2(LatLng latLng) {
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        if (configuration.orientation == 2) {
            this.g.attachToRecyclerView(null);
            this.c.removeOnScrollListener(this.i);
            this.c.addOnScrollListener(this.h);
        } else {
            this.g.attachToRecyclerView(this.c);
            this.c.removeOnScrollListener(this.h);
            this.c.addOnScrollListener(this.i);
        }
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void x(LatLng latLng, int i) {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(i);
        }
    }

    public CheckInBoxHolder(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = new ArrayList();
        b(context);
    }
}
