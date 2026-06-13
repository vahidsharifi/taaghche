package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import ir.mservices.presentation.views.CircleImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class y00 implements CircleImageView.d {
    public final /* synthetic */ zc a;
    public final /* synthetic */ w00 b;

    public y00(w00 w00Var, zc zcVar) {
        this.b = w00Var;
        this.a = zcVar;
    }

    @Override // ir.mservices.presentation.views.CircleImageView.d
    public final void a(Object obj) {
        try {
            try {
                new MarkerOptions().position((LatLng) obj);
                throw null;
            } catch (Exception e) {
                e.printStackTrace();
                this.b.Q.remove(String.valueOf(this.a.id));
            }
        } catch (Throwable th) {
            this.b.Q.remove(String.valueOf(this.a.id));
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.ArrayList, java.util.List<com.google.android.gms.maps.model.Marker>] */
    @Override // ir.mservices.presentation.views.CircleImageView.d
    public final void b(Object obj, Drawable drawable) {
        Marker markerAddMarker;
        try {
            try {
                MarkerOptions markerOptionsPosition = new MarkerOptions().position((LatLng) obj);
                Bitmap bitmapP2 = w00.P2(this.b, ((RoundedBitmapDrawable) drawable).getBitmap(), false);
                if (bitmapP2 != null) {
                    markerOptionsPosition.icon(BitmapDescriptorFactory.fromBitmap(bitmapP2));
                    markerOptionsPosition.anchor(0.5f, 0.907f);
                    markerAddMarker = this.b.E.addMarker(markerOptionsPosition);
                    this.b.K.add(markerAddMarker);
                } else {
                    markerAddMarker = null;
                }
                markerAddMarker.setTitle(this.a.title);
                markerAddMarker.setSnippet(this.a.description);
                markerAddMarker.setPosition((LatLng) obj);
                markerAddMarker.setTag(this.a);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.b.Q.remove(String.valueOf(this.a.id));
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.ArrayList, java.util.List<com.google.android.gms.maps.model.Marker>] */
    @Override // ir.mservices.presentation.views.CircleImageView.d
    public final void c(Object obj, Bitmap bitmap) {
        Marker markerAddMarker;
        try {
            try {
                MarkerOptions markerOptionsPosition = new MarkerOptions().position((LatLng) obj);
                Bitmap bitmapP2 = w00.P2(this.b, bitmap, false);
                if (bitmapP2 != null) {
                    markerOptionsPosition.icon(BitmapDescriptorFactory.fromBitmap(bitmapP2));
                    markerOptionsPosition.anchor(0.5f, 0.907f);
                    markerAddMarker = this.b.E.addMarker(markerOptionsPosition);
                    this.b.K.add(markerAddMarker);
                } else {
                    markerAddMarker = null;
                }
                markerAddMarker.setTitle(this.a.title);
                markerAddMarker.setSnippet(this.a.description);
                markerAddMarker.setPosition((LatLng) obj);
                markerAddMarker.setTag(this.a);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.b.Q.remove(String.valueOf(this.a.id));
        }
    }
}
