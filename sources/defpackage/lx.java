package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lx {
    public static /* synthetic */ boolean a(int i) {
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        throw null;
    }

    public static /* synthetic */ String b(int i) {
        return i == 1 ? "SIMPLE" : i == 2 ? "MULTIPART" : i == 3 ? "FORM_URL_ENCODED" : "null";
    }

    public static /* synthetic */ int c(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("CLICK")) {
            return 1;
        }
        if (str.equals("SELECTED")) {
            return 2;
        }
        if (str.equals("TEXT_CHANGED")) {
            return 3;
        }
        throw new IllegalArgumentException("No enum constant com.facebook.appevents.codeless.internal.EventBinding.ActionType.".concat(str));
    }

    public static /* synthetic */ int d(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("pad")) {
            return 1;
        }
        if (str.equals("reflect")) {
            return 2;
        }
        if (str.equals("repeat")) {
            return 3;
        }
        throw new IllegalArgumentException("No enum constant com.caverock.androidsvg.SVG.GradientSpread.".concat(str));
    }
}
