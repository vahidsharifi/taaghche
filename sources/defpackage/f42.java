package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import androidx.annotation.AnimatorRes;

/* JADX INFO: loaded from: classes2.dex */
public interface f42 {
    void a();

    @AnimatorRes
    int b();

    void c();

    boolean d();

    void e();

    AnimatorSet f();

    void onAnimationStart(Animator animator);

    void onChange();
}
