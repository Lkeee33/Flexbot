package com.amazon.rabbit.android.data.livedata;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NonNullLiveData.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/data/livedata/NonNullLiveData;", "", ExifInterface.GPS_DIRECTION_TRUE, "<init>", "()V", "value", "", "postValue", "(Ljava/lang/Object;)V", "Landroidx/lifecycle/MutableLiveData;", "data", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "immutableData", "Landroidx/lifecycle/LiveData;", "getImmutableData", "()Landroidx/lifecycle/LiveData;", "getValue", "()Ljava/lang/Object;", "", "isDataSet", "()Z", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NonNullLiveData<T> {
    public static final int $stable = 8;
    private final MutableLiveData<T> data;
    private final LiveData<T> immutableData;

    public NonNullLiveData() {
        MutableLiveData<T> mutableLiveData = new MutableLiveData<>();
        this.data = mutableLiveData;
        this.immutableData = mutableLiveData;
    }

    public final LiveData<T> getImmutableData() {
        return this.immutableData;
    }

    public final T getValue() {
        T value = this.data.getValue();
        Intrinsics.checkNotNull(value);
        return value;
    }

    public final boolean isDataSet() {
        return this.data.getValue() != null;
    }

    public final void postValue(T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.data.postValue(value);
    }
}
