package androidx.dynamicanimation.animation;

import android.view.Choreographer;
import androidx.annotation.RequiresApi;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class AnimationHandler {
    public static final ThreadLocal<AnimationHandler> g = new ThreadLocal<>();
    public c d;
    public final SimpleArrayMap<AnimationFrameCallback, Long> a = new SimpleArrayMap<>();
    public final ArrayList<AnimationFrameCallback> b = new ArrayList<>();
    public final a c = new a();
    public long e = 0;
    public boolean f = false;

    public interface AnimationFrameCallback {
        boolean doAnimationFrame(long j);
    }

    public class a {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0045 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void a() {
            /*
                r11 = this;
                androidx.dynamicanimation.animation.AnimationHandler r0 = androidx.dynamicanimation.animation.AnimationHandler.this
                long r1 = android.os.SystemClock.uptimeMillis()
                r0.e = r1
                androidx.dynamicanimation.animation.AnimationHandler r0 = androidx.dynamicanimation.animation.AnimationHandler.this
                long r1 = r0.e
                long r3 = android.os.SystemClock.uptimeMillis()
                r5 = 0
                r6 = 0
            L12:
                java.util.ArrayList<androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallback> r7 = r0.b
                int r7 = r7.size()
                if (r6 >= r7) goto L48
                java.util.ArrayList<androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallback> r7 = r0.b
                java.lang.Object r7 = r7.get(r6)
                androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallback r7 = (androidx.dynamicanimation.animation.AnimationHandler.AnimationFrameCallback) r7
                if (r7 != 0) goto L25
                goto L45
            L25:
                androidx.collection.SimpleArrayMap<androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallback, java.lang.Long> r8 = r0.a
                java.lang.Object r8 = r8.get(r7)
                java.lang.Long r8 = (java.lang.Long) r8
                if (r8 != 0) goto L30
                goto L3d
            L30:
                long r8 = r8.longValue()
                int r10 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r10 >= 0) goto L3f
                androidx.collection.SimpleArrayMap<androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallback, java.lang.Long> r8 = r0.a
                r8.remove(r7)
            L3d:
                r8 = 1
                goto L40
            L3f:
                r8 = 0
            L40:
                if (r8 == 0) goto L45
                r7.doAnimationFrame(r1)
            L45:
                int r6 = r6 + 1
                goto L12
            L48:
                boolean r1 = r0.f
                if (r1 == 0) goto L66
                java.util.ArrayList<androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallback> r1 = r0.b
                int r1 = r1.size()
            L52:
                int r1 = r1 + (-1)
                if (r1 < 0) goto L64
                java.util.ArrayList<androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallback> r2 = r0.b
                java.lang.Object r2 = r2.get(r1)
                if (r2 != 0) goto L52
                java.util.ArrayList<androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallback> r2 = r0.b
                r2.remove(r1)
                goto L52
            L64:
                r0.f = r5
            L66:
                androidx.dynamicanimation.animation.AnimationHandler r0 = androidx.dynamicanimation.animation.AnimationHandler.this
                java.util.ArrayList<androidx.dynamicanimation.animation.AnimationHandler$AnimationFrameCallback> r0 = r0.b
                int r0 = r0.size()
                if (r0 <= 0) goto L88
                androidx.dynamicanimation.animation.AnimationHandler r0 = androidx.dynamicanimation.animation.AnimationHandler.this
                androidx.dynamicanimation.animation.AnimationHandler$c r1 = r0.d
                if (r1 != 0) goto L7f
                androidx.dynamicanimation.animation.AnimationHandler$c r1 = new androidx.dynamicanimation.animation.AnimationHandler$c
                androidx.dynamicanimation.animation.AnimationHandler$a r2 = r0.c
                r1.<init>(r2)
                r0.d = r1
            L7f:
                androidx.dynamicanimation.animation.AnimationHandler$c r0 = r0.d
                android.view.Choreographer r1 = r0.b
                androidx.dynamicanimation.animation.AnimationHandler$c$a r0 = r0.c
                r1.postFrameCallback(r0)
            L88:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.AnimationHandler.a.a():void");
        }
    }

    public static abstract class b {
        public final a a;

        public b(a aVar) {
            this.a = aVar;
        }
    }

    @RequiresApi(16)
    public static class c extends b {
        public final Choreographer b;
        public final a c;

        public class a implements Choreographer.FrameCallback {
            public a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                c.this.a.a();
            }
        }

        public c(a aVar) {
            super(aVar);
            this.b = Choreographer.getInstance();
            this.c = new a();
        }
    }

    public static AnimationHandler a() {
        ThreadLocal<AnimationHandler> threadLocal = g;
        if (threadLocal.get() == null) {
            threadLocal.set(new AnimationHandler());
        }
        return threadLocal.get();
    }
}
