package defpackage;

import android.net.Uri;
import androidx.browser.trusted.TrustedWebActivityServiceConnection;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.source.DefaultMediaSourceFactory;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z70 implements CallbackToFutureAdapter.Resolver, dc2, ExtractorsFactory, SwipeRefreshLayout.OnRefreshListener {
    public final /* synthetic */ Object a;

    public /* synthetic */ z70(Object obj) {
        this.a = obj;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) throws Exception {
        a80 a80Var = (a80) this.a;
        int i = a80Var.c;
        if (i == 0) {
            a80Var.e.add((CallbackToFutureAdapter.Completer<TrustedWebActivityServiceConnection>) completer);
        } else {
            if (i != 1) {
                if (i == 2) {
                    throw new IllegalStateException("Service has been disconnected.");
                }
                if (i != 3) {
                    throw new IllegalStateException("Connection state is invalid");
                }
                throw a80Var.f;
            }
            TrustedWebActivityServiceConnection trustedWebActivityServiceConnection = a80Var.d;
            if (trustedWebActivityServiceConnection == null) {
                throw new IllegalStateException("ConnectionHolder state is incorrect.");
            }
            completer.set(trustedWebActivityServiceConnection);
        }
        StringBuilder sbA = p12.a("ConnectionHolder, state = ");
        sbA.append(a80Var.c);
        return sbA.toString();
    }

    @Override // defpackage.dc2
    public final void c() {
        vt3 vt3Var = (vt3) this.a;
        float alpha = vt3Var.a.getAlpha();
        vt3Var.setFloatValues(alpha, 0.0f);
        vt3Var.setDuration((long) (alpha * 200.0f));
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return DefaultMediaSourceFactory.lambda$createMediaSource$0((Format) this.a);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        ln3 ln3Var = (ln3) this.a;
        int i = ln3.y;
        kb.f(ln3Var, "this$0");
        ln3Var.r.refresh();
    }
}
