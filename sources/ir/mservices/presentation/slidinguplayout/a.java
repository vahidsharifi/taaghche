package ir.mservices.presentation.slidinguplayout;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.widget.ScrollerCompat;
import defpackage.p12;
import ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final InterpolatorC0152a u = new InterpolatorC0152a();
    public int a;
    public int b;
    public float[] d;
    public float[] e;
    public float[] f;
    public float[] g;
    public int[] h;
    public int[] i;
    public int[] j;
    public VelocityTracker k;
    public float l;
    public float m;
    public int n;
    public ScrollerCompat o;
    public final c p;
    public View q;
    public boolean r;
    public final ViewGroup s;
    public int c = -1;
    public final b t = new b();

    /* JADX INFO: renamed from: ir.mservices.presentation.slidinguplayout.a$a, reason: collision with other inner class name */
    public class InterpolatorC0152a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.p(0);
        }
    }

    public static abstract class c {
        public abstract void a(int i);
    }

    public a(Context context, ViewGroup viewGroup, Interpolator interpolator, c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        this.s = viewGroup;
        this.p = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.n = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.b = viewConfiguration.getScaledTouchSlop();
        this.l = viewConfiguration.getScaledMaximumFlingVelocity();
        this.m = viewConfiguration.getScaledMinimumFlingVelocity();
        this.o = ScrollerCompat.create(context, interpolator == null ? u : interpolator);
    }

    public final void a() {
        b();
        if (this.a == 2) {
            this.o.getCurrX();
            this.o.getCurrY();
            this.o.abortAnimation();
            this.o.getCurrX();
            this.p.a(this.o.getCurrY());
        }
        p(0);
    }

    public final void b() {
        this.c = -1;
        float[] fArr = this.d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.e, 0.0f);
            Arrays.fill(this.f, 0.0f);
            Arrays.fill(this.g, 0.0f);
            Arrays.fill(this.h, 0);
            Arrays.fill(this.i, 0);
            Arrays.fill(this.j, 0);
        }
        VelocityTracker velocityTracker = this.k;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.k = null;
        }
    }

    public final boolean c(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.h[i] & i2) != i2 || (0 & i2) == 0 || (this.j[i] & i2) == i2 || (this.i[i] & i2) == i2) {
            return false;
        }
        int i3 = this.b;
        if (fAbs <= i3 && fAbs2 <= i3) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.p.getClass();
        }
        return (this.i[i] & i2) == 0 && fAbs > ((float) this.b);
    }

    public final boolean d(View view, float f) {
        if (view == null) {
            return false;
        }
        this.p.getClass();
        return (SlidingUpPanelLayout.this.z > 0) && Math.abs(f) > ((float) this.b);
    }

    public final float e(float f, float f2, float f3) {
        float fAbs = Math.abs(f);
        if (fAbs < f2) {
            return 0.0f;
        }
        return fAbs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    public final void f(int i) {
        float[] fArr = this.d;
        if (fArr == null || fArr.length <= i) {
            return;
        }
        fArr[i] = 0.0f;
        this.e[i] = 0.0f;
        this.f[i] = 0.0f;
        this.g[i] = 0.0f;
        this.h[i] = 0;
        this.i[i] = 0;
        this.j[i] = 0;
    }

    public final int g(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.s.getWidth();
        float f = width / 2;
        double dMin = Math.min(1.0f, Math.abs(i) / width) - 0.5f;
        Double.isNaN(dMin);
        Double.isNaN(dMin);
        float fSin = (((float) Math.sin((float) (dMin * 0.4712389167638204d))) * f) + f;
        int iAbs = Math.abs(i2);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(float r10) {
        /*
            r9 = this;
            r0 = 1
            r9.r = r0
            ir.mservices.presentation.slidinguplayout.a$c r1 = r9.p
            android.view.View r2 = r9.q
            ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout$a r1 = (ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout.a) r1
            ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout r3 = ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout.this
            boolean r4 = r3.h
            if (r4 == 0) goto L10
            float r10 = -r10
        L10:
            r4 = 0
            int r5 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r5 <= 0) goto L22
            float r5 = r3.y
            float r6 = r3.A
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 > 0) goto L22
            int r10 = r3.d(r6)
            goto L78
        L22:
            r5 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r6 <= 0) goto L35
            float r6 = r3.y
            float r7 = r3.A
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 <= 0) goto L35
            int r10 = r3.d(r5)
            goto L78
        L35:
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r6 >= 0) goto L46
            float r6 = r3.y
            float r7 = r3.A
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 < 0) goto L46
            int r10 = r3.d(r7)
            goto L78
        L46:
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 >= 0) goto L57
            float r10 = r3.y
            float r6 = r3.A
            int r10 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r10 >= 0) goto L57
            int r10 = r3.d(r4)
            goto L78
        L57:
            float r10 = r3.y
            float r6 = r3.A
            float r7 = r6 + r5
            r8 = 1073741824(0x40000000, float:2.0)
            float r7 = r7 / r8
            int r7 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r7 < 0) goto L69
            int r10 = r3.d(r5)
            goto L78
        L69:
            float r5 = r6 / r8
            int r10 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r10 < 0) goto L74
            int r10 = r3.d(r6)
            goto L78
        L74:
            int r10 = r3.d(r4)
        L78:
            ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout r3 = ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout.this
            ir.mservices.presentation.slidinguplayout.a r3 = r3.K
            if (r3 == 0) goto La4
            int r2 = r2.getLeft()
            boolean r4 = r3.r
            if (r4 == 0) goto L9c
            android.view.VelocityTracker r4 = r3.k
            int r5 = r3.c
            float r4 = androidx.core.view.VelocityTrackerCompat.getXVelocity(r4, r5)
            int r4 = (int) r4
            android.view.VelocityTracker r5 = r3.k
            int r6 = r3.c
            float r5 = androidx.core.view.VelocityTrackerCompat.getYVelocity(r5, r6)
            int r5 = (int) r5
            r3.j(r2, r10, r4, r5)
            goto La4
        L9c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased"
            r10.<init>(r0)
            throw r10
        La4:
            ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout r10 = ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout.this
            r10.invalidate()
            r10 = 0
            r9.r = r10
            int r1 = r9.a
            if (r1 != r0) goto Lb3
            r9.p(r10)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.presentation.slidinguplayout.a.h(float):void");
    }

    public final View i(int i, int i2) {
        for (int childCount = this.s.getChildCount() - 1; childCount >= 0; childCount--) {
            ViewGroup viewGroup = this.s;
            this.p.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean j(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int left = this.q.getLeft();
        int top = this.q.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.o.abortAnimation();
            p(0);
            return false;
        }
        int i7 = (int) this.m;
        int i8 = (int) this.l;
        int iAbs = Math.abs(i3);
        if (iAbs < i7) {
            i3 = 0;
        } else if (iAbs > i8) {
            i3 = i3 > 0 ? i8 : -i8;
        }
        int i9 = (int) this.m;
        int i10 = (int) this.l;
        int iAbs2 = Math.abs(i4);
        if (iAbs2 < i9) {
            i4 = 0;
        } else if (iAbs2 > i10) {
            i4 = i4 > 0 ? i10 : -i10;
        }
        int iAbs3 = Math.abs(i5);
        int iAbs4 = Math.abs(i6);
        int iAbs5 = Math.abs(i3);
        int iAbs6 = Math.abs(i4);
        int i11 = iAbs5 + iAbs6;
        int i12 = iAbs3 + iAbs4;
        if (i3 != 0) {
            f = iAbs5;
            f2 = i11;
        } else {
            f = iAbs3;
            f2 = i12;
        }
        float f5 = f / f2;
        if (i4 != 0) {
            f3 = iAbs6;
            f4 = i11;
        } else {
            f3 = iAbs4;
            f4 = i12;
        }
        this.p.getClass();
        this.o.startScroll(left, top, i5, i6, (int) ((g(i6, i4, SlidingUpPanelLayout.this.z) * (f3 / f4)) + (g(i5, i3, 0) * f5)));
        p(2);
        return true;
    }

    public final void k(MotionEvent motionEvent) {
        int i;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (actionMasked == 0) {
            b();
        }
        if (this.k == null) {
            this.k = VelocityTracker.obtain();
        }
        this.k.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = MotionEventCompat.getPointerId(motionEvent, 0);
            View viewI = i((int) x, (int) y);
            n(x, y, pointerId);
            q(viewI, pointerId);
            if ((this.h[pointerId] & 0) != 0) {
                this.p.getClass();
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.a == 1) {
                l();
            }
            b();
            return;
        }
        if (actionMasked == 2) {
            if (this.a != 1) {
                int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
                while (i2 < pointerCount) {
                    int pointerId2 = MotionEventCompat.getPointerId(motionEvent, i2);
                    float x2 = MotionEventCompat.getX(motionEvent, i2);
                    float y2 = MotionEventCompat.getY(motionEvent, i2);
                    float f = x2 - this.d[pointerId2];
                    float f2 = y2 - this.e[pointerId2];
                    m(f, f2, pointerId2);
                    if (this.a != 1) {
                        View viewI2 = i((int) this.d[pointerId2], (int) this.e[pointerId2]);
                        if (d(viewI2, f2) && q(viewI2, pointerId2)) {
                            break;
                        } else {
                            i2++;
                        }
                    } else {
                        break;
                    }
                }
                o(motionEvent);
                return;
            }
            int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.c);
            float x3 = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
            float y3 = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
            float[] fArr = this.f;
            int i3 = this.c;
            int i4 = (int) (x3 - fArr[i3]);
            int i5 = (int) (y3 - this.g[i3]);
            this.q.getLeft();
            int top = this.q.getTop() + i5;
            int left = this.q.getLeft();
            int top2 = this.q.getTop();
            if (i4 != 0) {
                this.p.getClass();
                this.q.offsetLeftAndRight(0 - left);
            }
            if (i5 != 0) {
                SlidingUpPanelLayout.a aVar = (SlidingUpPanelLayout.a) this.p;
                SlidingUpPanelLayout slidingUpPanelLayout = SlidingUpPanelLayout.this;
                int[] iArr = SlidingUpPanelLayout.N;
                int iD = slidingUpPanelLayout.d(0.0f);
                int iD2 = SlidingUpPanelLayout.this.d(1.0f);
                top = SlidingUpPanelLayout.this.h ? Math.min(Math.max(top, iD2), iD) : Math.min(Math.max(top, iD), iD2);
                this.q.offsetTopAndBottom(top - top2);
            }
            if (i4 != 0 || i5 != 0) {
                this.p.a(top);
            }
            o(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.a == 1) {
                h(0.0f);
            }
            b();
            return;
        }
        if (actionMasked != 5) {
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
            if (this.a == 1 && pointerId3 == this.c) {
                int pointerCount2 = MotionEventCompat.getPointerCount(motionEvent);
                while (true) {
                    if (i2 >= pointerCount2) {
                        i = -1;
                        break;
                    }
                    int pointerId4 = MotionEventCompat.getPointerId(motionEvent, i2);
                    if (pointerId4 != this.c) {
                        View viewI3 = i((int) MotionEventCompat.getX(motionEvent, i2), (int) MotionEventCompat.getY(motionEvent, i2));
                        View view = this.q;
                        if (viewI3 == view && q(view, pointerId4)) {
                            i = this.c;
                            break;
                        }
                    }
                    i2++;
                }
                if (i == -1) {
                    l();
                }
            }
            f(pointerId3);
            return;
        }
        int pointerId5 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
        float x4 = MotionEventCompat.getX(motionEvent, actionIndex);
        float y4 = MotionEventCompat.getY(motionEvent, actionIndex);
        n(x4, y4, pointerId5);
        if (this.a == 0) {
            q(i((int) x4, (int) y4), pointerId5);
            if ((this.h[pointerId5] & 0) != 0) {
                this.p.getClass();
                return;
            }
            return;
        }
        int i6 = (int) x4;
        int i7 = (int) y4;
        View view2 = this.q;
        if (view2 != null && i6 >= view2.getLeft() && i6 < view2.getRight() && i7 >= view2.getTop() && i7 < view2.getBottom()) {
            i2 = 1;
        }
        if (i2 != 0) {
            q(this.q, pointerId5);
        }
    }

    public final void l() {
        this.k.computeCurrentVelocity(1000, this.l);
        e(VelocityTrackerCompat.getXVelocity(this.k, this.c), this.m, this.l);
        h(e(VelocityTrackerCompat.getYVelocity(this.k, this.c), this.m, this.l));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final void m(float f, float f2, int i) {
        boolean zC = c(f, f2, i, 1);
        ?? r0 = zC;
        if (c(f2, f, i, 4)) {
            r0 = (zC ? 1 : 0) | 4;
        }
        ?? r02 = r0;
        if (c(f, f2, i, 2)) {
            r02 = (r0 == true ? 1 : 0) | 2;
        }
        ?? r03 = r02;
        if (c(f2, f, i, 8)) {
            r03 = (r02 == true ? 1 : 0) | 8;
        }
        if (r03 != 0) {
            int[] iArr = this.i;
            iArr[i] = iArr[i] | r03;
            this.p.getClass();
        }
    }

    public final void n(float f, float f2, int i) {
        float[] fArr = this.d;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.d = fArr2;
            this.e = fArr3;
            this.f = fArr4;
            this.g = fArr5;
            this.h = iArr;
            this.i = iArr2;
            this.j = iArr3;
        }
        float[] fArr9 = this.d;
        this.f[i] = f;
        fArr9[i] = f;
        float[] fArr10 = this.e;
        this.g[i] = f2;
        fArr10[i] = f2;
        int[] iArr7 = this.h;
        int i3 = (int) f;
        int i4 = (int) f2;
        int i5 = i3 < this.s.getLeft() + this.n ? 1 : 0;
        if (i4 < this.s.getTop() + this.n) {
            i5 |= 4;
        }
        if (i3 > this.s.getRight() - this.n) {
            i5 |= 2;
        }
        if (i4 > this.s.getBottom() - this.n) {
            i5 |= 8;
        }
        iArr7[i] = i5;
    }

    public final void o(MotionEvent motionEvent) {
        float[] fArr;
        int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = MotionEventCompat.getPointerId(motionEvent, i);
            float x = MotionEventCompat.getX(motionEvent, i);
            float y = MotionEventCompat.getY(motionEvent, i);
            float[] fArr2 = this.f;
            if (fArr2 != null && (fArr = this.g) != null && fArr2.length > pointerId && fArr.length > pointerId) {
                fArr2[pointerId] = x;
                fArr[pointerId] = y;
            }
        }
    }

    public final void p(int i) {
        if (this.a != i) {
            this.a = i;
            SlidingUpPanelLayout.a aVar = (SlidingUpPanelLayout.a) this.p;
            SlidingUpPanelLayout slidingUpPanelLayout = SlidingUpPanelLayout.this;
            a aVar2 = slidingUpPanelLayout.K;
            if (aVar2 != null && aVar2.a == 0) {
                slidingUpPanelLayout.y = slidingUpPanelLayout.e(slidingUpPanelLayout.p.getTop());
                SlidingUpPanelLayout.this.c();
                SlidingUpPanelLayout slidingUpPanelLayout2 = SlidingUpPanelLayout.this;
                float f = slidingUpPanelLayout2.y;
                if (f == 1.0f) {
                    slidingUpPanelLayout2.j();
                    SlidingUpPanelLayout.this.setPanelStateInternal(SlidingUpPanelLayout.d.EXPANDED);
                } else if (f == 0.0f) {
                    slidingUpPanelLayout2.setPanelStateInternal(SlidingUpPanelLayout.d.COLLAPSED);
                } else if (f < 0.0f) {
                    slidingUpPanelLayout2.setPanelStateInternal(SlidingUpPanelLayout.d.HIDDEN);
                    SlidingUpPanelLayout.this.p.setVisibility(4);
                } else {
                    slidingUpPanelLayout2.j();
                    SlidingUpPanelLayout.this.setPanelStateInternal(SlidingUpPanelLayout.d.ANCHORED);
                }
            }
            if (this.a == 0) {
                this.q = null;
            }
        }
    }

    public final boolean q(View view, int i) {
        if (view == this.q && this.c == i) {
            return true;
        }
        if (view != null) {
            SlidingUpPanelLayout slidingUpPanelLayout = SlidingUpPanelLayout.this;
            if (!slidingUpPanelLayout.B && view == slidingUpPanelLayout.p) {
                this.c = i;
                if (view.getParent() != this.s) {
                    StringBuilder sbA = p12.a("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (");
                    sbA.append(this.s);
                    sbA.append(")");
                    throw new IllegalArgumentException(sbA.toString());
                }
                this.q = view;
                this.c = i;
                SlidingUpPanelLayout.this.h();
                p(1);
                return true;
            }
        }
        return false;
    }
}
