package com.google.android.gms.common.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzc<TListener> {

    @Nullable
    public TListener a;
    public boolean b = false;
    public final /* synthetic */ BaseGmsClient c;

    public zzc(BaseGmsClient baseGmsClient, TListener tlistener) {
        this.c = baseGmsClient;
        this.a = tlistener;
    }

    public abstract void a();

    public abstract void b();

    public final void zze() {
        TListener tlistener;
        synchronized (this) {
            tlistener = this.a;
            if (this.b) {
                new StringBuilder(toString().length() + 47);
            }
        }
        if (tlistener != null) {
            try {
                a();
            } catch (RuntimeException e) {
                throw e;
            }
        }
        synchronized (this) {
            this.b = true;
        }
        zzg();
    }

    public final void zzf() {
        synchronized (this) {
            this.a = null;
        }
    }

    public final void zzg() {
        zzf();
        synchronized (this.c.r) {
            this.c.r.remove(this);
        }
    }
}
