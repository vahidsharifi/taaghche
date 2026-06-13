package defpackage;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class iq implements Serializable {
    public static final int BG_STYLE_GRADIENT = 1;
    public static final int BG_STYLE_NONE = 0;
    public static final int BOX_TYPE_BANNER = 2;
    public static final int BOX_TYPE_BOOK = 1;
    public static final int BOX_TYPE_CONTENT = 3;
    public static final int BOX_TYPE_GENERIC_LIST = 4;
    public static final int BOX_TYPE_GENRE = 5;
    public static final int BOX_TYPE_SHORTCUT = 6;
    private static final String BUNDLE_KEY = "ir.mservices.mybook.BOOK_BOXES_WRAPPER";
    private static final long serialVersionUID = 8269258456182650725L;
    private p1 actionConfig;
    public wh backgroundConfig;
    public int backgroundStyle;
    public ig3[] backgroundText;
    public zh[] backgrounds;
    private hi bannerData;
    private qm bookData;
    public b60 comment;
    public String content;
    private i90 contentConfig;
    private pk0 destination;
    public ig3[] essay;
    private l51 genericData;
    public int listType;
    public tw1 logo;
    public eo2 quote;
    private za3 shortcuts;
    public String subtitle;
    public String title;
    public int type;
    public int uiDataValue = 0;
    public int bannerId = -1;

    public iq() {
    }

    public static iq deserialize(Bundle bundle) {
        return (iq) bundle.get(BUNDLE_KEY);
    }

    public void applyBoxTheme(View view, mc mcVar) {
        r03 r03Var = new r03();
        wh whVar = this.backgroundConfig;
        r03Var.b = whVar.whiteColor;
        r03Var.a = whVar.nightColor;
        r03Var.c = whVar.sepiaColor;
        switch (whVar.style) {
            case 0:
                view.setBackgroundColor(mcVar.S1(view.getContext()));
                break;
            case 1:
                view.setBackground(mcVar.L(view.getContext()));
                break;
            case 2:
                view.getContext();
                view.setBackgroundColor(mcVar.W0(r03Var));
                break;
            case 3:
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                view.getContext();
                view.setBackground(new GradientDrawable(orientation, new int[]{mcVar.S1(view.getContext()), mcVar.W0(r03Var)}));
                break;
            case 4:
                GradientDrawable.Orientation orientation2 = GradientDrawable.Orientation.TOP_BOTTOM;
                view.getContext();
                view.getContext();
                view.setBackground(new GradientDrawable(orientation2, new int[]{mcVar.W0(r03Var), mcVar.U1(r03Var)}));
                break;
            case 5:
                GradientDrawable.Orientation orientation3 = GradientDrawable.Orientation.BOTTOM_TOP;
                view.getContext();
                view.setBackground(new GradientDrawable(orientation3, new int[]{mcVar.S1(view.getContext()), mcVar.W0(r03Var)}));
                break;
            case 6:
                GradientDrawable.Orientation orientation4 = GradientDrawable.Orientation.BOTTOM_TOP;
                view.getContext();
                view.getContext();
                view.setBackground(new GradientDrawable(orientation4, new int[]{mcVar.W0(r03Var), mcVar.U1(r03Var)}));
                break;
        }
    }

    public void cacheUiProperties(boolean z) {
        qm qmVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        if (this.type == 2 && this.bannerData != null) {
            if (je0.u(this.title)) {
                this.bannerData.hasHeaderBeforeThis = false;
            } else {
                this.bannerData.hasHeaderBeforeThis = true;
            }
            hi hiVar = this.bannerData;
            hiVar.showFooter = false;
            hiVar.showSubfooter = false;
            for (ei eiVar : hiVar.getBanners()) {
                if (je0.u(eiVar.footer)) {
                    z6 = false;
                } else {
                    this.bannerData.showFooter = true;
                    z6 = true;
                }
                if (je0.u(eiVar.subfooter)) {
                    z7 = false;
                } else {
                    this.bannerData.showSubfooter = true;
                    z7 = true;
                }
                if (z6 && z7) {
                    break;
                }
            }
        }
        if (this.type == 2 || (qmVar = this.bookData) == null) {
            return;
        }
        qmVar.hasTextbook = false;
        qmVar.hasTextbookInSecondRow = false;
        qmVar.hasOffInFirstRow = false;
        qmVar.hasOffInSecondRow = false;
        for (jp jpVar : qmVar.getBooks()) {
            if (jpVar.isAudioBook()) {
                z4 = false;
            } else {
                this.bookData.hasTextbook = true;
                z4 = true;
            }
            if (jpVar.getCurrentBeforeOffPrice(z) != 0.0f) {
                this.bookData.hasOffInFirstRow = true;
                z5 = true;
            } else {
                z5 = false;
            }
            if (z4 && z5) {
                break;
            }
        }
        for (jp jpVar2 : this.bookData.getSecondRowbooks()) {
            if (jpVar2.isAudioBook()) {
                z2 = false;
            } else {
                this.bookData.hasTextbookInSecondRow = true;
                z2 = true;
            }
            if (jpVar2.getCurrentBeforeOffPrice(z) != 0.0f) {
                this.bookData.hasOffInSecondRow = true;
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2 && z3) {
                return;
            }
        }
    }

    public p1 getActionConfig() {
        if (this.actionConfig == null) {
            this.actionConfig = new p1();
        }
        return this.actionConfig;
    }

    public String getAnalyticLabel() {
        return "";
    }

    public hi getBannerData() {
        if (this.bannerData == null) {
            this.bannerData = new hi();
        }
        return this.bannerData;
    }

    public qm getBookData() {
        if (this.bookData == null) {
            this.bookData = new qm();
        }
        return this.bookData;
    }

    public i90 getContentConfig() {
        if (this.contentConfig == null) {
            this.contentConfig = new i90();
        }
        return this.contentConfig;
    }

    public pk0 getDestination() {
        if (this.destination == null) {
            pk0 pk0Var = new pk0();
            this.destination = pk0Var;
            pk0Var.type = 0;
        }
        return this.destination;
    }

    public String getEcommerceId() {
        return "";
    }

    public l51 getGenericData() {
        if (this.genericData == null) {
            this.genericData = new l51();
        }
        return this.genericData;
    }

    public int getHeaderColor(View view, iq iqVar, mc mcVar) {
        wh whVar = iqVar.backgroundConfig;
        r03 r03Var = new r03();
        r03Var.b = whVar.whiteColor;
        r03Var.a = whVar.nightColor;
        r03Var.c = whVar.sepiaColor;
        int iS1 = mcVar.S1(view.getContext());
        switch (whVar.style) {
            case 0:
                return mcVar.S1(view.getContext());
            case 1:
                return mcVar.S1(view.getContext());
            case 2:
                view.getContext();
                return mcVar.W0(r03Var);
            case 3:
                return mcVar.S1(view.getContext());
            case 4:
                view.getContext();
                return mcVar.W0(r03Var);
            case 5:
                view.getContext();
                return mcVar.W0(r03Var);
            case 6:
                view.getContext();
                return mcVar.U1(r03Var);
            default:
                return iS1;
        }
    }

    public za3 getShortcuts() {
        return this.shortcuts;
    }

    public boolean hasImageBackground() {
        zh[] zhVarArr = this.backgrounds;
        if (zhVarArr != null) {
            for (zh zhVar : zhVarArr) {
                if (zhVar.type == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public Bundle serialize(Bundle bundle) {
        bundle.putSerializable(BUNDLE_KEY, this);
        return bundle;
    }

    public void setDestination(pk0 pk0Var) {
        this.destination = pk0Var;
    }

    public void setShortcuts(za3 za3Var) {
        this.shortcuts = za3Var;
    }

    public iq(int i) {
        this.type = i;
    }
}
