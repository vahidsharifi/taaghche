package com.yandex.metrica.impl.ob;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0837y;
import com.yandex.metrica.impl.ob.C0867z;

/* JADX INFO: loaded from: classes2.dex */
public class I2 {

    @NonNull
    private final W0 a;

    @NonNull
    private final C0837y b;

    @NonNull
    private final C0735tm<C0689s1> c;

    @NonNull
    private final C0837y.b d;

    @NonNull
    private final C0837y.b e;

    @NonNull
    private final C0867z f;

    @NonNull
    private final C0812x g;

    public class a implements C0837y.b {

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.I2$a$a, reason: collision with other inner class name */
        public class C0117a implements Y1<C0689s1> {
            public final /* synthetic */ Activity a;

            public C0117a(Activity activity) {
                this.a = activity;
            }

            @Override // com.yandex.metrica.impl.ob.Y1
            public void b(@NonNull C0689s1 c0689s1) {
                I2.a(I2.this, this.a, c0689s1);
            }
        }

        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.C0837y.b
        @MainThread
        public void a(@NonNull Activity activity, @NonNull C0837y.a aVar) {
            I2.this.c.a((Y1) new C0117a(activity));
        }
    }

    public class b implements C0837y.b {

        public class a implements Y1<C0689s1> {
            public final /* synthetic */ Activity a;

            public a(Activity activity) {
                this.a = activity;
            }

            @Override // com.yandex.metrica.impl.ob.Y1
            public void b(@NonNull C0689s1 c0689s1) {
                I2.b(I2.this, this.a, c0689s1);
            }
        }

        public b() {
        }

        @Override // com.yandex.metrica.impl.ob.C0837y.b
        @MainThread
        public void a(@NonNull Activity activity, @NonNull C0837y.a aVar) {
            I2.this.c.a((Y1) new a(activity));
        }
    }

    public I2(@NonNull C0837y c0837y, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull C0812x c0812x) {
        this(Rh.a(), c0837y, c0812x, new C0735tm(interfaceExecutorC0786vn), new C0867z());
    }

    public void b(@Nullable Activity activity, @NonNull U0 u0) {
        if (activity != null) {
            this.g.a(activity);
        }
        if (this.f.a(activity, C0867z.a.RESUMED)) {
            u0.a(activity);
        }
    }

    @NonNull
    public C0837y.c a(boolean z) {
        this.b.a(this.d, C0837y.a.RESUMED);
        this.b.a(this.e, C0837y.a.PAUSED);
        C0837y.c cVarA = this.b.a();
        if (cVarA == C0837y.c.WATCHING) {
            this.a.reportEvent(z ? "session_auto_tracking_listener_registered_auto" : "session_auto_tracking_listener_registered_manual");
        }
        return cVarA;
    }

    @VisibleForTesting
    public I2(@NonNull W0 w0, @NonNull C0837y c0837y, @NonNull C0812x c0812x, @NonNull C0735tm<C0689s1> c0735tm, @NonNull C0867z c0867z) {
        this.b = c0837y;
        this.a = w0;
        this.g = c0812x;
        this.c = c0735tm;
        this.f = c0867z;
        this.d = new a();
        this.e = new b();
    }

    public static void b(I2 i2, Activity activity, U0 u0) {
        if (i2.f.a(activity, C0867z.a.PAUSED)) {
            ((C0689s1) u0).b(activity);
        }
    }

    public void a(@Nullable Activity activity, @NonNull U0 u0) {
        if (activity != null) {
            this.g.a(activity);
        }
        if (this.f.a(activity, C0867z.a.PAUSED)) {
            u0.b(activity);
        }
    }

    public void a(@NonNull C0689s1 c0689s1) {
        this.c.a(c0689s1);
    }

    public static void a(I2 i2, Activity activity, U0 u0) {
        if (i2.f.a(activity, C0867z.a.RESUMED)) {
            ((C0689s1) u0).a(activity);
        }
    }
}
