package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public final class nv extends ContextWrapper {
    public LayoutInflater a;
    public uv b;

    public nv(Context context) {
        super(context);
        this.b = new uv(this, getAssets(), super.getResources().getDisplayMetrics(), super.getResources().getConfiguration());
    }

    public static Context a(Context context) {
        return ((context instanceof nv) || (context instanceof mv)) ? context : new nv(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        return this.b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return super.getSystemService(str);
        }
        if (this.a == null) {
            this.a = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.a;
    }
}
