package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class Counter implements Parcelable {
    public static final Parcelable.Creator<Counter> CREATOR = new Parcelable.Creator<Counter>() { // from class: com.google.firebase.perf.metrics.Counter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Counter createFromParcel(Parcel parcel) {
            return new Counter(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Counter[] newArray(int i) {
            return new Counter[i];
        }
    };
    private AtomicLong mCount;
    private final String mName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCount() {
        return this.mCount.get();
    }

    @NonNull
    public String getName() {
        return this.mName;
    }

    public void increment(long j) {
        this.mCount.addAndGet(j);
    }

    public void setCount(long j) {
        this.mCount.set(j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mName);
        parcel.writeLong(this.mCount.get());
    }

    public Counter(@NonNull String str) {
        this.mName = str;
        this.mCount = new AtomicLong(0L);
    }

    private Counter(Parcel parcel) {
        this.mName = parcel.readString();
        this.mCount = new AtomicLong(parcel.readLong());
    }
}
