package defpackage;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@AutoValue
@Encodable
public abstract class bl {
    @NonNull
    @Encodable.Field(name = "logRequest")
    public abstract List<kv1> a();
}
