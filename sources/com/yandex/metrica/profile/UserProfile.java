package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Kf;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UserProfile {

    @NonNull
    public final List<UserProfileUpdate<? extends Kf>> a;

    public static class Builder {
        public final LinkedList<UserProfileUpdate<? extends Kf>> a = new LinkedList<>();

        public Builder apply(@NonNull UserProfileUpdate<? extends Kf> userProfileUpdate) {
            this.a.add(userProfileUpdate);
            return this;
        }

        @NonNull
        public UserProfile build() {
            return new UserProfile(this.a, null);
        }
    }

    public UserProfile(List list, a aVar) {
        this.a = Collections.unmodifiableList(list);
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    @NonNull
    public List<UserProfileUpdate<? extends Kf>> getUserProfileUpdates() {
        return this.a;
    }
}
