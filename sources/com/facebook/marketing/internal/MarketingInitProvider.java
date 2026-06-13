package com.facebook.marketing.internal;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.c;
import defpackage.at3;
import defpackage.b2;
import defpackage.bv2;
import defpackage.cv2;
import defpackage.dv2;
import defpackage.q40;
import defpackage.uv1;
import defpackage.xb;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MarketingInitProvider extends ContentProvider {
    public static final /* synthetic */ int a = 0;

    public class a implements c.e {
        public a() {
        }
    }

    public final void a() {
        HashSet<uv1> hashSet = c.a;
        at3.d();
        ((Application) c.i).registerActivityLifecycleCallbacks(new q40());
        Map<String, bv2> map = dv2.a;
        c.b().execute(new cv2());
        at3.d();
        Application application = (Application) c.i;
        at3.d();
        xb xbVar = new xb(application, c.c);
        at3.d();
        if (c.f.booleanValue()) {
            Bundle bundle = new Bundle();
            bundle.putString("_codeless_action", "sdk_initialized");
            if (c.a()) {
                xbVar.e("fb_codeless_debug", null, bundle, true, b2.b());
            }
        }
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        try {
            if (c.f()) {
                a();
            } else {
                c.i(getContext(), new a());
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
