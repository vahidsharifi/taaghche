package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o8 {
    public static List<WeakReference<ObjectAnimator>> a = new ArrayList();

    public static class a extends AnimatorListenerAdapter {
        public final /* synthetic */ ObjectAnimator a;

        public a(ObjectAnimator objectAnimator) {
            this.a = objectAnimator;
        }

        /* JADX WARN: Type inference failed for: r10v1, types: [java.util.ArrayList, java.util.List<java.lang.ref.WeakReference<android.animation.ObjectAnimator>>] */
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Iterator it = o8.a.iterator();
            while (it.hasNext()) {
                ObjectAnimator objectAnimator = (ObjectAnimator) ((WeakReference) it.next()).get();
                if (objectAnimator != null) {
                    ObjectAnimator objectAnimator2 = this.a;
                    PropertyValuesHolder[] values = objectAnimator.getValues();
                    PropertyValuesHolder[] values2 = objectAnimator2.getValues();
                    boolean z = false;
                    if (objectAnimator.getTarget() == objectAnimator2.getTarget() && values2.length == values.length) {
                        int length = values2.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                z = true;
                                break;
                            }
                            PropertyValuesHolder propertyValuesHolder = values2[i];
                            PropertyValuesHolder propertyValuesHolder2 = values[i];
                            if (propertyValuesHolder.getPropertyName() == null || !propertyValuesHolder.getPropertyName().equals(propertyValuesHolder2.getPropertyName())) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                    if (z) {
                        objectAnimator.cancel();
                    }
                }
            }
        }
    }

    public static void a(ObjectAnimator objectAnimator) {
        objectAnimator.addListener(new a(objectAnimator));
    }
}
