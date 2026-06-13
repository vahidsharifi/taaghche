package defpackage;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import defpackage.vw1;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public class ip1 extends uw1 implements Drawable.Callback {
    public b b;
    public int[] c;
    public int[] d;
    public int[] e;
    public int[] f;
    public final Rect g = new Rect();
    public final Rect h = new Rect();
    public final Rect i = new Rect();
    public boolean j;

    public static class b extends Drawable.ConstantState {
        public int a;
        public a[] b;
        public int[] c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l;
        public boolean m;
        public int n;
        public boolean o;
        public boolean p;
        public boolean q;
        public int r;

        public b(b bVar, ip1 ip1Var, Resources resources) {
            this.d = -1;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = 0;
            this.q = false;
            this.r = 0;
            if (bVar == null) {
                this.a = 0;
                this.b = null;
                return;
            }
            a[] aVarArr = bVar.b;
            int i = bVar.a;
            this.a = i;
            this.b = new a[i];
            this.k = bVar.k;
            this.l = bVar.l;
            for (int i2 = 0; i2 < i; i2++) {
                this.b[i2] = new a(aVarArr[i2], ip1Var, resources);
            }
            this.m = bVar.m;
            this.n = bVar.n;
            this.o = bVar.o;
            this.p = bVar.p;
            this.q = bVar.q;
            this.r = bVar.r;
            this.c = bVar.c;
            this.d = bVar.d;
            this.e = bVar.e;
            this.f = bVar.f;
            this.g = bVar.g;
            this.h = bVar.h;
            this.i = bVar.i;
            this.j = bVar.j;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            Drawable drawable;
            if (this.c != null || super.canApplyTheme()) {
                return true;
            }
            a[] aVarArr = this.b;
            int i = this.a;
            for (int i2 = 0; i2 < i; i2++) {
                a aVar = aVarArr[i2];
                if (aVar.b != null || ((drawable = aVar.a) != null && vw1.a(drawable))) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return this.k | this.l;
        }
    }

    public ip1(@Nullable b bVar, @Nullable Resources resources) {
        b bVarE = e(bVar, resources);
        this.b = bVarE;
        if (bVarE.a > 0) {
            f();
            j();
        }
    }

    public static TypedArray h(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    @Override // defpackage.uw1, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        b bVar = this.b;
        if (bVar == null) {
            return;
        }
        a[] aVarArr = bVar.b;
        int i = bVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            Drawable drawable = aVarArr[i2].a;
            if (drawable != null) {
                vw1.a aVar = vw1.b;
                if (aVar.b(drawable)) {
                    aVar.c(drawable, theme);
                    bVar.l = drawable.getChangingConfigurations() | bVar.l;
                }
            }
        }
        f();
    }

    public final int b(a aVar) {
        b bVar = this.b;
        a[] aVarArr = bVar.b;
        int length = aVarArr != null ? aVarArr.length : 0;
        int i = bVar.a;
        if (i >= length) {
            a[] aVarArr2 = new a[length + 10];
            if (i > 0) {
                System.arraycopy(aVarArr, 0, aVarArr2, 0, i);
            }
            bVar.b = aVarArr2;
        }
        bVar.b[i] = aVar;
        bVar.a++;
        bVar.m = false;
        bVar.o = false;
        return i;
    }

    @Override // defpackage.uw1, android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        b bVar = this.b;
        return bVar != null && bVar.canApplyTheme();
    }

    public final a d(Drawable drawable, int i) {
        a aVar = new a();
        aVar.a = drawable;
        aVar.l = i;
        aVar.b = null;
        if (Build.VERSION.SDK_INT >= 19) {
            drawable.setAutoMirrored(this.b.q);
        }
        aVar.c = 0;
        aVar.d = 0;
        aVar.e = 0;
        aVar.f = 0;
        b(aVar);
        this.b.l |= drawable.getChangingConfigurations();
        drawable.setCallback(this);
        return aVar;
    }

    public b e(@Nullable b bVar, @Nullable Resources resources) {
        throw null;
    }

    public final void f() {
        int i = this.b.a;
        int[] iArr = this.c;
        if (iArr == null || iArr.length < i) {
            this.c = new int[i];
            this.d = new int[i];
            this.e = new int[i];
            this.f = new int[i];
        }
    }

    public final Drawable g() {
        b bVar = this.b;
        a[] aVarArr = bVar.b;
        int i = bVar.a;
        do {
            i--;
            if (i < 0) {
                return null;
            }
        } while (aVarArr[i].l != R.id.carbon_mask);
        return aVarArr[i].a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        b bVar = this.b;
        return changingConfigurations | bVar.l | bVar.k;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        b bVar = this.b;
        boolean z = bVar.r == 0;
        a[] aVarArr = bVar.b;
        int i = bVar.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = -1;
        for (int i5 = 0; i5 < i; i5++) {
            a aVar = aVarArr[i5];
            Drawable drawable = aVar.a;
            if (drawable != null) {
                int intrinsicHeight = aVar.j;
                if (intrinsicHeight < 0) {
                    intrinsicHeight = drawable.getIntrinsicHeight();
                }
                int i6 = intrinsicHeight + aVar.d + aVar.f + i2 + i3;
                if (i6 > i4) {
                    i4 = i6;
                }
                if (z) {
                    i2 += this.d[i5];
                    i3 += this.f[i5];
                }
            }
        }
        return i4;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i;
        int i2;
        b bVar = this.b;
        boolean z = bVar.r == 0;
        a[] aVarArr = bVar.b;
        int i3 = bVar.a;
        int i4 = -1;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            a aVar = aVarArr[i7];
            if (aVar.a != null) {
                if ((Build.VERSION.SDK_INT >= 23 ? getLayoutDirection() : 0) == 1) {
                    i = aVar.h;
                    if (i == Integer.MIN_VALUE) {
                        i = aVar.c;
                    }
                    i2 = aVar.g;
                    if (i2 == Integer.MIN_VALUE) {
                        i2 = aVar.e;
                    }
                } else {
                    i = aVar.g;
                    if (i == Integer.MIN_VALUE) {
                        i = aVar.c;
                    }
                    i2 = aVar.h;
                    if (i2 == Integer.MIN_VALUE) {
                        i2 = aVar.e;
                    }
                }
                int intrinsicWidth = aVar.i;
                if (intrinsicWidth < 0) {
                    intrinsicWidth = aVar.a.getIntrinsicWidth();
                }
                int i8 = intrinsicWidth + i + i2 + i5 + i6;
                if (i8 > i4) {
                    i4 = i8;
                }
                if (z) {
                    i5 += this.c[i7];
                    i6 += this.e[i7];
                }
            }
        }
        return i4;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        int i;
        int i2;
        b bVar = this.b;
        if (bVar.r == 0) {
            rect.left = 0;
            rect.top = 0;
            rect.right = 0;
            rect.bottom = 0;
            a[] aVarArr = bVar.b;
            int i3 = bVar.a;
            for (int i4 = 0; i4 < i3; i4++) {
                i(i4, aVarArr[i4]);
                rect.left += this.c[i4];
                rect.top += this.d[i4];
                rect.right += this.e[i4];
                rect.bottom += this.f[i4];
            }
        } else {
            rect.left = 0;
            rect.top = 0;
            rect.right = 0;
            rect.bottom = 0;
            a[] aVarArr2 = bVar.b;
            int i5 = bVar.a;
            for (int i6 = 0; i6 < i5; i6++) {
                i(i6, aVarArr2[i6]);
                rect.left = Math.max(rect.left, this.c[i6]);
                rect.top = Math.max(rect.top, this.d[i6]);
                rect.right = Math.max(rect.right, this.e[i6]);
                rect.bottom = Math.max(rect.bottom, this.f[i6]);
            }
        }
        int i7 = bVar.d;
        if (i7 >= 0) {
            rect.top = i7;
        }
        int i8 = bVar.e;
        if (i8 >= 0) {
            rect.bottom = i8;
        }
        if (Build.VERSION.SDK_INT < 23 || getLayoutDirection() != 1) {
            i = bVar.h;
            i2 = bVar.i;
        } else {
            i = bVar.i;
            i2 = bVar.h;
        }
        if (i < 0) {
            i = bVar.f;
        }
        if (i >= 0) {
            rect.left = i;
        }
        if (i2 < 0) {
            i2 = bVar.g;
        }
        if (i2 >= 0) {
            rect.right = i2;
        }
        return (rect.left == 0 && rect.top == 0 && rect.right == 0 && rect.bottom == 0) ? false : true;
    }

    public final boolean i(int i, a aVar) {
        Drawable drawable = aVar.a;
        if (drawable == null) {
            return false;
        }
        Rect rect = this.g;
        drawable.getPadding(rect);
        int i2 = rect.left;
        int[] iArr = this.c;
        if (i2 == iArr[i] && rect.top == this.d[i] && rect.right == this.e[i] && rect.bottom == this.f[i]) {
            return false;
        }
        iArr[i] = i2;
        this.d[i] = rect.top;
        this.e[i] = rect.right;
        this.f[i] = rect.bottom;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0191, code lost:
    
        f();
        j();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0197, code lost:
    
        return;
     */
    @Override // defpackage.uw1, android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void inflate(android.content.res.Resources r18, org.xmlpull.v1.XmlPullParser r19, android.util.AttributeSet r20, android.content.res.Resources.Theme r21) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip1.inflate(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):void");
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.b.q;
    }

    public final void j() {
        b bVar = this.b;
        int i = bVar.a;
        a[] aVarArr = bVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            i(i2, aVarArr[i2]);
        }
    }

    public final void k(Rect rect) {
        int i;
        int i2;
        Rect rect2 = rect;
        Rect rect3 = this.h;
        int layoutDirection = Build.VERSION.SDK_INT >= 23 ? getLayoutDirection() : 0;
        b bVar = this.b;
        int i3 = 1;
        boolean z = bVar.r == 0;
        a[] aVarArr = bVar.b;
        int i4 = bVar.a;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i5 < i4) {
            a aVar = aVarArr[i5];
            Drawable drawable = aVar.a;
            if (drawable != null) {
                Rect rect4 = this.i;
                rect4.set(drawable.getBounds());
                if (layoutDirection == i3) {
                    i = aVar.h;
                    if (i == Integer.MIN_VALUE) {
                        i = aVar.c;
                    }
                    i2 = aVar.g;
                    if (i2 == Integer.MIN_VALUE) {
                        i2 = aVar.e;
                    }
                } else {
                    i = aVar.g;
                    if (i == Integer.MIN_VALUE) {
                        i = aVar.c;
                    }
                    i2 = aVar.h;
                    if (i2 == Integer.MIN_VALUE) {
                        i2 = aVar.e;
                    }
                }
                rect4.set(rect2.left + i + i6, rect2.top + aVar.d + i7, (rect2.right - i2) - i8, (rect2.bottom - aVar.f) - i9);
                int i10 = aVar.k;
                int i11 = aVar.i;
                int i12 = aVar.j;
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (!Gravity.isHorizontal(i10)) {
                    i10 = i11 < 0 ? i10 | 7 : i10 | GravityCompat.START;
                }
                if (!Gravity.isVertical(i10)) {
                    i10 = i12 < 0 ? i10 | 112 : i10 | 48;
                }
                if (i11 < 0 && intrinsicWidth < 0) {
                    i10 |= 7;
                }
                if (i12 < 0 && intrinsicHeight < 0) {
                    i10 |= 112;
                }
                int intrinsicWidth2 = aVar.i;
                if (intrinsicWidth2 < 0) {
                    intrinsicWidth2 = drawable.getIntrinsicWidth();
                }
                int intrinsicHeight2 = aVar.j;
                if (intrinsicHeight2 < 0) {
                    intrinsicHeight2 = drawable.getIntrinsicHeight();
                }
                GravityCompat.apply(i10, intrinsicWidth2, intrinsicHeight2, rect4, rect3, layoutDirection);
                drawable.setBounds(rect3);
                if (z) {
                    i6 += this.c[i5];
                    i8 += this.e[i5];
                    i7 += this.d[i5];
                    i9 += this.f[i5];
                }
            }
            i5++;
            rect2 = rect;
            i3 = 1;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.j && super.mutate() == this) {
            b bVarE = e(this.b, null);
            this.b = bVarE;
            a[] aVarArr = bVarE.b;
            int i = bVarE.a;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = aVarArr[i2].a;
                if (drawable != null) {
                    drawable.mutate();
                }
            }
            this.j = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        b bVar = this.b;
        a[] aVarArr = bVar.b;
        int i2 = bVar.a;
        boolean layoutDirection = false;
        for (int i3 = 0; i3 < i2; i3++) {
            Drawable drawable = aVarArr[i3].a;
            if (drawable != null && Build.VERSION.SDK_INT >= 23) {
                layoutDirection |= drawable.setLayoutDirection(i);
            }
        }
        k(getBounds());
        return layoutDirection;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        b bVar = this.b;
        a[] aVarArr = bVar.b;
        int i2 = bVar.a;
        boolean z = false;
        for (int i3 = 0; i3 < i2; i3++) {
            Drawable drawable = aVarArr[i3].a;
            if (drawable != null && drawable.setLevel(i)) {
                i(i3, aVarArr[i3]);
                z = true;
            }
        }
        if (z) {
            k(getBounds());
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        b bVar = this.b;
        a[] aVarArr = bVar.b;
        int i = bVar.a;
        boolean z = false;
        for (int i2 = 0; i2 < i; i2++) {
            Drawable drawable = aVarArr[i2].a;
            if (drawable != null && drawable.isStateful() && drawable.setState(iArr)) {
                i(i2, aVarArr[i2]);
                z = true;
            }
        }
        if (z) {
            k(getBounds());
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // defpackage.uw1, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        b bVar = this.b;
        a[] aVarArr = bVar.b;
        int i2 = bVar.a;
        for (int i3 = 0; i3 < i2; i3++) {
            Drawable drawable = aVarArr[i3].a;
            if (drawable != null) {
                drawable.setAlpha(i);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(19)
    public final void setAutoMirrored(boolean z) {
        b bVar = this.b;
        bVar.q = z;
        a[] aVarArr = bVar.b;
        int i = bVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            Drawable drawable = aVarArr[i2].a;
            if (drawable != null) {
                drawable.setAutoMirrored(z);
            }
        }
    }

    @Override // defpackage.uw1, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        b bVar = this.b;
        a[] aVarArr = bVar.b;
        int i = bVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            Drawable drawable = aVarArr[i2].a;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z) {
        b bVar = this.b;
        a[] aVarArr = bVar.b;
        int i = bVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            Drawable drawable = aVarArr[i2].a;
            if (drawable != null) {
                drawable.setDither(z);
            }
        }
    }

    @Override // defpackage.uw1, android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void setTintList(ColorStateList colorStateList) {
        b bVar = this.b;
        a[] aVarArr = bVar.b;
        int i = bVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            Drawable drawable = aVarArr[i2].a;
            if (drawable != null) {
                drawable.setTintList(colorStateList);
            }
        }
    }

    @Override // defpackage.uw1, android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.b;
        a[] aVarArr = bVar.b;
        int i = bVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            Drawable drawable = aVarArr[i2].a;
            if (drawable != null) {
                drawable.setTintMode(mode);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        b bVar = this.b;
        a[] aVarArr = bVar.b;
        int i = bVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            Drawable drawable = aVarArr[i2].a;
            if (drawable != null) {
                drawable.setVisible(z, z2);
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    public static class a {
        public Drawable a;
        public int[] b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l;

        public a() {
            this.g = Integer.MIN_VALUE;
            this.h = Integer.MIN_VALUE;
            this.i = -1;
            this.j = -1;
            this.k = 0;
            this.l = -1;
        }

        public a(a aVar, ip1 ip1Var, Resources resources) {
            Drawable drawableNewDrawable;
            this.g = Integer.MIN_VALUE;
            this.h = Integer.MIN_VALUE;
            this.i = -1;
            this.j = -1;
            this.k = 0;
            this.l = -1;
            Drawable drawable = aVar.a;
            if (drawable != null) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (resources != null) {
                    drawableNewDrawable = constantState.newDrawable(resources);
                } else {
                    drawableNewDrawable = constantState.newDrawable();
                }
                drawableNewDrawable.setCallback(ip1Var);
                if (Build.VERSION.SDK_INT >= 23) {
                    drawableNewDrawable.setLayoutDirection(drawable.getLayoutDirection());
                }
                drawableNewDrawable.setBounds(drawable.getBounds());
                drawableNewDrawable.setLevel(drawable.getLevel());
            } else {
                drawableNewDrawable = null;
            }
            this.a = drawableNewDrawable;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = aVar.h;
            this.i = aVar.i;
            this.j = aVar.j;
            this.k = aVar.k;
            this.l = aVar.l;
        }
    }
}
