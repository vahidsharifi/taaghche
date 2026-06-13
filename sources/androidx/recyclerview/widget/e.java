package androidx.recyclerview.widget;

import defpackage.p12;
import defpackage.ui1;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean h;
    public boolean i;
    public boolean a = true;
    public int f = 0;
    public int g = 0;

    public final String toString() {
        StringBuilder sbA = p12.a("LayoutState{mAvailable=");
        sbA.append(this.b);
        sbA.append(", mCurrentPosition=");
        sbA.append(this.c);
        sbA.append(", mItemDirection=");
        sbA.append(this.d);
        sbA.append(", mLayoutDirection=");
        sbA.append(this.e);
        sbA.append(", mStartLine=");
        sbA.append(this.f);
        sbA.append(", mEndLine=");
        return ui1.a(sbA, this.g, '}');
    }
}
