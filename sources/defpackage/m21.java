package defpackage;

import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m21 implements r80 {
    public static final /* synthetic */ m21 a = new m21();

    public static int[] a() {
        return t6.c(18);
    }

    public static /* synthetic */ String b(int i) {
        if (i == 1 || i == 2) {
            return "sans-serif-black";
        }
        if (i == 3 || i == 4 || i == 5) {
            return C.SANS_SERIF_NAME;
        }
        if (i == 6 || i == 7) {
            return "sans-serif-light";
        }
        if (i == 8 || i == 9) {
            return "sans-serif-medium";
        }
        if (i == 10) {
            return C.SANS_SERIF_NAME;
        }
        if (i == 11 || i == 12) {
            return "sans-serif-thin";
        }
        if (i == 13 || i == 14 || i == 15) {
            return "sans-serif-condensed";
        }
        if (i == 16 || i == 17) {
            return "sans-serif-condensed-light";
        }
        if (i == 18) {
            return "sans-serif-condensed";
        }
        throw null;
    }

    public static /* synthetic */ String c(int i) {
        if (i == 1) {
            return "carbon/Roboto-Black.ttf";
        }
        if (i == 2) {
            return "carbon/Roboto-BlackItalic.ttf";
        }
        if (i == 3) {
            return "carbon/Roboto-Bold.ttf";
        }
        if (i == 4) {
            return "carbon/Roboto-BoldItalic.ttf";
        }
        if (i == 5) {
            return "carbon/Roboto-Italic.ttf";
        }
        if (i == 6) {
            return "carbon/Roboto-Light.ttf";
        }
        if (i == 7) {
            return "carbon/Roboto-LightItalic.ttf";
        }
        if (i == 8) {
            return "carbon/Roboto-Medium.ttf";
        }
        if (i == 9) {
            return "carbon/Roboto-MediumItalic.ttf";
        }
        if (i == 10) {
            return "carbon/Roboto-Regular.ttf";
        }
        if (i == 11) {
            return "carbon/Roboto-Thin.ttf";
        }
        if (i == 12) {
            return "carbon/Roboto-ThinItalic.ttf";
        }
        if (i == 13) {
            return "carbon/RobotoCondensed-Bold.ttf";
        }
        if (i == 14) {
            return "carbon/RobotoCondensed-BoldItalic.ttf";
        }
        if (i == 15) {
            return "carbon/RobotoCondensed-Italic.ttf";
        }
        if (i == 16) {
            return "carbon/RobotoCondensed-Light.ttf";
        }
        if (i == 17) {
            return "carbon/RobotoCondensed-LightItalic.ttf";
        }
        if (i == 18) {
            return "carbon/RobotoCondensed-Regular.ttf";
        }
        throw null;
    }

    public static /* synthetic */ int d(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 3) {
            return 1;
        }
        if (i == 4) {
            return 3;
        }
        if (i == 5) {
            return 2;
        }
        if (i == 6) {
            return 0;
        }
        if (i == 7) {
            return 2;
        }
        if (i == 8) {
            return 0;
        }
        if (i == 9) {
            return 2;
        }
        if (i == 10 || i == 11) {
            return 0;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 13) {
            return 1;
        }
        if (i == 14) {
            return 3;
        }
        if (i == 15) {
            return 2;
        }
        if (i == 16) {
            return 0;
        }
        if (i == 17) {
            return 2;
        }
        if (i == 18) {
            return 0;
        }
        throw null;
    }

    public static void e(v0 v0Var, int i, String str) {
        v0Var.L2(v0Var.getResources().getString(i), str);
    }

    @Override // defpackage.r80
    public void accept(Object obj) {
        Throwable th = (Throwable) obj;
        pa.d(th);
        pa.i(th);
    }
}
