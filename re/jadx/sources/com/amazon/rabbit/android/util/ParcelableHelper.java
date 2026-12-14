package com.amazon.rabbit.android.util;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParcelableExtensions.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a6\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\n\b\u0000\u0010\u0006\u0018\u0001*\u00020\u00072\u0016\b\u0004\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00060\tH\u0086\bø\u0001\u0000\u001a\u0019\u0010\u000b\u001a\u00020\f*\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000e*\u00020\n¢\u0006\u0002\u0010\u0011\u001a\u0012\u0010\u0012\u001a\u00020\f*\u00020\n2\u0006\u0010\r\u001a\u00020\u000e\u001a\n\u0010\u0013\u001a\u00020\u000e*\u00020\n\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, d2 = {"PARCEL_BOOLEAN_NULL", "", "PARCEL_BOOLEAN_FALSE", "PARCEL_BOOLEAN_TRUE", "createParcel", "Landroid/os/Parcelable$Creator;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/os/Parcelable;", "createFromParcel", "Lkotlin/Function1;", "Landroid/os/Parcel;", "writeNullableBoolean", "", "value", "", "(Landroid/os/Parcel;Ljava/lang/Boolean;)V", "readNullableBoolean", "(Landroid/os/Parcel;)Ljava/lang/Boolean;", "writeBool", "readBool", "public_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ParcelableHelper {
    private static final byte PARCEL_BOOLEAN_FALSE = 0;
    private static final byte PARCEL_BOOLEAN_NULL = -1;
    private static final byte PARCEL_BOOLEAN_TRUE = 1;

    public static final /* synthetic */ <T extends Parcelable> Parcelable.Creator<T> createParcel(final Function1<? super Parcel, ? extends T> createFromParcel) {
        Intrinsics.checkNotNullParameter(createFromParcel, "createFromParcel");
        Intrinsics.needClassReification();
        return (Parcelable.Creator<T>) new Parcelable.Creator<T>() { // from class: com.amazon.rabbit.android.util.ParcelableHelper.createParcel.1
            /* JADX WARN: Incorrect return type in method signature: (Landroid/os/Parcel;)TT; */
            @Override // android.os.Parcelable.Creator
            public Parcelable createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return (Parcelable) createFromParcel.invoke(source);
            }

            /* JADX WARN: Incorrect return type in method signature: (I)[TT; */
            @Override // android.os.Parcelable.Creator
            public Parcelable[] newArray(int size) {
                Intrinsics.reifiedOperationMarker(0, "T?");
                return new Parcelable[size];
            }
        };
    }

    public static final boolean readBool(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        return parcel.readByte() != 0;
    }

    public static final Boolean readNullableBoolean(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        byte b2 = parcel.readByte();
        if (b2 == -1) {
            return null;
        }
        if (b2 == 0) {
            return Boolean.FALSE;
        }
        if (b2 == 1) {
            return Boolean.TRUE;
        }
        throw new IllegalStateException("unknown byte value");
    }

    public static final void writeBool(Parcel parcel, boolean z2) {
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        parcel.writeByte(z2 ? (byte) 1 : (byte) 0);
    }

    public static final void writeNullableBoolean(Parcel parcel, Boolean bool) {
        byte b2;
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            b2 = 1;
        } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            b2 = 0;
        } else {
            if (bool != null) {
                throw new NoWhenBranchMatchedException();
            }
            b2 = -1;
        }
        parcel.writeByte(b2);
    }
}
