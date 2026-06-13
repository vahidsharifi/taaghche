package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.core.util.Pair;
import defpackage.cc2;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface DateSelector<S> extends Parcelable {
    void E0(long j);

    @NonNull
    View R(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @NonNull CalendarConstraints calendarConstraints, @NonNull cc2 cc2Var);

    @StyleRes
    int X(Context context);

    @NonNull
    String b(Context context);

    boolean o0();

    @NonNull
    Collection<Long> p0();

    @Nullable
    S w0();

    @NonNull
    Collection<Pair<Long, Long>> y();
}
