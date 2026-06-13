package defpackage;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class pk0 implements Serializable {
    private static final String BUNDLE_KEY = "DESTENATION_BUNDLE_KEY";
    public static final int DESTINATIN_COMMENT = 6;
    public static final int DESTINATIN_GET_EVERY_THING = 2;
    public static final int DESTINATIN_GET_FILTERED_COMMENT = 5;
    public static final int DESTINATIN_HTML_MESSAGE = 4;
    public static final int DESTINATIN_NO_WHERE = 0;
    public static final int DESTINATIN_OPEN_FIRST_BOOK = 1;
    public static final int DESTINATIN_URL = 3;
    public static final int DESTINATION_APP_NAVIGATION = 11;
    public static final int DESTINATION_CHAT_HISTORY = 17;
    public static final int DESTINATION_INVITATION = 19;
    public static final int DESTINATION_MAP = 9;
    public static final int DESTINATION_OPEN_BOOK_ID = 12;
    public static final int DESTINATION_PURCHASE = 10;
    public static final int DESTINATION_QUOTE = 7;
    public static final int DESTINATION_ROOYESH = 15;
    public static final int DESTINATION_TRANSLATE_URL = 8;
    public jp book;
    public int bookId;
    public ry0 filters;
    public String message;
    public int navigationPage;
    public int order;
    public String pageTitle;
    public lm2 purchaseItem;
    public int type;
    private vr3 urlConfig;

    public static pk0 deserialize(Bundle bundle) {
        return (pk0) bundle.get(BUNDLE_KEY);
    }

    public vr3 getUrlConfig() {
        vr3 vr3Var = this.urlConfig;
        return vr3Var != null ? vr3Var : new vr3(0, "", "");
    }

    public Bundle serialize() {
        Bundle bundle = new Bundle();
        bundle.putSerializable(BUNDLE_KEY, this);
        return bundle;
    }

    public void setUrlConfig(vr3 vr3Var) {
        this.urlConfig = vr3Var;
    }
}
