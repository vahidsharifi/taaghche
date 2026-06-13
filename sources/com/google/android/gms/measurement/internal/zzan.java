package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import androidx.annotation.WorkerThread;
import androidx.core.content.ContextCompat;
import defpackage.fj4;
import defpackage.th;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzan extends fj4 {
    public long c;
    public String d;
    public AccountManager e;
    public Boolean f;
    public long g;

    public zzan(zzfs zzfsVar) {
        super(zzfsVar);
    }

    @Override // defpackage.fj4
    public final boolean b() {
        Calendar calendar = Calendar.getInstance();
        this.c = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        this.d = th.g(new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length()), lowerCase, "-", lowerCase2);
        return false;
    }

    @WorkerThread
    public final long e() {
        zzg();
        return this.g;
    }

    @WorkerThread
    public final boolean f() {
        Account[] result;
        zzg();
        long jCurrentTimeMillis = this.a.zzav().currentTimeMillis();
        if (jCurrentTimeMillis - this.g > 86400000) {
            this.f = null;
        }
        Boolean bool = this.f;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (ContextCompat.checkSelfPermission(this.a.zzau(), "android.permission.GET_ACCOUNTS") != 0) {
            this.a.zzay().zzm().zza("Permission error checking for dasher/unicorn accounts");
            this.g = jCurrentTimeMillis;
            this.f = Boolean.FALSE;
            return false;
        }
        if (this.e == null) {
            this.e = AccountManager.get(this.a.zzau());
        }
        try {
            result = this.e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
        } catch (AuthenticatorException | OperationCanceledException | IOException e) {
            this.a.zzay().zzh().zzb("Exception checking account types", e);
        }
        if (result != null && result.length > 0) {
            this.f = Boolean.TRUE;
            this.g = jCurrentTimeMillis;
            return true;
        }
        Account[] result2 = this.e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
        if (result2 != null && result2.length > 0) {
            this.f = Boolean.TRUE;
            this.g = jCurrentTimeMillis;
            return true;
        }
        this.g = jCurrentTimeMillis;
        this.f = Boolean.FALSE;
        return false;
    }

    public final long zzb() {
        c();
        return this.c;
    }

    public final String zzc() {
        c();
        return this.d;
    }
}
