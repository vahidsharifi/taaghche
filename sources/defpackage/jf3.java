package defpackage;

import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class jf3 extends qd<InputStream> {
    public jf3(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // defpackage.ed0
    @NonNull
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // defpackage.qd
    public final void d(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // defpackage.qd
    public final InputStream f(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
