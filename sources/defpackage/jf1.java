package defpackage;

import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jf1 {
    static {
        kk2<String> kk2Var = HttpDataSource.REJECT_PAYWALL_TYPES;
    }

    public static /* synthetic */ boolean a(String str) {
        if (str == null) {
            return false;
        }
        String strM = je0.M(str);
        if (TextUtils.isEmpty(strM)) {
            return false;
        }
        return ((strM.contains("text") && !strM.contains(MimeTypes.TEXT_VTT)) || strM.contains("html") || strM.contains("xml")) ? false : true;
    }
}
