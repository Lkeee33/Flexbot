package com.amazon.rabbit.android.keyforbusiness.common.coroutines;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FilterResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/common/coroutines/FilterResult;", ExifInterface.GPS_DIRECTION_TRUE, "", "NoData", "WithData", "Lcom/amazon/rabbit/android/keyforbusiness/common/coroutines/FilterResult$NoData;", "Lcom/amazon/rabbit/android/keyforbusiness/common/coroutines/FilterResult$WithData;", "RabbitKeyForBusinessCommon-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FilterResult<T> {

    /* JADX INFO: compiled from: FilterResult.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0083\u0004J\n\u0010\t\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/common/coroutines/FilterResult$NoData;", "Lcom/amazon/rabbit/android/keyforbusiness/common/coroutines/FilterResult;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitKeyForBusinessCommon-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NoData implements FilterResult {
        public static final int $stable = 0;
        public static final NoData INSTANCE = new NoData();

        private NoData() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NoData);
        }

        public int hashCode() {
            return -2111061530;
        }

        public String toString() {
            return "NoData";
        }
    }

    /* JADX INFO: compiled from: FilterResult.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/common/coroutines/FilterResult$WithData;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/android/keyforbusiness/common/coroutines/FilterResult;", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/amazon/rabbit/android/keyforbusiness/common/coroutines/FilterResult$WithData;", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitKeyForBusinessCommon-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WithData<T> implements FilterResult<T> {
        public static final int $stable = 0;
        private final T data;

        public WithData(T t2) {
            this.data = t2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ WithData copy$default(WithData withData, Object obj, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                obj = withData.data;
            }
            return withData.copy(obj);
        }

        public final T component1() {
            return this.data;
        }

        public final WithData<T> copy(T data) {
            return new WithData<>(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WithData) && Intrinsics.areEqual(this.data, ((WithData) other).data);
        }

        public final T getData() {
            return this.data;
        }

        public int hashCode() {
            T t2 = this.data;
            if (t2 == null) {
                return 0;
            }
            return t2.hashCode();
        }

        public String toString() {
            return AesCmacKeyManager$$ExternalSyntheticLambda0.m(this.data, "WithData(data=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}
