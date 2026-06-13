package defpackage;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class kv1 {
    @Nullable
    public abstract l40 a();

    @Nullable
    @Encodable.Field(name = "logEvent")
    public abstract List<iv1> b();

    @Nullable
    public abstract Integer c();

    @Nullable
    public abstract String d();

    @Nullable
    public abstract wm2 e();

    public abstract long f();

    public abstract long g();
}
