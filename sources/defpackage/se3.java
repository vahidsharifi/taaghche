package defpackage;

import android.animation.Animator;
import android.util.StateSet;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class se3 {
    public final ArrayList<b> a;
    public b b;
    public Animator c;
    public WeakReference<e8> d;
    public a e;

    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            se3 se3Var = se3.this;
            if (se3Var.c == animator) {
                se3Var.c = null;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public static class b {
        public final int[] a;
        public final Animator b;
        public Animator.AnimatorListener c;

        public b(int[] iArr, Animator animator, Animator.AnimatorListener animatorListener) {
            this.a = iArr;
            this.b = animator;
            this.c = animatorListener;
        }
    }

    public se3(e8 e8Var) {
        ArrayList<b> arrayList = new ArrayList<>();
        this.a = arrayList;
        this.b = null;
        this.c = null;
        this.e = new a();
        e8 e8VarB = b();
        if (e8VarB == e8Var) {
            return;
        }
        if (e8VarB != null) {
            e8 e8VarB2 = b();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                Animator animator = this.a.get(i).b;
                if (e8VarB2.getAnimator() == animator) {
                    animator.cancel();
                }
            }
            this.d = null;
            this.b = null;
            this.c = null;
        }
        if (e8Var != null) {
            this.d = new WeakReference<>(e8Var);
        }
    }

    public final void a(int[] iArr, Animator animator, Animator.AnimatorListener animatorListener) {
        b bVar = new b(iArr, animator, animatorListener);
        animator.addListener(this.e);
        this.a.add(bVar);
    }

    public final e8 b() {
        WeakReference<e8> weakReference = this.d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final void c(int[] iArr) {
        b bVar;
        int size = this.a.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                bVar = null;
                break;
            }
            bVar = this.a.get(i);
            if (StateSet.stateSetMatches(bVar.a, iArr)) {
                break;
            } else {
                i++;
            }
        }
        b bVar2 = this.b;
        if (bVar == bVar2) {
            return;
        }
        if (bVar2 != null && this.c != null) {
            e8 e8VarB = b();
            if (e8VarB != null) {
                Animator animator = e8VarB.getAnimator();
                Animator animator2 = this.c;
                if (animator == animator2) {
                    animator2.cancel();
                }
            }
            this.c = null;
        }
        this.b = bVar;
        View view = (View) this.d.get();
        if (bVar == null || view == null || view.getVisibility() != 0) {
            return;
        }
        bVar.c.onAnimationStart(bVar.b);
        Animator animator3 = bVar.b;
        this.c = animator3;
        animator3.start();
    }
}
