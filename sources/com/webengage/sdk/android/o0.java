package com.webengage.sdk.android;

import com.webengage.sdk.android.utils.Gender;
import defpackage.p12;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class o0 implements f0<User> {
    private int a;
    private Object[] b;

    public o0(int i, Object... objArr) {
        this.a = i;
        this.b = objArr;
    }

    public void a(User user) {
        try {
            switch (this.a) {
                case 0:
                    Object[] objArr = this.b;
                    if (objArr != null && objArr.length > 0) {
                        user.setUserProfile((UserProfile) objArr[0]);
                    }
                    break;
                case 1:
                    Object[] objArr2 = this.b;
                    if (objArr2 != null && objArr2.length > 0) {
                        user.setEmail((String) objArr2[0]);
                    }
                    break;
                case 2:
                    Object[] objArr3 = this.b;
                    if (objArr3 != null && objArr3.length > 0) {
                        user.setHashedEmail((String) objArr3[0]);
                    }
                    break;
                case 3:
                    Object[] objArr4 = this.b;
                    if (objArr4 != null && objArr4.length > 2) {
                        user.setBirthDate((Integer) objArr4[0], (Integer) objArr4[1], (Integer) objArr4[2]);
                    }
                    break;
                case 4:
                    Object[] objArr5 = this.b;
                    if (objArr5 != null && objArr5.length > 0) {
                        user.setBirthDate((String) objArr5[0]);
                    }
                    break;
                case 5:
                    Object[] objArr6 = this.b;
                    if (objArr6 != null && objArr6.length > 0) {
                        user.setPhoneNumber((String) objArr6[0]);
                    }
                    break;
                case 6:
                    Object[] objArr7 = this.b;
                    if (objArr7 != null && objArr7.length > 0) {
                        user.setHashedPhoneNumber((String) objArr7[0]);
                    }
                    break;
                case 7:
                    Object[] objArr8 = this.b;
                    if (objArr8 != null && objArr8.length > 0) {
                        user.setFirstName((String) objArr8[0]);
                    }
                    break;
                case 8:
                    Object[] objArr9 = this.b;
                    if (objArr9 != null && objArr9.length > 0) {
                        user.setLastName((String) objArr9[0]);
                    }
                    break;
                case 9:
                    Object[] objArr10 = this.b;
                    if (objArr10 != null && objArr10.length > 0) {
                        user.setGender((Gender) objArr10[0]);
                    }
                    break;
                case 10:
                    Object[] objArr11 = this.b;
                    if (objArr11 != null && objArr11.length > 0) {
                        user.setCompany((String) objArr11[0]);
                    }
                    break;
                case 13:
                    Object[] objArr12 = this.b;
                    if (objArr12 != null && objArr12.length > 1) {
                        user.setAttribute((String) objArr12[0], (Date) objArr12[1]);
                    }
                    break;
                case 14:
                    Object[] objArr13 = this.b;
                    if (objArr13 != null && objArr13.length > 1) {
                        user.setAttribute((String) objArr13[0], (List<? extends Object>) objArr13[1]);
                    }
                    break;
                case 15:
                    Object[] objArr14 = this.b;
                    if (objArr14 != null && objArr14.length > 0) {
                        user.setAttributes((Map) objArr14[0]);
                    }
                    break;
                case 16:
                    Object[] objArr15 = this.b;
                    if (objArr15 != null && objArr15.length > 1) {
                        user.setAttribute((String) objArr15[0], (String) objArr15[1]);
                    }
                    break;
                case 17:
                    Object[] objArr16 = this.b;
                    if (objArr16 != null && objArr16.length > 1) {
                        user.setAttribute((String) objArr16[0], (Boolean) objArr16[1]);
                    }
                    break;
                case 19:
                    Object[] objArr17 = this.b;
                    if (objArr17 != null && objArr17.length > 0) {
                        user.deleteAttribute((String) objArr17[0]);
                    }
                    break;
                case 20:
                    Object[] objArr18 = this.b;
                    if (objArr18 != null && objArr18.length > 0) {
                        user.deleteAttributes((List) objArr18[0]);
                    }
                    break;
                case 21:
                    Object[] objArr19 = this.b;
                    if (objArr19 != null && objArr19.length > 0) {
                        user.login((String) objArr19[0]);
                    }
                    break;
                case 22:
                    user.logout();
                    break;
                case 23:
                    Object[] objArr20 = this.b;
                    if (objArr20 != null && objArr20.length > 1) {
                        user.setOptIn((Channel) objArr20[0], ((Boolean) objArr20[1]).booleanValue());
                    }
                    break;
                case 24:
                    Object[] objArr21 = this.b;
                    if (objArr21 != null && objArr21.length > 1 && objArr21[0] != null && objArr21[1] != null) {
                        user.setLocation(((Double) objArr21[0]).doubleValue(), ((Double) this.b[1]).doubleValue());
                    }
                    break;
                case 25:
                    Object[] objArr22 = this.b;
                    if (objArr22 != null && objArr22.length > 1) {
                        user.setAttribute((String) objArr22[0], (Number) objArr22[1]);
                    }
                    break;
            }
        } catch (Exception e) {
            StringBuilder sbA = p12.a("Some error occurred while executing queued task of User: ");
            sbA.append(e.toString());
            Logger.e("WebEngage", sbA.toString());
        }
    }
}
