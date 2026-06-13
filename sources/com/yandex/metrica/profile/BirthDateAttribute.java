package com.yandex.metrica.profile;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.AbstractC0728tf;
import com.yandex.metrica.impl.ob.C0778vf;
import com.yandex.metrica.impl.ob.C0853yf;
import com.yandex.metrica.impl.ob.Ef;
import com.yandex.metrica.impl.ob.Ff;
import com.yandex.metrica.impl.ob.Gf;
import com.yandex.metrica.impl.ob.Hf;
import com.yandex.metrica.impl.ob.Kf;
import com.yandex.metrica.impl.ob.Ln;
import com.yandex.metrica.impl.ob.qo;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class BirthDateAttribute {
    public final C0853yf a = new C0853yf("appmetrica_birth_date", new qo(), new Gf());

    @SuppressLint({"SimpleDateFormat"})
    @VisibleForTesting
    public final UserProfileUpdate<? extends Kf> a(@NonNull Calendar calendar, @NonNull String str, @NonNull AbstractC0728tf abstractC0728tf) {
        return new UserProfileUpdate<>(new Hf(this.a.a(), new SimpleDateFormat(str).format(calendar.getTime()), new Ln(), new qo(), abstractC0728tf));
    }

    public final Calendar b(int i) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        return gregorianCalendar;
    }

    public UserProfileUpdate<? extends Kf> withAge(int i) {
        return a(b(Calendar.getInstance(Locale.US).get(1) - i), "yyyy", new C0778vf(this.a.c()));
    }

    public UserProfileUpdate<? extends Kf> withAgeIfUndefined(int i) {
        return a(b(Calendar.getInstance(Locale.US).get(1) - i), "yyyy", new Ff(this.a.c()));
    }

    public UserProfileUpdate<? extends Kf> withBirthDate(int i) {
        return a(b(i), "yyyy", new C0778vf(this.a.c()));
    }

    public UserProfileUpdate<? extends Kf> withBirthDateIfUndefined(int i) {
        return a(b(i), "yyyy", new Ff(this.a.c()));
    }

    public UserProfileUpdate<? extends Kf> withValueReset() {
        return new UserProfileUpdate<>(new Ef(0, this.a.a(), new qo(), new Gf()));
    }

    public UserProfileUpdate<? extends Kf> withBirthDate(int i, int i2) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, 1);
        return a(gregorianCalendar, "yyyy-MM", new C0778vf(this.a.c()));
    }

    public UserProfileUpdate<? extends Kf> withBirthDateIfUndefined(int i, int i2) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, 1);
        return a(gregorianCalendar, "yyyy-MM", new Ff(this.a.c()));
    }

    public UserProfileUpdate<? extends Kf> withBirthDate(int i, int i2, int i3) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, i3);
        return a(gregorianCalendar, "yyyy-MM-dd", new C0778vf(this.a.c()));
    }

    public UserProfileUpdate<? extends Kf> withBirthDateIfUndefined(int i, int i2, int i3) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, i3);
        return a(gregorianCalendar, "yyyy-MM-dd", new Ff(this.a.c()));
    }

    public UserProfileUpdate<? extends Kf> withBirthDate(@NonNull Calendar calendar) {
        return a(calendar, "yyyy-MM-dd", new C0778vf(this.a.c()));
    }

    public UserProfileUpdate<? extends Kf> withBirthDateIfUndefined(@NonNull Calendar calendar) {
        return a(calendar, "yyyy-MM-dd", new Ff(this.a.c()));
    }
}
