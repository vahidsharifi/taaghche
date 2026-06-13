package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.webkit.ProxyConfig;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0433hi {

    @NonNull
    private final Context a;

    @NonNull
    private final C0632pi b;

    @NonNull
    private final Xh c;

    @Nullable
    private RunnableC0557mi d;

    @Nullable
    private RunnableC0557mi e;

    @Nullable
    private Ti f;

    public C0433hi(@NonNull Context context) {
        this(context, new C0632pi(), new Xh(context));
    }

    public synchronized void a(@NonNull Ti ti) {
        this.f = ti;
        RunnableC0557mi runnableC0557mi = this.d;
        if (runnableC0557mi == null) {
            C0632pi c0632pi = this.b;
            Context context = this.a;
            c0632pi.getClass();
            this.d = new RunnableC0557mi(context, ti, new Uh(), new C0582ni(c0632pi), new Zh(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, ProxyConfig.MATCH_HTTP), new Zh("port_already_in_use", ProxyConfig.MATCH_HTTP), "Http");
        } else {
            runnableC0557mi.a(ti);
        }
        this.c.a(ti, this);
    }

    public synchronized void b() {
        RunnableC0557mi runnableC0557mi = this.d;
        if (runnableC0557mi != null) {
            runnableC0557mi.b();
        }
        RunnableC0557mi runnableC0557mi2 = this.e;
        if (runnableC0557mi2 != null) {
            runnableC0557mi2.b();
        }
    }

    @VisibleForTesting
    public C0433hi(@NonNull Context context, @NonNull C0632pi c0632pi, @NonNull Xh xh) {
        this.a = context;
        this.b = c0632pi;
        this.c = xh;
    }

    public synchronized void b(@NonNull Ti ti) {
        this.f = ti;
        this.c.a(ti, this);
        RunnableC0557mi runnableC0557mi = this.d;
        if (runnableC0557mi != null) {
            runnableC0557mi.b(ti);
        }
        RunnableC0557mi runnableC0557mi2 = this.e;
        if (runnableC0557mi2 != null) {
            runnableC0557mi2.b(ti);
        }
    }

    public synchronized void a() {
        RunnableC0557mi runnableC0557mi = this.d;
        if (runnableC0557mi != null) {
            runnableC0557mi.a();
        }
        RunnableC0557mi runnableC0557mi2 = this.e;
        if (runnableC0557mi2 != null) {
            runnableC0557mi2.a();
        }
    }

    public synchronized void a(@NonNull File file) {
        RunnableC0557mi runnableC0557mi = this.e;
        if (runnableC0557mi == null) {
            C0632pi c0632pi = this.b;
            Context context = this.a;
            Ti ti = this.f;
            c0632pi.getClass();
            this.e = new RunnableC0557mi(context, ti, new Yh(file), new C0607oi(c0632pi), new Zh(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "https"), new Zh("port_already_in_use", "https"), "Https");
        } else {
            runnableC0557mi.a(this.f);
        }
    }
}
