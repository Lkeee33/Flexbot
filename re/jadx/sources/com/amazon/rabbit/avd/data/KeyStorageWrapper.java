package com.amazon.rabbit.avd.data;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.avd.business.models.PublicKeyData;
import com.amazon.rabbit.blockextension.taskhandlers.CompareAgainstSntpTimeTask;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: AVDPublicKeyStore.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u0019*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0019B\u0019\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/avd/data/KeyStorageWrapper;", ExifInterface.GPS_DIRECTION_TRUE, "", "payload", "creationDate", "", "<init>", "(Ljava/lang/Object;J)V", "getPayload", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getCreationDate", "()J", CompareAgainstSntpTimeTask.IS_EXPIRED_OUTPUT_KEY, "", "component1", "component2", "copy", "(Ljava/lang/Object;J)Lcom/amazon/rabbit/avd/data/KeyStorageWrapper;", "equals", "other", "hashCode", "", "toString", "", "Companion", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class KeyStorageWrapper<T> {
    public static final int MS_CONVERSION = 1000;
    private final long creationDate;
    private final T payload;

    public KeyStorageWrapper(T t2, long j2) {
        this.payload = t2;
        this.creationDate = j2;
    }

    public /* synthetic */ KeyStorageWrapper(Object obj, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i2 & 2) != 0 ? TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m() : j2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KeyStorageWrapper copy$default(KeyStorageWrapper keyStorageWrapper, Object obj, long j2, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = keyStorageWrapper.payload;
        }
        if ((i2 & 2) != 0) {
            j2 = keyStorageWrapper.creationDate;
        }
        return keyStorageWrapper.copy(obj, j2);
    }

    public final T component1() {
        return this.payload;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCreationDate() {
        return this.creationDate;
    }

    public final KeyStorageWrapper<T> copy(T payload, long creationDate) {
        return new KeyStorageWrapper<>(payload, creationDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyStorageWrapper)) {
            return false;
        }
        KeyStorageWrapper keyStorageWrapper = (KeyStorageWrapper) other;
        return Intrinsics.areEqual(this.payload, keyStorageWrapper.payload) && this.creationDate == keyStorageWrapper.creationDate;
    }

    public final long getCreationDate() {
        return this.creationDate;
    }

    public final T getPayload() {
        return this.payload;
    }

    public int hashCode() {
        T t2 = this.payload;
        return Long.hashCode(this.creationDate) + ((t2 == null ? 0 : t2.hashCode()) * 31);
    }

    public final boolean isExpired() {
        T t2 = this.payload;
        if (t2 instanceof PublicKeyData) {
            if (TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m() > (((PublicKeyData) t2).getTtl() * ((double) 1000)) + this.creationDate) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "KeyStorageWrapper(payload=" + this.payload + ", creationDate=" + this.creationDate + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
