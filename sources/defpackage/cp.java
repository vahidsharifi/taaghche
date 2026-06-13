package defpackage;

import android.app.Activity;
import android.content.Context;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class cp implements bp {
    public final Activity a;
    public int b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;

    public cp(Activity activity) {
        kb.f(activity, "activity");
        this.a = activity;
        this.b = Math.min(qk2.j(activity), qk2.h(activity));
        int iMax = Math.max(qk2.j(activity), qk2.h(activity));
        this.d = Math.min((int) (((float) qk2.e(activity).widthPixels) / qk2.e(activity).density), qk2.d((float) qk2.h(activity), activity)) >= 600;
        this.c = qk2.c(500.0f, activity);
        int iC = qk2.c(this.d ? 140.0f : 120.0f, activity);
        int iC2 = qk2.c(this.d ? 85.0f : 75.0f, activity);
        int dimensionPixelSize = (this.b - (activity.getResources().getDimensionPixelSize(R.dimen.new_large_padding) * 2)) / (activity.getResources().getDimensionPixelSize(R.dimen.new_medium_padding) + iC);
        dimensionPixelSize = dimensionPixelSize < 2 ? 2 : dimensionPixelSize;
        int dimensionPixelSize2 = ((this.b - (activity.getResources().getDimensionPixelSize(R.dimen.new_large_padding) * 2)) / dimensionPixelSize) - activity.getResources().getDimensionPixelSize(R.dimen.new_medium_padding);
        this.g = dimensionPixelSize2;
        this.h = (int) (dimensionPixelSize2 * 1.48f);
        this.e = dimensionPixelSize;
        int dimensionPixelSize3 = ((this.b - (activity.getResources().getDimensionPixelSize(R.dimen.new_large_padding) * 2)) - (activity.getResources().getDimensionPixelSize(R.dimen.new_large_padding) * (this.e - 1))) / this.e;
        this.i = dimensionPixelSize3;
        this.j = (int) (dimensionPixelSize3 * 1.48f);
        this.f = (iMax - activity.getResources().getDimensionPixelSize(R.dimen.new_large_padding)) / (activity.getResources().getDimensionPixelSize(R.dimen.new_large_padding) + this.i);
        float dimensionPixelSize4 = ((this.d ? (this.b - (activity.getResources().getDimensionPixelSize(R.dimen.new_large_padding) * 2)) / 2 : this.b - (activity.getResources().getDimensionPixelSize(R.dimen.new_large_padding) * 2)) - ((activity.getResources().getDimension(R.dimen.new_medium_padding) / 1.48f) + (activity.getResources().getDimension(R.dimen.new_small_padding) * 4))) / 3.0f;
        float f = 2;
        float dimension = (activity.getResources().getDimension(R.dimen.new_medium_padding) / 1.48f) + (f * dimensionPixelSize4);
        this.k = (int) dimensionPixelSize4;
        this.l = (int) (((dimensionPixelSize4 % 1) * f) + dimension);
        int dimension2 = (int) (((this.b - (activity.getResources().getDimension(R.dimen.new_large_padding) * f)) / (((int) ((this.b - (activity.getResources().getDimension(R.dimen.new_large_padding) * f)) / (activity.getResources().getDimension(R.dimen.new_medium_padding) + iC2))) < 3 ? 3 : r0)) - activity.getResources().getDimension(R.dimen.new_medium_padding));
        this.n = dimension2;
        this.o = (int) (dimension2 * 1.48f);
        this.m = ((this.d ? this.c : this.b) - (activity.getResources().getDimensionPixelSize(R.dimen.new_large_padding) * 2)) - (g() * 4);
    }

    @Override // defpackage.bp
    public final int a() {
        return this.o;
    }

    @Override // defpackage.bp
    public final int b() {
        return this.j;
    }

    @Override // defpackage.bp
    public final int c() {
        return this.n;
    }

    @Override // defpackage.bp
    public final int d() {
        return this.i;
    }

    public final int e(boolean z, boolean z2) {
        float f;
        float f2;
        if (z2) {
            f = f(z) * 2;
            f2 = 3.0f;
        } else {
            f = f(z) * 9;
            f2 = 16.0f;
        }
        return (int) (f / f2);
    }

    public final int f(boolean z) {
        int i;
        int dimension;
        if (z) {
            i = this.b;
            dimension = (int) (this.a.getResources().getDimension(R.dimen.new_large_padding) * 2);
        } else {
            if (this.d) {
                return (this.a.getResources().getDimensionPixelSize(R.dimen.new_medium_padding) * 2) + (this.k * 2) + this.l;
            }
            i = this.b;
            float f = 2;
            dimension = (int) ((this.a.getResources().getDimension(R.dimen.new_small_padding) * f) + (this.a.getResources().getDimension(R.dimen.new_large_padding) * f));
        }
        return i - dimension;
    }

    public final int g() {
        return this.d ? qk2.c(70.0f, this.a) : qk2.c(55.0f, this.a);
    }

    public final int h(boolean z, Context context) {
        int i;
        int dimensionPixelSize;
        kb.f(context, "context");
        if (z && this.d) {
            return ((this.b - (this.a.getResources().getDimensionPixelSize(R.dimen.new_large_padding) * 2)) - (this.a.getResources().getDimensionPixelSize(R.dimen.new_medium_padding) * 2)) / 2;
        }
        if (z) {
            return f(false);
        }
        if (this.d) {
            i = this.c;
            dimensionPixelSize = this.a.getResources().getDimensionPixelSize(R.dimen.new_large_padding);
        } else {
            i = this.b;
            dimensionPixelSize = this.a.getResources().getDimensionPixelSize(R.dimen.new_large_padding);
        }
        return i - (dimensionPixelSize * 2);
    }

    public final int i() {
        return this.d ? qk2.c(140.0f, this.a) : qk2.c(107.0f, this.a);
    }

    public final boolean j() {
        return this.a.getResources().getConfiguration().orientation == 2;
    }
}
