package defpackage;

import android.content.Context;
import android.location.LocationManager;
import androidx.work.WorkRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes2.dex */
public final class c71 {
    public Context a;
    public Task<LocationSettingsResponse> b;
    public LocationManager c;

    public interface a {
    }

    public c71(Context context) {
        this.a = context;
        this.c = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        this.b = LocationServices.getSettingsClient(context).checkLocationSettings(new LocationSettingsRequest.Builder().addLocationRequest(LocationRequest.create().setPriority(100).setInterval(30000L).setFastestInterval(WorkRequest.MIN_BACKOFF_MILLIS)).setAlwaysShow(true).build());
    }
}
