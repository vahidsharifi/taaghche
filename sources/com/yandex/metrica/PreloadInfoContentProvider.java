package com.yandex.metrica;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.B2;
import com.yandex.metrica.impl.ob.C0390g0;
import com.yandex.metrica.impl.ob.C0415h0;
import com.yandex.metrica.impl.ob.He;
import com.yandex.metrica.impl.ob.Ie;
import com.yandex.metrica.impl.ob.N3;
import com.yandex.metrica.impl.ob.O0;
import com.yandex.metrica.impl.ob.O3;
import defpackage.th3;

/* JADX INFO: loaded from: classes2.dex */
public class PreloadInfoContentProvider extends ContentProvider {
    public boolean a = false;
    public final UriMatcher b = new UriMatcher(-1);

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        B2.b("Deleting is not supported", new Object[0]);
        return -1;
    }

    public synchronized void disable() {
        this.a = true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        synchronized (this) {
            if (this.a) {
                return null;
            }
            if (contentValues != null) {
                int iMatch = this.b.match(uri);
                if (iMatch == 1) {
                    C0415h0 c0415h0 = new C0415h0(new He(), new Ie(), new O0(), "preload info");
                    Context context = getContext();
                    Context applicationContext = context == null ? null : context.getApplicationContext();
                    if (applicationContext != null) {
                        c0415h0.a(applicationContext, contentValues);
                    }
                } else if (iMatch != 2) {
                    B2.b("Bad content provider uri: %s", uri);
                } else {
                    C0415h0 c0415h02 = new C0415h0(new N3(), new O3(), new O0(), "clids");
                    Context context2 = getContext();
                    Context applicationContext2 = context2 == null ? null : context2.getApplicationContext();
                    if (applicationContext2 != null) {
                        c0415h02.a(applicationContext2, contentValues);
                    }
                }
            }
            C0390g0.a();
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        Context applicationContext = context == null ? null : context.getApplicationContext();
        String strA = th3.a(applicationContext != null ? applicationContext.getPackageName() : "", ".appmetrica.preloadinfo.retail");
        this.b.addURI(strA, "preloadinfo", 1);
        this.b.addURI(strA, "clids", 2);
        C0390g0.a(this);
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        B2.b("Query is not supported", new Object[0]);
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        B2.b("Updating is not supported", new Object[0]);
        return -1;
    }
}
