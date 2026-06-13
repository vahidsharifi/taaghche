package com.webengage.sdk.android;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.location.Location;
import com.webengage.sdk.android.actions.database.ReportingStrategy;
import com.webengage.sdk.android.s;
import com.webengage.sdk.android.utils.Provider;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
class q0 implements f0<AbstractWebEngage> {
    private Object[] a;
    private int b;

    public q0(int i, Object... objArr) {
        this.a = objArr;
        this.b = i;
    }

    public void a(AbstractWebEngage abstractWebEngage) {
        try {
            switch (this.b) {
                case 0:
                    Object[] objArr = this.a;
                    if (objArr != null && objArr.length > 0 && objArr[0] != null) {
                        abstractWebEngage.setLocationTracking(((Boolean) objArr[0]).booleanValue());
                        break;
                    }
                    break;
                case 1:
                    Object[] objArr2 = this.a;
                    if (objArr2 != null && objArr2.length > 0 && objArr2[0] != null) {
                        abstractWebEngage.setLogLevel(((Integer) objArr2[0]).intValue());
                        break;
                    }
                    break;
                case 2:
                    Object[] objArr3 = this.a;
                    if (objArr3 != null && objArr3.length > 0 && objArr3[0] != null) {
                        abstractWebEngage.setEventReportingStrategy((ReportingStrategy) objArr3[0]);
                        break;
                    }
                    break;
                case 3:
                    Object[] objArr4 = this.a;
                    if (objArr4 != null && objArr4.length > 0 && objArr4[0] != null) {
                        abstractWebEngage.filterCustomEvents(((Boolean) objArr4[0]).booleanValue());
                        break;
                    }
                    break;
                case 4:
                    Object[] objArr5 = this.a;
                    if (objArr5 != null && objArr5.length > 0 && objArr5[0] != null) {
                        abstractWebEngage.setEveryActivityIsScreen(((Boolean) objArr5[0]).booleanValue());
                        break;
                    }
                    break;
                case 5:
                    Object[] objArr6 = this.a;
                    String str = objArr6.length > 0 ? (String) objArr6[0] : null;
                    if (objArr6.length > 1) {
                    }
                    String str2 = objArr6.length > 2 ? (String) objArr6[2] : null;
                    Logger.d("WebEngage", "Inside SET_REGISTRATION_ID with provider: " + str2 + " token: " + str);
                    if (Provider.FCM.name().equalsIgnoreCase(str2)) {
                        abstractWebEngage.setRegistrationID(str);
                    } else if (Provider.MI.name().equalsIgnoreCase(str2)) {
                        abstractWebEngage.setXiaomiRegistrationID(str);
                    } else if (Provider.HW.name().equalsIgnoreCase(str2)) {
                        abstractWebEngage.setHuaweiRegistrationID(str);
                    }
                    break;
                case 6:
                    Object[] objArr7 = this.a;
                    if (objArr7 != null && objArr7.length > 0 && objArr7[0] != null) {
                        abstractWebEngage.a((Intent) objArr7[0]);
                        break;
                    }
                    break;
                case 7:
                    Object[] objArr8 = this.a;
                    if (objArr8 != null && objArr8.length > 0 && objArr8[0] != null) {
                        abstractWebEngage.a((Intent) objArr8[0], (BroadcastReceiver) null);
                        break;
                    }
                    break;
                case 8:
                    Object[] objArr9 = this.a;
                    if (objArr9 != null && objArr9.length > 0 && objArr9[0] != null) {
                        abstractWebEngage.a((Location) objArr9[0], (BroadcastReceiver) null);
                        break;
                    }
                    break;
                case 9:
                    abstractWebEngage.e(null);
                    break;
                case 10:
                    abstractWebEngage.c((BroadcastReceiver) null);
                    break;
                case 11:
                    abstractWebEngage.b((BroadcastReceiver) null);
                    break;
                case 12:
                    Object[] objArr10 = this.a;
                    if (objArr10 != null && objArr10.length > 0 && objArr10[0] != null) {
                        abstractWebEngage.c((Intent) objArr10[0], null);
                        break;
                    }
                    break;
                case 13:
                    Object[] objArr11 = this.a;
                    if (objArr11 != null && objArr11.length > 0 && objArr11[0] != null) {
                        abstractWebEngage.b((Intent) objArr11[0], null);
                        break;
                    }
                    break;
                case 14:
                    Object[] objArr12 = this.a;
                    if (objArr12 != null && objArr12.length > 0 && objArr12[0] != null) {
                        abstractWebEngage.b((Intent) objArr12[0]);
                        break;
                    }
                    break;
                case 15:
                    Object[] objArr13 = this.a;
                    if (objArr13 != null && objArr13.length > 0 && objArr13[0] != null) {
                        abstractWebEngage.a((s.a) objArr13[0], (BroadcastReceiver) null);
                        break;
                    }
                    break;
                case 16:
                    abstractWebEngage.f(null);
                    break;
                case 17:
                    Object[] objArr14 = this.a;
                    if (objArr14 != null && objArr14.length > 0 && objArr14[0] != null) {
                        abstractWebEngage.c((Intent) objArr14[0]);
                        break;
                    }
                    break;
                case 19:
                    Object[] objArr15 = this.a;
                    if (objArr15 != null && objArr15.length > 0 && objArr15[0] != null && (objArr15[0] instanceof LocationTrackingStrategy)) {
                        abstractWebEngage.setLocationTrackingStrategy((LocationTrackingStrategy) objArr15[0]);
                        break;
                    }
                    break;
                case 20:
                    abstractWebEngage.d(null);
                    break;
            }
        } catch (Exception e) {
            StringBuilder sbA = p12.a("Some error occurred while executing queued task of WebEngage: ");
            sbA.append(e.toString());
            Logger.e("WebEngage", sbA.toString());
        }
    }
}
