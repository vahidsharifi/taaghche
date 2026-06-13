package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.impl.NetworkRequestMetricBuilder;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Timer;
import defpackage.bu;
import defpackage.dw2;
import defpackage.g22;
import defpackage.iu;
import defpackage.nx2;
import defpackage.qx2;
import defpackage.tf1;
import defpackage.uq2;
import defpackage.yv2;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class FirebasePerfOkHttpClient {
    private FirebasePerfOkHttpClient() {
    }

    @Keep
    public static void enqueue(bu buVar, iu iuVar) {
        Timer timer = new Timer();
        uq2 uq2Var = (uq2) buVar;
        uq2Var.b(new InstrumentOkHttpEnqueueCallback(iuVar, TransportManager.getInstance(), timer, timer.getMicros()));
    }

    @Keep
    public static nx2 execute(bu buVar) throws IOException {
        NetworkRequestMetricBuilder networkRequestMetricBuilderBuilder = NetworkRequestMetricBuilder.builder(TransportManager.getInstance());
        Timer timer = new Timer();
        long micros = timer.getMicros();
        try {
            nx2 nx2VarC = ((uq2) buVar).c();
            sendNetworkMetric(nx2VarC, networkRequestMetricBuilderBuilder, micros, timer.getDurationMicros());
            return nx2VarC;
        } catch (IOException e) {
            yv2 yv2Var = ((uq2) buVar).e;
            if (yv2Var != null) {
                tf1 tf1Var = yv2Var.a;
                if (tf1Var != null) {
                    networkRequestMetricBuilderBuilder.setUrl(tf1Var.u().toString());
                }
                String str = yv2Var.b;
                if (str != null) {
                    networkRequestMetricBuilderBuilder.setHttpMethod(str);
                }
            }
            networkRequestMetricBuilderBuilder.setRequestStartTimeMicros(micros);
            networkRequestMetricBuilderBuilder.setTimeToResponseCompletedMicros(timer.getDurationMicros());
            NetworkRequestMetricBuilderUtil.logError(networkRequestMetricBuilderBuilder);
            throw e;
        }
    }

    public static void sendNetworkMetric(nx2 nx2Var, NetworkRequestMetricBuilder networkRequestMetricBuilder, long j, long j2) {
        yv2 yv2Var = nx2Var.a;
        if (yv2Var == null) {
            return;
        }
        networkRequestMetricBuilder.setUrl(yv2Var.a.u().toString());
        networkRequestMetricBuilder.setHttpMethod(yv2Var.b);
        dw2 dw2Var = yv2Var.d;
        if (dw2Var != null) {
            long jA = dw2Var.a();
            if (jA != -1) {
                networkRequestMetricBuilder.setRequestPayloadBytes(jA);
            }
        }
        qx2 qx2Var = nx2Var.g;
        if (qx2Var != null) {
            long jA2 = qx2Var.a();
            if (jA2 != -1) {
                networkRequestMetricBuilder.setResponsePayloadBytes(jA2);
            }
            g22 g22VarB = qx2Var.b();
            if (g22VarB != null) {
                networkRequestMetricBuilder.setResponseContentType(g22VarB.a);
            }
        }
        networkRequestMetricBuilder.setHttpResponseCode(nx2Var.c);
        networkRequestMetricBuilder.setRequestStartTimeMicros(j);
        networkRequestMetricBuilder.setTimeToResponseCompletedMicros(j2);
        networkRequestMetricBuilder.build();
    }
}
