package defpackage;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.maps.zzaj;
import com.google.android.gms.maps.model.Tile;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.android.gms.maps.model.TileProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class ns4 implements TileProvider {
    public final zzaj a;

    public ns4(TileOverlayOptions tileOverlayOptions) {
        this.a = tileOverlayOptions.a;
    }

    @Override // com.google.android.gms.maps.model.TileProvider
    @Nullable
    public final Tile getTile(int i, int i2, int i3) {
        try {
            return this.a.zzb(i, i2, i3);
        } catch (RemoteException unused) {
            return null;
        }
    }
}
