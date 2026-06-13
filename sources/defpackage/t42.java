package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.metrics.Trace;
import ir.mservices.mybook.fragments.QuoteCommentsListFragment;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t42 extends Fragment {
    public static Trace j;
    public oi3 a;
    public om b;
    public g60 c;
    public xx2 d;
    public kx3 e;
    public pk2 f;
    public rt0 g;
    public MservicesActivity h;
    public boolean i;

    public class a implements Runnable {
        public final /* synthetic */ CharSequence a;

        public a(CharSequence charSequence) {
            this.a = charSequence;
        }

        @Override // java.lang.Runnable
        public final void run() {
            CharSequence charSequence;
            t42 t42Var = t42.this;
            t42Var.i = true;
            if (t42Var.getUserVisibleHint() && t42.this.isAdded() && (charSequence = this.a) != null) {
                pa.e(t42.this.h, charSequence.toString(), "MservicesActivity");
            }
        }
    }

    public int A2() {
        return 17;
    }

    public int B2(mc mcVar) {
        return mcVar.Q0(this.h);
    }

    public boolean C2() {
        return !(this instanceof y80);
    }

    public boolean D2() {
        return !(this instanceof v0);
    }

    public boolean E2() {
        return this instanceof mw3;
    }

    public boolean F2() {
        return !(this instanceof QuoteCommentsListFragment);
    }

    public boolean G2() {
        return false;
    }

    public boolean H2() {
        return this instanceof qw0;
    }

    public void I2(View view, int i) {
    }

    public void J2(boolean z) {
    }

    public boolean K2() {
        return !(this instanceof v0);
    }

    public final void L2(String str, String str2) {
        this.h.a(str, str2);
    }

    public void M2() {
        this.h.W();
    }

    public abstract void N2(mc mcVar);

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.h = (MservicesActivity) context;
        FirebasePerformance firebasePerformance = FirebasePerformance.getInstance();
        StringBuilder sbA = p12.a("فرگمنت: ");
        sbA.append((Object) y2());
        Trace traceNewTrace = firebasePerformance.newTrace(sbA.toString());
        j = traceNewTrace;
        traceNewTrace.start();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.i = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        CharSequence charSequenceY2 = y2();
        if (charSequenceY2 == null) {
            this.h.getClass();
        } else {
            MservicesActivity mservicesActivity = this.h;
            charSequenceY2.toString();
            mservicesActivity.getClass();
        }
        new Handler().post(new a(charSequenceY2));
        qk3.j(this.h, B2(qk3.b()));
        N2(qk3.b());
        j.stop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z && this.i && y2() != null) {
            pa.e(this.h, y2().toString(), "MservicesActivity");
        }
    }

    public boolean u2() {
        return false;
    }

    public void v2() {
        this.h.Y();
    }

    public ArrayList<q1> w2() {
        return null;
    }

    public View x2() {
        return null;
    }

    public CharSequence y2() {
        return z2();
    }

    public abstract CharSequence z2();
}
