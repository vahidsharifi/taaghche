package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes3.dex */
public final class dr0 {
    public SharedPreferences a;
    public int b;
    public int c;
    public String d;
    public String e;
    public int f;
    public boolean g;
    public int h;
    public int i;
    public boolean j;

    public dr0(Context context, boolean z) {
        this.a = null;
        this.f = 0;
        this.g = false;
        this.h = 0;
        this.i = 0;
        this.j = true;
        SharedPreferences sharedPreferences = context.getSharedPreferences("EPUB_PREF", 0);
        this.a = sharedPreferences;
        this.j = z;
        if (z) {
            this.b = sharedPreferences.getInt("FONT_SIZE", -1);
            this.c = this.a.getInt("LINE_SPACE", -1);
            this.d = this.a.getString("FONT_FAMILY", "NazanintarEpub");
        } else {
            this.b = sharedPreferences.getInt("EN_FONT_SIZE", -1);
            this.c = this.a.getInt("EN_LINE_SPACE", -1);
            this.d = this.a.getString("EN_FONT_FAMILY", "NazanintarEpub");
        }
        this.e = this.a.getString("THEME", "Sepia");
        this.f = this.a.getInt("HIGHLIGHT_COLOR_INDEX_KEY", 0);
        this.g = this.a.getBoolean("JUSTIFY_KEY", true);
        this.h = this.a.getInt("HEADER_FORMAT_KEY", 0);
        this.i = this.a.getInt("FOOTER_FORMAT_KEY", 0);
    }
}
