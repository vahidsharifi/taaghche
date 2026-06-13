package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.transition.TransitionValues;
import androidx.transition.Visibility;
import defpackage.uv3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f12<P extends uv3> extends Visibility {
    public final P a;

    @Nullable
    public uv3 b;
    public final List<uv3> c = new ArrayList();

    public f12(P p, @Nullable uv3 uv3Var) {
        this.a = p;
        this.b = uv3Var;
    }

    public static void b(List<Animator> list, @Nullable uv3 uv3Var, ViewGroup viewGroup, View view, boolean z) {
        if (uv3Var == null) {
            return;
        }
        Animator animatorA = z ? uv3Var.a(viewGroup, view) : uv3Var.b(viewGroup, view);
        if (animatorA != null) {
            list.add(animatorA);
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList, java.util.List<uv3>] */
    public final Animator c(@NonNull ViewGroup viewGroup, @NonNull View view, boolean z) {
        int iC;
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        b(arrayList, this.a, viewGroup, view, z);
        b(arrayList, this.b, viewGroup, view, z);
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            b(arrayList, (uv3) it.next(), viewGroup, view, z);
        }
        Context context = viewGroup.getContext();
        int i = io3.a;
        if (getDuration() == -1 && (iC = h42.c(context, -1)) != -1) {
            setDuration(iC);
        }
        FastOutSlowInInterpolator fastOutSlowInInterpolator = j8.b;
        if (getInterpolator() == null) {
            setInterpolator(h42.d(context, fastOutSlowInInterpolator));
        }
        m8.a(animatorSet, arrayList);
        return animatorSet;
    }

    @Override // androidx.transition.Visibility
    public final Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return c(viewGroup, view, true);
    }

    @Override // androidx.transition.Visibility
    public final Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return c(viewGroup, view, false);
    }
}
