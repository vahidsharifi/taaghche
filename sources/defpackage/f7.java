package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.trackselection.TrackSelectionOverrides;
import defpackage.or2;
import defpackage.q6;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f7 implements q6.e, Bundleable.Creator, or2.c, r80 {
    public static final /* synthetic */ f7 b = new f7(0);
    public static final /* synthetic */ f7 c = new f7(1);
    public static final /* synthetic */ f7 d = new f7(2);
    public static final /* synthetic */ f7 e = new f7(3);
    public static final /* synthetic */ f7 f = new f7(0);
    public static final /* synthetic */ f7 g = new f7(1);
    public final /* synthetic */ int a;

    public /* synthetic */ f7(int i) {
        this.a = i;
    }

    @Override // or2.c
    public void a(yo0 yo0Var) {
        yo0Var.y("syncDate", yo0Var.j("book").g());
    }

    @Override // defpackage.r80
    public void accept(Object obj) {
        switch (this.a) {
            case 0:
                Throwable th = (Throwable) obj;
                pa.d(th);
                pa.i(th);
                break;
            default:
                ((Throwable) obj).printStackTrace();
                break;
        }
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.a) {
            case 1:
                return Player.Commands.fromBundle(bundle);
            default:
                return TrackSelectionOverrides.TrackSelectionOverride.lambda$static$0(bundle);
        }
    }

    @Override // q6.e
    public Animator getAnimator() {
        final vt3 vt3Var = new vt3();
        vt3Var.setInterpolator(new FastOutLinearInInterpolator());
        vt3Var.b = new dc2() { // from class: f6
            public final /* synthetic */ int b = 80;

            @Override // defpackage.dc2
            public final void c() {
                vt3 vt3Var2 = vt3Var;
                int i = this.b;
                View view = vt3Var2.a;
                int measuredHeight = view.getMeasuredHeight();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                boolean z = (i & 80) == 80;
                if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    measuredHeight += z ? marginLayoutParams.bottomMargin : marginLayoutParams.topMargin;
                }
                float[] fArr = new float[2];
                fArr[0] = view.getTranslationY();
                fArr[1] = z ? measuredHeight : -measuredHeight;
                vt3Var2.setFloatValues(fArr);
                vt3Var2.setDuration((long) ((1.0f - Math.abs(view.getTranslationY() / measuredHeight)) * 200.0f));
            }
        };
        vt3Var.addUpdateListener(new l6(vt3Var, 0));
        return vt3Var;
    }
}
