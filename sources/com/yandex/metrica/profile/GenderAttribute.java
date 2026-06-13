package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0778vf;
import com.yandex.metrica.impl.ob.C0853yf;
import com.yandex.metrica.impl.ob.Ef;
import com.yandex.metrica.impl.ob.Ff;
import com.yandex.metrica.impl.ob.Gf;
import com.yandex.metrica.impl.ob.Hf;
import com.yandex.metrica.impl.ob.Kf;
import com.yandex.metrica.impl.ob.Ln;
import com.yandex.metrica.impl.ob.qo;

/* JADX INFO: loaded from: classes2.dex */
public class GenderAttribute {
    public final C0853yf a = new C0853yf("appmetrica_gender", new qo(), new Gf());

    public enum Gender {
        MALE("M"),
        FEMALE("F"),
        OTHER("O");

        private final String mStringValue;

        Gender(String str) {
            this.mStringValue = str;
        }

        public String getStringValue() {
            return this.mStringValue;
        }
    }

    @NonNull
    public UserProfileUpdate<? extends Kf> withValue(@NonNull Gender gender) {
        return new UserProfileUpdate<>(new Hf(this.a.a(), gender.getStringValue(), new Ln(), this.a.b(), new C0778vf(this.a.c())));
    }

    @NonNull
    public UserProfileUpdate<? extends Kf> withValueIfUndefined(@NonNull Gender gender) {
        return new UserProfileUpdate<>(new Hf(this.a.a(), gender.getStringValue(), new Ln(), this.a.b(), new Ff(this.a.c())));
    }

    @NonNull
    public UserProfileUpdate<? extends Kf> withValueReset() {
        return new UserProfileUpdate<>(new Ef(0, this.a.a(), this.a.b(), this.a.c()));
    }
}
