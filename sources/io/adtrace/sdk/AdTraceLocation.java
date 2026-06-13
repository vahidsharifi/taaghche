package io.adtrace.sdk;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.location.LocationManager;
import android.os.IBinder;
import androidx.core.content.ContextCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public class AdTraceLocation extends Service {
    private static String TAG = AdTraceLocation.class.getName();
    public boolean isNetworkEnabled = false;
    public double latitude;
    public Location location;
    public LocationManager locationManager;
    public double longitude;
    private final Context mContext;
    private String provider_info;

    public AdTraceLocation(Context context) {
        this.mContext = context;
        getLocation();
    }

    public double getLatitude() {
        Location location = this.location;
        if (location != null) {
            this.latitude = location.getLatitude();
        }
        return this.latitude;
    }

    @SuppressLint({"MissingPermission"})
    public void getLocation() {
        LocationManager locationManager;
        try {
            if (ContextCompat.checkSelfPermission(this.mContext, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                return;
            }
            LocationManager locationManager2 = (LocationManager) this.mContext.getSystemService(FirebaseAnalytics.Param.LOCATION);
            this.locationManager = locationManager2;
            boolean zIsProviderEnabled = locationManager2.isProviderEnabled("network");
            this.isNetworkEnabled = zIsProviderEnabled;
            if (zIsProviderEnabled) {
                this.provider_info = "network";
                if ("network".isEmpty() || (locationManager = this.locationManager) == null) {
                    return;
                }
                this.location = locationManager.getLastKnownLocation(this.provider_info);
                updateCoordinates();
            }
        } catch (Exception unused) {
        }
    }

    public double getLongitude() {
        Location location = this.location;
        if (location != null) {
            this.longitude = location.getLongitude();
        }
        return this.longitude;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    public void updateCoordinates() {
        if (this.location == null || getLongitude() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || getLatitude() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return;
        }
        this.latitude = this.location.getLatitude();
        this.longitude = this.location.getLongitude();
    }
}
