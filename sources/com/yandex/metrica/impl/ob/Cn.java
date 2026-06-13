package com.yandex.metrica.impl.ob;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class Cn {

    @NonNull
    private final Bn a;

    @Nullable
    private volatile InterfaceExecutorC0786vn b;

    @Nullable
    private volatile Executor c;

    @Nullable
    private volatile InterfaceExecutorC0786vn d;

    @Nullable
    private volatile InterfaceExecutorC0786vn e;

    @Nullable
    private volatile C0761un f;

    @Nullable
    private volatile InterfaceExecutorC0786vn g;

    @Nullable
    private volatile InterfaceExecutorC0786vn h;

    @Nullable
    private volatile InterfaceExecutorC0786vn i;

    @Nullable
    private volatile InterfaceExecutorC0786vn j;

    @Nullable
    private volatile InterfaceExecutorC0786vn k;

    @Nullable
    private volatile Executor l;

    public Cn() {
        this(new Bn());
    }

    @NonNull
    public InterfaceExecutorC0786vn a() {
        if (this.g == null) {
            synchronized (this) {
                if (this.g == null) {
                    this.a.getClass();
                    this.g = new C0761un("YMM-CSE");
                }
            }
        }
        return this.g;
    }

    @NonNull
    public InterfaceExecutorC0786vn b() {
        if (this.j == null) {
            synchronized (this) {
                if (this.j == null) {
                    this.a.getClass();
                    this.j = new C0761un("YMM-DE");
                }
            }
        }
        return this.j;
    }

    @NonNull
    public C0761un c() {
        if (this.f == null) {
            synchronized (this) {
                if (this.f == null) {
                    this.a.getClass();
                    this.f = new C0761un("YMM-UH-1");
                }
            }
        }
        return this.f;
    }

    @NonNull
    public InterfaceExecutorC0786vn d() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.a.getClass();
                    this.b = new C0761un("YMM-MC");
                }
            }
        }
        return this.b;
    }

    @NonNull
    public InterfaceExecutorC0786vn e() {
        if (this.h == null) {
            synchronized (this) {
                if (this.h == null) {
                    this.a.getClass();
                    this.h = new C0761un("YMM-CTH");
                }
            }
        }
        return this.h;
    }

    @NonNull
    public InterfaceExecutorC0786vn f() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    this.a.getClass();
                    this.d = new C0761un("YMM-MSTE");
                }
            }
        }
        return this.d;
    }

    @NonNull
    public InterfaceExecutorC0786vn g() {
        if (this.k == null) {
            synchronized (this) {
                if (this.k == null) {
                    this.a.getClass();
                    this.k = new C0761un("YMM-RTM");
                }
            }
        }
        return this.k;
    }

    @NonNull
    public InterfaceExecutorC0786vn h() {
        if (this.i == null) {
            synchronized (this) {
                if (this.i == null) {
                    this.a.getClass();
                    this.i = new C0761un("YMM-SDCT");
                }
            }
        }
        return this.i;
    }

    @NonNull
    public Executor i() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.a.getClass();
                    this.c = new Dn();
                }
            }
        }
        return this.c;
    }

    @NonNull
    public InterfaceExecutorC0786vn j() {
        if (this.e == null) {
            synchronized (this) {
                if (this.e == null) {
                    this.a.getClass();
                    this.e = new C0761un("YMM-TP");
                }
            }
        }
        return this.e;
    }

    @NonNull
    public Executor k() {
        if (this.l == null) {
            synchronized (this) {
                if (this.l == null) {
                    Bn bn = this.a;
                    bn.getClass();
                    this.l = new An(bn, new Handler(Looper.getMainLooper()));
                }
            }
        }
        return this.l;
    }

    @VisibleForTesting
    public Cn(@NonNull Bn bn) {
        this.a = bn;
    }

    @NonNull
    public C0866yn a(@NonNull Runnable runnable) {
        this.a.getClass();
        return ThreadFactoryC0891zn.a("YMM-HMSR", runnable);
    }

    @NonNull
    public C0866yn b(@NonNull Runnable runnable) {
        this.a.getClass();
        return ThreadFactoryC0891zn.a("YMM-IB", runnable);
    }
}
