package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.annotation.AnimRes;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zas;
import com.google.android.gms.internal.maps.zze;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import defpackage.ua0;
import defpackage.z02;
import io.adtrace.sdk.Constants;
import ir.mservices.mybook.R;
import java.util.concurrent.atomic.AtomicLong;
import kotlinx.coroutines.a;

/* JADX INFO: loaded from: classes3.dex */
public final class y53 implements zas, zze, Continuation, ct3 {
    public static t53 a;
    public static long b;
    public static final y53 c = new y53();
    public static final int[] d = {R.attr.umanoAnchorPoint, R.attr.umanoClipPanel, R.attr.umanoDragView, R.attr.umanoFadeColor, R.attr.umanoFlingVelocity, R.attr.umanoInitialState, R.attr.umanoOverlay, R.attr.umanoPanelHeight, R.attr.umanoParallaxOffset, R.attr.umanoScrollInterpolator, R.attr.umanoScrollableView, R.attr.umanoShadowHeight};
    public static gi1 e;

    public static long a(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j3 = j2 + j;
        } while (!atomicLong.compareAndSet(j2, j3 >= 0 ? j3 : Long.MAX_VALUE));
        return j2;
    }

    public static void b(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }

    @NonNull
    public static oa0 d(int i) {
        return i != 0 ? i != 1 ? new lz2() : new qc0() : new lz2();
    }

    public static final Class e(un1 un1Var) {
        kb.f(un1Var, "<this>");
        Class<?> clsA = ((b40) un1Var).a();
        kb.d(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsA;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class f(un1 un1Var) {
        kb.f(un1Var, "<this>");
        Class<?> clsA = ((b40) un1Var).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                }
                break;
            case 104431:
                if (!name.equals("int")) {
                }
                break;
            case 3039496:
                if (!name.equals("byte")) {
                }
                break;
            case 3052374:
                if (!name.equals("char")) {
                }
                break;
            case 3327612:
                if (!name.equals(Constants.LONG)) {
                }
                break;
            case 3625364:
                if (!name.equals("void")) {
                }
                break;
            case 64711720:
                if (!name.equals("boolean")) {
                }
                break;
            case 97526364:
                if (!name.equals("float")) {
                }
                break;
            case 109413500:
                if (!name.equals("short")) {
                }
                break;
        }
        return clsA;
    }

    public static final void g(qa0 qa0Var, Throwable th) {
        try {
            ua0 ua0Var = (ua0) qa0Var.get(ua0.a.a);
            if (ua0Var != null) {
                ua0Var.handleException(th);
            } else {
                a.a(qa0Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                nu.a(runtimeException, th);
                th = runtimeException;
            }
            a.a(qa0Var, th);
        }
    }

    public static void h(int i) {
        gi1 gi1Var = e;
        if (gi1Var != null) {
            gi1Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            gi1Var.c("inf_click_subscription", bundle);
        }
    }

    public static int i(int i) {
        return Color.argb(Color.alpha(i), Math.min(Math.round(Color.red(i) * 0.7f), 255), Math.min(Math.round(Color.green(i) * 0.7f), 255), Math.min(Math.round(Color.blue(i) * 0.7f), 255));
    }

    public static long j(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                j03.b(new IllegalStateException(v1.c("More produced than requested: ", j3)));
                j3 = 0;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
        return j3;
    }

    public static void k(t53 t53Var) {
        if (t53Var.f != null || t53Var.g != null) {
            throw new IllegalArgumentException();
        }
        if (t53Var.d) {
            return;
        }
        synchronized (y53.class) {
            long j = b + 8192;
            if (j > 65536) {
                return;
            }
            b = j;
            t53Var.f = a;
            t53Var.c = 0;
            t53Var.b = 0;
            a = t53Var;
        }
    }

    public static final void l(@AnimRes int i, View... viewArr) {
        Animation animationLoadAnimation;
        View view = viewArr[0];
        Context context = view != null ? view.getContext() : null;
        if (context == null || (animationLoadAnimation = AnimationUtils.loadAnimation(context, i)) == null) {
            return;
        }
        animationLoadAnimation.setFillAfter(true);
        for (View view2 : viewArr) {
            if (view2 != null) {
                view2.startAnimation(animationLoadAnimation);
            }
        }
    }

    public static void m(@NonNull View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof z02) {
            ((z02) background).q(f);
        }
    }

    public static void n(@NonNull View view) {
        Drawable background = view.getBackground();
        if (background instanceof z02) {
            o(view, (z02) background);
        }
    }

    public static void o(@NonNull View view, @NonNull z02 z02Var) {
        pp0 pp0Var = z02Var.a.b;
        if (pp0Var != null && pp0Var.a) {
            float fE = kv3.e(view);
            z02.b bVar = z02Var.a;
            if (bVar.m != fE) {
                bVar.m = fE;
                z02Var.D();
            }
        }
    }

    public static final void p(float f, View... viewArr) {
        for (View view : viewArr) {
            view.animate().translationX(f).setDuration(200L).start();
        }
    }

    public static t53 q() {
        synchronized (y53.class) {
            t53 t53Var = a;
            if (t53Var == null) {
                return new t53();
            }
            a = t53Var.f;
            t53Var.f = null;
            b -= 8192;
            return t53Var;
        }
    }

    public static boolean r(byte b2) {
        return b2 > -65;
    }

    @Override // defpackage.ct3
    public Object c(com.airbnb.lottie.parser.moshi.a aVar, float f) {
        return Float.valueOf(qn1.d(aVar) * f);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* bridge */ /* synthetic */ Object then(@NonNull Task task) throws ApiException {
        if (((Boolean) task.getResult()).booleanValue()) {
            return null;
        }
        throw new ApiException(new Status(13, "listener already unregistered"));
    }
}
