package ir.mservices.mybook.reader.epub.ui.shareText;

import android.app.Application;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import defpackage.fm1;
import defpackage.kb;
import defpackage.p50;
import defpackage.sk;
import ir.mservices.mybook.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class SharedTextViewModel extends sk {
    public boolean c;
    public p50 d;
    public final ArrayList<p50> e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedTextViewModel(Application application) {
        super(application);
        kb.f(application, SettingsJsonConstants.APP_KEY);
        this.d = new p50(1, R.color.share_text_color_palette_yellow, R.color.black, true);
        this.e = fm1.e(new p50(1, R.color.share_text_color_palette_yellow, R.color.share_text_dark_red, true), new p50(2, R.color.share_text_color_palette_green, R.color.white, false), new p50(3, R.color.share_text_color_palette_red, R.color.white, false), new p50(4, R.color.share_text_color_palette_blue, R.color.white, false), new p50(5, R.color.share_text_color_palette_blue2, R.color.white, false), new p50(6, R.color.black, R.color.white, false));
    }
}
