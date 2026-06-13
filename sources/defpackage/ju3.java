package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.facebook.c;
import com.facebook.h;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class ju3 implements SensorEventListener {
    public a a;

    public interface a {
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (this.a != null) {
            float[] fArr = sensorEvent.values;
            boolean z = false;
            double d = fArr[0] / 9.80665f;
            double d2 = fArr[1] / 9.80665f;
            double d3 = fArr[2] / 9.80665f;
            Double.isNaN(d);
            Double.isNaN(d);
            Double.isNaN(d2);
            Double.isNaN(d2);
            double d4 = d2 * d2;
            Double.isNaN(d3);
            Double.isNaN(d3);
            if (Math.sqrt((d3 * d3) + d4 + (d * d)) > 2.299999952316284d) {
                t40 t40Var = (t40) this.a;
                ux0 ux0Var = t40Var.a;
                if (ux0Var != null && ux0Var.g) {
                    z = true;
                }
                HashSet<uv1> hashSet = c.a;
                h.b();
                boolean zA = h.f.a();
                if (z && zA) {
                    String str = t40Var.b;
                    if (v40.g.booleanValue()) {
                        return;
                    }
                    v40.g = Boolean.TRUE;
                    c.b().execute(new u40(str));
                }
            }
        }
    }
}
