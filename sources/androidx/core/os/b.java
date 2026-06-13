package androidx.core.os;

import android.os.LocaleList;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(24)
public final class b implements LocaleListInterface {
    public final LocaleList a;

    public b(Object obj) {
        this.a = (LocaleList) obj;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((LocaleListInterface) obj).getLocaleList());
    }

    @Override // androidx.core.os.LocaleListInterface
    public final Locale get(int i) {
        return this.a.get(i);
    }

    @Override // androidx.core.os.LocaleListInterface
    @Nullable
    public final Locale getFirstMatch(@NonNull String[] strArr) {
        return this.a.getFirstMatch(strArr);
    }

    @Override // androidx.core.os.LocaleListInterface
    public final Object getLocaleList() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // androidx.core.os.LocaleListInterface
    public final int indexOf(Locale locale) {
        return this.a.indexOf(locale);
    }

    @Override // androidx.core.os.LocaleListInterface
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // androidx.core.os.LocaleListInterface
    public final int size() {
        return this.a.size();
    }

    @Override // androidx.core.os.LocaleListInterface
    public final String toLanguageTags() {
        return this.a.toLanguageTags();
    }

    public final String toString() {
        return this.a.toString();
    }
}
