package com.amazon.lastmile.mobile.utils;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.lastmile.mobile.utils.BitField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BitField.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00002\u00020\u0002J\u0015\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0000H\u0096\u0004¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0000H\u0096\u0004¢\u0006\u0002\u0010\u000bJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00028\u0000H\u0096\u0004¢\u0006\u0002\u0010\u000fR\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/utils/BitField;", ExifInterface.GPS_DIRECTION_TRUE, "", "value", "", "getValue", "()I", "of", "(I)Lcom/amazon/lastmile/mobile/utils/BitField;", "or", "other", "(Lcom/amazon/lastmile/mobile/utils/BitField;)Lcom/amazon/lastmile/mobile/utils/BitField;", "and", "has", "", "(Lcom/amazon/lastmile/mobile/utils/BitField;)Z", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BitField<T extends BitField<T>> {

    /* JADX INFO: compiled from: BitField.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <T extends BitField<T>> T and(BitField<T> bitField, T other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (T) BitField.super.and(other);
        }

        @Deprecated
        public static <T extends BitField<T>> boolean has(BitField<T> bitField, T other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return BitField.super.has(other);
        }

        @Deprecated
        public static <T extends BitField<T>> T or(BitField<T> bitField, T other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (T) BitField.super.or(other);
        }
    }

    default T and(T other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (T) of(other.getValue() & getValue());
    }

    int getValue();

    default boolean has(T other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (getValue() & other.getValue()) != 0;
    }

    T of(int value);

    default T or(T other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (T) of(other.getValue() | getValue());
    }
}
