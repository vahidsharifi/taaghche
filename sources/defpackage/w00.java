package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.motion.widget.Key;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.work.WorkRequest;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polygon;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.zc;
import ir.mservices.mybook.R;
import ir.mservices.mybook.checkInBox.CheckInBoxHolder;
import ir.mservices.mybook.checkInBox.a;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.FragmentCheckInBinding;
import ir.mservices.presentation.actionbar.CheckInActionbar;
import ir.mservices.presentation.views.CircleImageView;
import ir.mservices.presentation.views.OverlayCircleView;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public class w00 extends la1 implements OnMapReadyCallback, a.InterfaceC0145a {
    public static final /* synthetic */ int a0 = 0;
    public FusedLocationProviderClient A;
    public LocationRequest B;
    public b C;
    public GoogleMap E;
    public boolean F;
    public c71 G;
    public Location H;
    public g1 I;
    public Marker J;
    public c R;
    public FragmentCheckInBinding S;
    public final d70 U;
    public final xy0 W;
    public final e70 X;
    public rt0 p;
    public ad z;
    public final m70 q = new m70();
    public final n70 r = new n70();
    public boolean s = false;
    public boolean y = true;
    public boolean D = false;
    public List<Marker> K = new ArrayList();
    public HashMap<String, LatLng> L = new HashMap<>();
    public HashMap<String, Polygon> M = new HashMap<>();
    public HashMap<String, Circle> N = new HashMap<>();
    public List<zc> O = new ArrayList();
    public final String[] P = new String[2];
    public final HashMap<String, CircleImageView.d> Q = new HashMap<>();
    public final Handler T = new Handler(Looper.getMainLooper());
    public final ud2 V = new ud2(this, 7);
    public boolean Y = true;
    public boolean Z = false;

    public class a implements Callback<v10> {
        public a() {
        }

        @Override // retrofit.Callback
        public final void failure(RetrofitError retrofitError) {
            w00 w00Var = w00.this;
            int i = w00.a0;
            if (!w00Var.isAdded() || w00Var.h == null || ma0.m(retrofitError.getMessage())) {
                return;
            }
            Toast.makeText(w00Var.h, retrofitError.getMessage(), 0).show();
        }

        @Override // retrofit.Callback
        public final void success(v10 v10Var, Response response) {
            v10 v10Var2 = v10Var;
            if (w00.this.isAdded()) {
                w00 w00Var = w00.this;
                int i = w00.a0;
                w00Var.getClass();
                int i2 = v10Var2.state;
                if (i2 == 0) {
                    w00Var.X2(true);
                    return;
                }
                int i3 = 5;
                if (i2 != 1) {
                    if (i2 != 5) {
                        return;
                    }
                    w00Var.L2("سرویس کنج\u200cکاو موقتا غیرفعال است", "باشه");
                    return;
                }
                if (ma0.m(v10Var2.remainingSeconds)) {
                    return;
                }
                w00Var.O.clear();
                w00Var.s = true;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(w00Var.S.checkInTimer, Key.ALPHA, 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(1000L);
                objectAnimatorOfFloat.addUpdateListener(new z5(w00Var, i3));
                objectAnimatorOfFloat.addListener(new t00(w00Var, v10Var2));
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(w00Var.S.checkInBoxHolder, Key.ALPHA, 1.0f, 0.0f);
                objectAnimatorOfFloat2.setDuration(300L);
                int i4 = 4;
                objectAnimatorOfFloat2.addUpdateListener(new ps(w00Var, i4));
                objectAnimatorOfFloat2.addListener(new u00(w00Var));
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(w00Var.S.myLocation, Key.SCALE_X, 1.0f, 0.0f);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(w00Var.S.myLocation, Key.SCALE_Y, 1.0f, 0.0f);
                objectAnimatorOfFloat3.addUpdateListener(new a6(w00Var, i3));
                objectAnimatorOfFloat4.addUpdateListener(new rs(w00Var, i4));
                objectAnimatorOfFloat3.addListener(new v00(w00Var));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
                animatorSet.start();
                w00Var.X2(true);
            }
        }
    }

    public class b extends LocationCallback {
        public b() {
        }

        @Override // com.google.android.gms.location.LocationCallback
        public final void onLocationResult(LocationResult locationResult) {
            if (locationResult == null) {
                return;
            }
            try {
                w00.this.H = locationResult.getLastLocation();
                if (w00.this.R2()) {
                    return;
                }
                w00.this.Q2();
                w00 w00Var = w00.this;
                if (!w00Var.s && w00Var.y && w00Var.O.size() == 0) {
                    w00 w00Var2 = w00.this;
                    if (w00Var2.H != null) {
                        w00Var2.y = false;
                        w00Var2.s = true;
                        w00Var2.S2();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public class c implements CheckInActionbar.a {
        public c() {
        }

        @Override // ir.mservices.presentation.actionbar.CheckInActionbar.a
        public final void a() {
            w00 w00Var = w00.this;
            ad adVar = w00Var.z;
            if (adVar != null) {
                ((MainActivity) w00Var.h).P0(adVar);
            }
        }

        @Override // ir.mservices.presentation.actionbar.CheckInActionbar.a
        public final void b() {
            w00 w00Var = w00.this;
            int i = w00.a0;
            ((MainActivity) w00Var.h).O0(true);
        }

        @Override // ir.mservices.presentation.actionbar.CheckInActionbar.a
        public final void c() {
            w00 w00Var = w00.this;
            int i = w00.a0;
            w00Var.h.onBackPressed();
        }
    }

    public class d implements Callback<ad> {
        public d() {
        }

        @Override // retrofit.Callback
        public final void failure(RetrofitError retrofitError) {
            w00.this.isAdded();
        }

        @Override // retrofit.Callback
        public final void success(ad adVar, Response response) {
            int i;
            ad adVar2 = adVar;
            if (w00.this.isAdded()) {
                w00 w00Var = w00.this;
                w00Var.z = adVar2;
                List<zc> list = adVar2.areas;
                w00Var.O = list;
                if (list == null || list.size() <= 0) {
                    return;
                }
                Iterator<zc> it = w00.this.O.iterator();
                while (true) {
                    i = 1;
                    if (!it.hasNext()) {
                        break;
                    }
                    zc next = it.next();
                    List<zc.a> list2 = next.points;
                    if (list2 != null && list2.size() > 0) {
                        if (list2.size() == 1) {
                            w00 w00Var2 = w00.this;
                            if (w00Var2.E != null) {
                                zc.a aVar = next.points.get(0);
                                CircleOptions circleOptionsRadius = new CircleOptions().center(new LatLng(aVar.lat(), aVar.lng())).radius(next.radius);
                                HashMap<String, Circle> map = w00Var2.N;
                                String strValueOf = String.valueOf(next.id);
                                GoogleMap googleMap = w00Var2.E;
                                int i2 = next.borderWidth;
                                map.put(strValueOf, googleMap.addCircle(circleOptionsRadius.strokeWidth(i2 > 0 ? i2 : 3.0f).strokeColor(Color.parseColor(next.borderColor)).fillColor(Color.parseColor(next.fillColor))));
                            }
                        } else {
                            w00 w00Var3 = w00.this;
                            if (w00Var3.E != null) {
                                List<zc.a> list3 = next.points;
                                PolygonOptions polygonOptions = new PolygonOptions();
                                for (zc.a aVar2 : list3) {
                                    polygonOptions.add(new LatLng(aVar2.lat(), aVar2.lng()));
                                }
                                HashMap<String, Polygon> map2 = w00Var3.M;
                                String strValueOf2 = String.valueOf(next.id);
                                GoogleMap googleMap2 = w00Var3.E;
                                int i3 = next.borderWidth;
                                map2.put(strValueOf2, googleMap2.addPolygon(polygonOptions.strokeWidth(i3 > 0 ? i3 : 3.0f).strokeColor(Color.parseColor(next.borderColor)).fillColor(Color.parseColor(next.fillColor))));
                            }
                        }
                        w00 w00Var4 = w00.this;
                        int iIndexOf = w00Var4.O.indexOf(next);
                        if (w00Var4.E != null) {
                            LatLng center = null;
                            try {
                                Circle circle = w00Var4.N.get(String.valueOf(next.id));
                                if (circle != null) {
                                    center = circle.getCenter();
                                } else if (w00Var4.M.get(String.valueOf(next.id)) != null) {
                                    List<zc.a> list4 = next.points;
                                    LatLngBounds.Builder builder = new LatLngBounds.Builder();
                                    for (zc.a aVar3 : list4) {
                                        builder.include(new LatLng(aVar3.lat(), aVar3.lng()));
                                    }
                                    center = builder.build().getCenter();
                                }
                                w00Var4.L.put(String.valueOf(next.id), center);
                                w00Var4.O.get(iIndexOf).center = new zc.a(String.valueOf(center.latitude), String.valueOf(center.longitude));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            y00 y00Var = new y00(w00Var4, next);
                            w00Var4.Q.put(String.valueOf(next.id), y00Var);
                            OverlayCircleView overlayCircleView = new OverlayCircleView(w00Var4.h);
                            overlayCircleView.setTag(center);
                            overlayCircleView.getCurrentImage().setImageWidth(qk2.c(52.0f, w00Var4.h));
                            overlayCircleView.getCurrentImage().b(ma0.f(next.markerImageUrl, qk2.c(52.0f, w00Var4.h), qk2.c(52.0f, w00Var4.h)), "", Color.parseColor(next.fillColor), next.title, true, true, true, y00Var);
                        }
                    }
                }
                w00 w00Var5 = w00.this;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(w00Var5.S.checkInTimer, Key.ALPHA, 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.addUpdateListener(new d6(w00Var5, 4));
                objectAnimatorOfFloat.addListener(new b10(w00Var5));
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(w00Var5.S.checkInBoxHolder, Key.ALPHA, 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(700L);
                int i4 = 3;
                objectAnimatorOfFloat2.addUpdateListener(new tt3(w00Var5, i4));
                objectAnimatorOfFloat2.addListener(new r00(w00Var5));
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(w00Var5.S.myLocation, Key.SCALE_X, 0.0f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(w00Var5.S.myLocation, Key.SCALE_Y, 0.0f, 1.0f);
                objectAnimatorOfFloat3.addUpdateListener(new l6(w00Var5, i4));
                objectAnimatorOfFloat4.addUpdateListener(new xu3(w00Var5, i));
                objectAnimatorOfFloat3.addListener(new s00(w00Var5));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                if (w00Var5.S.myLocation.getVisibility() == 4) {
                    animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                }
                animatorSet.start();
            }
        }
    }

    public class e implements CircleImageView.d {
        public e() {
        }

        @Override // ir.mservices.presentation.views.CircleImageView.d
        public final void a(Object obj) {
            try {
                try {
                    new MarkerOptions().position(new LatLng(w00.this.H.getLatitude(), w00.this.H.getLongitude()));
                    throw null;
                } catch (Exception e) {
                    e.printStackTrace();
                    w00 w00Var = w00.this;
                    w00Var.Q.remove(String.valueOf(w00Var.I.id));
                    w00.this.U2();
                }
            } catch (Throwable th) {
                w00 w00Var2 = w00.this;
                w00Var2.Q.remove(String.valueOf(w00Var2.I.id));
                w00.this.U2();
                throw th;
            }
        }

        @Override // ir.mservices.presentation.views.CircleImageView.d
        public final void b(Object obj, Drawable drawable) {
            try {
                try {
                    MarkerOptions markerOptionsPosition = new MarkerOptions().position(new LatLng(w00.this.H.getLatitude(), w00.this.H.getLongitude()));
                    Bitmap bitmapP2 = w00.P2(w00.this, ((RoundedBitmapDrawable) drawable).getBitmap(), true);
                    if (bitmapP2 != null) {
                        markerOptionsPosition.icon(BitmapDescriptorFactory.fromBitmap(bitmapP2));
                        markerOptionsPosition.anchor(0.5f, 0.907f);
                        w00 w00Var = w00.this;
                        w00Var.J = w00Var.E.addMarker(markerOptionsPosition);
                    }
                    w00 w00Var2 = w00.this;
                    w00Var2.J.setTitle(w00Var2.I.nickname);
                    w00.this.J.setSnippet(null);
                    w00.this.J.setPosition(new LatLng(w00.this.H.getLatitude(), w00.this.H.getLongitude()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                w00 w00Var3 = w00.this;
                w00Var3.Q.remove(String.valueOf(w00Var3.I.id));
                w00.this.U2();
            }
        }

        @Override // ir.mservices.presentation.views.CircleImageView.d
        public final void c(Object obj, Bitmap bitmap) {
            try {
                try {
                    MarkerOptions markerOptionsPosition = new MarkerOptions().position(new LatLng(w00.this.H.getLatitude(), w00.this.H.getLongitude()));
                    Bitmap bitmapP2 = w00.P2(w00.this, bitmap, true);
                    if (bitmapP2 != null) {
                        markerOptionsPosition.icon(BitmapDescriptorFactory.fromBitmap(bitmapP2));
                        markerOptionsPosition.anchor(0.5f, 0.907f);
                        w00 w00Var = w00.this;
                        w00Var.J = w00Var.E.addMarker(markerOptionsPosition);
                    }
                    w00 w00Var2 = w00.this;
                    w00Var2.J.setTitle(w00Var2.I.nickname);
                    w00.this.J.setSnippet(null);
                    w00.this.J.setPosition(new LatLng(w00.this.H.getLatitude(), w00.this.H.getLongitude()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                w00 w00Var3 = w00.this;
                w00Var3.Q.remove(w00Var3.I.getUsername());
                w00.this.U2();
            }
        }
    }

    public class f implements GoogleMap.CancelableCallback {
        @Override // com.google.android.gms.maps.GoogleMap.CancelableCallback
        public final void onCancel() {
        }

        @Override // com.google.android.gms.maps.GoogleMap.CancelableCallback
        public final void onFinish() {
        }
    }

    public w00() {
        int i = 3;
        this.U = new d70(this, i);
        this.W = new xy0(this, i);
        this.X = new e70(this, i);
    }

    public static Bitmap P2(w00 w00Var, Bitmap bitmap, boolean z) {
        w00Var.getClass();
        Bitmap bitmap2 = null;
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(qk2.c(62.0f, w00Var.h), qk2.c(76.0f, w00Var.h), Bitmap.Config.ARGB_8888);
            try {
                bitmapCreateBitmap.eraseColor(0);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Drawable drawable = w00Var.h.getResources().getDrawable(z ? R.drawable.livepin : R.drawable.livepin2);
                drawable.setBounds(0, 0, qk2.c(62.0f, w00Var.h), qk2.c(76.0f, w00Var.h));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                if (bitmap != null) {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, qk2.c(52.0f, w00Var.h), qk2.c(52.0f, w00Var.h), false);
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmapCreateScaledBitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float fC = qk2.c(52.0f, w00Var.h) / bitmapCreateScaledBitmap.getWidth();
                    matrix.postTranslate(qk2.c(5.0f, w00Var.h), qk2.c(5.0f, w00Var.h));
                    matrix.postScale(fC, fC);
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(qk2.c(5.0f, w00Var.h), qk2.c(5.0f, w00Var.h), qk2.c(57.0f, w00Var.h), qk2.c(57.0f, w00Var.h));
                    canvas.drawRoundRect(rectF, qk2.c(26.0f, w00Var.h), qk2.c(26.0f, w00Var.h), paint);
                }
                canvas.restore();
                try {
                    canvas.setBitmap(null);
                    return bitmapCreateBitmap;
                } catch (Exception unused) {
                    return bitmapCreateBitmap;
                }
            } catch (Throwable th) {
                th = th;
                bitmap2 = bitmapCreateBitmap;
                th.printStackTrace();
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // defpackage.t42
    public final boolean D2() {
        return false;
    }

    @Override // defpackage.t42
    public final boolean F2() {
        return false;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
    }

    public final void Q2() {
        if (this.E == null || this.H == null || !wv2.l()) {
            wv2.l();
            return;
        }
        Marker marker = this.J;
        if (marker != null) {
            marker.setPosition(new LatLng(this.H.getLatitude(), this.H.getLongitude()));
            return;
        }
        if (this.Q.get(this.I.getUsername()) != null) {
            return;
        }
        e eVar = new e();
        this.Q.put(String.valueOf(this.I.getUsername()), eVar);
        OverlayCircleView overlayCircleView = new OverlayCircleView(this.h);
        overlayCircleView.getCurrentImage().setImageWidth(qk2.c(52.0f, this.h));
        CircleImageView currentImage = overlayCircleView.getCurrentImage();
        String strK = ap.k(this.I.profileImageUri);
        g1 g1Var = this.I;
        currentImage.b(strK, "", g1Var.id, g1Var.nickname, false, true, true, eVar);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    public final boolean R2() {
        boolean zBooleanValue;
        Location location = this.H;
        if (location == null) {
            return false;
        }
        boolean z = yz1.a(location) || Boolean.valueOf(Settings.Secure.getString(this.h.getContentResolver(), "mock_location").equals("0") ^ true).booleanValue();
        g60 g60Var = this.c;
        synchronized (g60Var) {
            Boolean bool = (Boolean) g60Var.c.get(li3.PREFS_CHECK_MOCK_PARAMS);
            if (bool == null) {
                bool = Boolean.TRUE;
            }
            zBooleanValue = bool.booleanValue();
        }
        boolean z2 = zBooleanValue && z && this.Y;
        if (z2) {
            this.Y = false;
            this.h.S(getString(R.string.check_mock), getString(R.string.exit), getString(R.string.call_support), false, new br1(this, 2), new ng3(this, 4));
        }
        return z2;
    }

    public final void S2() {
        if (R2()) {
            return;
        }
        if (!wv2.m()) {
            L2(getResources().getString(R.string.network_error), null);
            return;
        }
        CheckInBoxHolder checkInBoxHolder = this.S.checkInBoxHolder;
        if (checkInBoxHolder != null) {
            checkInBoxHolder.d.setVisibility(0);
            checkInBoxHolder.c.setVisibility(8);
            this.S.checkInBoxHolder.setVisibility(0);
        }
        this.a.b.w(new n10(new zc.a(String.valueOf(this.H.getLatitude()), String.valueOf(this.H.getLongitude()))), new d());
    }

    public final void T2(double d2, double d3) {
        GoogleMap googleMap;
        if (d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d3 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || (googleMap = this.E) == null) {
            return;
        }
        googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(d2, d3), 15.0f));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<com.google.android.gms.maps.model.Marker>] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList, java.util.List<com.google.android.gms.maps.model.Marker>] */
    public final void U2() {
        try {
            LatLngBounds.Builder builder = new LatLngBounds.Builder();
            ?? r1 = this.K;
            int i = 0;
            if (r1 != 0 && r1.size() > 0) {
                builder.include(((Marker) this.K.get(0)).getPosition());
                i = 1;
            }
            Marker marker = this.J;
            if (marker != null) {
                i++;
                builder.include(marker.getPosition());
            }
            LatLngBounds latLngBoundsBuild = builder.build();
            if (i > 1) {
                this.E.animateCamera(CameraUpdateFactory.newLatLngBounds(latLngBoundsBuild, getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, qk2.c(160.0f, this.h)), new f());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void V(zc zcVar) {
    }

    public final void V2() {
        if (wv2.m()) {
            this.a.b.a(new a());
        } else {
            L2(getResources().getString(R.string.network_error), null);
        }
    }

    @SuppressLint({"MissingPermission"})
    public final void W2() {
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this.h) != 0) {
            return;
        }
        if (this.D) {
            this.A.requestLocationUpdates(this.B, this.C, null);
        } else {
            this.A.getLastLocation().addOnSuccessListener(new u21(this)).addOnFailureListener(ia0.d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X2(boolean r7) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w00.X2(boolean):void");
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void Y0(int i) {
        if (R2()) {
            return;
        }
        this.a.b.R(new a10(this, i));
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    @SuppressLint({"DefaultLocale"})
    public final void k2(LatLng latLng) {
        if (latLng == null) {
            return;
        }
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=" + Uri.encode(String.format("%s@%f,%f", "", Double.valueOf(latLng.latitude), Double.valueOf(latLng.longitude)), "UTF-8"))));
        } catch (Exception unused) {
            MservicesActivity mservicesActivity = this.h;
            double d2 = latLng.latitude;
            double d3 = latLng.longitude;
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(new Uri.Builder().scheme("https").authority("www.google.com").appendPath("maps").appendPath("dir").appendPath("").appendQueryParameter("api", "1").appendQueryParameter("destination", d2 + "," + d3).build());
                mservicesActivity.startActivity(intent);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void m2(LatLng latLng) {
        T2(latLng.latitude, latLng.longitude);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        CheckInBoxHolder checkInBoxHolder = this.S.checkInBoxHolder;
        if (checkInBoxHolder != null) {
            checkInBoxHolder.onConfigurationChanged(configuration);
        }
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.B = LocationRequest.create().setPriority(100).setInterval(30000L).setFastestInterval(WorkRequest.MIN_BACKOFF_MILLIS);
        this.A = LocationServices.getFusedLocationProviderClient((Activity) this.h);
        this.G = new c71(this.h);
        this.C = new b();
        this.I = this.c.d();
        String[] strArr = this.P;
        strArr[0] = "android.permission.ACCESS_FINE_LOCATION";
        strArr[1] = "android.permission.ACCESS_COARSE_LOCATION";
        this.R = new c();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    @SuppressLint({"ClickableViewAccessibility"})
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FragmentCheckInBinding fragmentCheckInBindingInflate = FragmentCheckInBinding.inflate(layoutInflater);
        this.S = fragmentCheckInBindingInflate;
        fragmentCheckInBindingInflate.actionBar.setOnItemListener(this.R);
        this.S.myLocation.setOnClickListener(new ty(this, 5));
        SupportMapFragment supportMapFragment = (SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.map);
        if (supportMapFragment != null) {
            supportMapFragment.getMapAsync(this);
        }
        return this.S.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.google.android.gms.maps.OnMapReadyCallback
    @SuppressLint({"MissingPermission"})
    public final void onMapReady(GoogleMap googleMap) {
        this.E = googleMap;
        try {
            googleMap.getUiSettings().setRotateGesturesEnabled(false);
            this.E.getUiSettings().setZoomControlsEnabled(false);
            this.E.getUiSettings().setMapToolbarEnabled(false);
            this.E.getUiSettings().setCompassEnabled(false);
            this.E.getUiSettings().setMyLocationButtonEnabled(false);
            this.E.setMyLocationEnabled(false);
            this.E.setOnMarkerClickListener(d7.j);
            this.E.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(35.42d, 51.24d), 4.0f));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        FusedLocationProviderClient fusedLocationProviderClient = this.A;
        if (fusedLocationProviderClient != null) {
            fusedLocationProviderClient.removeLocationUpdates(this.C);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.r.b(this.p.b(cg2.class).a(new ky1(this, 1)));
        int i = 0;
        this.r.b(this.p.b(t83.class).a(new q00(this, i)));
        this.r.b(this.p.b(o10.class).a(new p00(this, i)));
        ir.mservices.mybook.checkInBox.a.a().c(this);
        V2();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        this.Z = true;
        this.q.d();
        this.r.a();
        CheckInBoxHolder checkInBoxHolder = this.S.checkInBoxHolder;
        if (checkInBoxHolder != null) {
            checkInBoxHolder.getClass();
            ir.mservices.mybook.checkInBox.a.a().d(checkInBoxHolder);
        }
        ir.mservices.mybook.checkInBox.a.a().d(this);
        super.onStop();
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void x(LatLng latLng, int i) {
        if (latLng == null) {
            return;
        }
        T2(latLng.latitude, latLng.longitude);
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return "کنج کاو";
    }
}
