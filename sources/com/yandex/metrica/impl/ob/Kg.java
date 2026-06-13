package com.yandex.metrica.impl.ob;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import com.yandex.metrica.impl.ob.Ig;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
class Kg implements Callable<Ig> {
    public final /* synthetic */ Lg a;

    public Kg(Lg lg) {
        this.a = lg;
    }

    @Override // java.util.concurrent.Callable
    public Ig call() {
        Uri uri = Uri.parse("content://com.huawei.appmarket.commondata/item/5");
        ContentResolver contentResolver = this.a.a.getContentResolver();
        Lg lg = this.a;
        lg.b = contentResolver.query(uri, null, null, new String[]{lg.a.getPackageName()}, null);
        if (this.a.b != null && this.a.b.moveToFirst()) {
            String string = this.a.b.getString(0);
            if (!TextUtils.isEmpty(string)) {
                return new Ig(string, this.a.b.getLong(1), this.a.b.getLong(2), Ig.a.HMS);
            }
        }
        return null;
    }
}
