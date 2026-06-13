package defpackage;

import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class hi {
    public static final int BANNER_SIZE_BIG = 2;
    public static final int BANNER_SIZE_FULL = 3;
    public static final int BANNER_SIZE_MINI = 4;
    public static final int BANNER_SIZE_SMALL = 1;
    private ei[] banners;
    public boolean hasHeaderBeforeThis;
    public Parcelable scrollValue;
    public boolean showFooter;
    public boolean showSubfooter;
    private int size = 1;

    public ei[] getBanners() {
        if (this.banners == null) {
            this.banners = new ei[0];
        }
        return this.banners;
    }

    public boolean isBig() {
        return this.size == 2;
    }

    public boolean isFull() {
        return this.size == 3;
    }

    public boolean isMini() {
        return this.size == 4;
    }
}
