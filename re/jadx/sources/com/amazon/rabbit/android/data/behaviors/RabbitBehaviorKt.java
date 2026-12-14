package com.amazon.rabbit.android.data.behaviors;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitBehavior.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a4\u0010\u0000\u001a\u0002H\u0001\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0086\b¢\u0006\u0002\u0010\u0006\u001a6\u0010\u0007\u001a\u0004\u0018\u0001H\u0001\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0086\b¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"enumValueOf", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/amazon/rabbit/android/data/behaviors/RabbitBehavior;", "value", "", "(Lcom/amazon/rabbit/android/data/behaviors/RabbitBehavior;Ljava/lang/String;)Ljava/lang/Enum;", "safeEnumValueOf", "RabbitAndroidFramework_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RabbitBehaviorKt {
    public static final /* synthetic */ <T extends Enum<T>> T enumValueOf(RabbitBehavior<? extends T> rabbitBehavior, String str) throws BehaviorNotFoundException {
        Intrinsics.checkNotNullParameter(rabbitBehavior, "<this>");
        if (str != null) {
            try {
                Intrinsics.reifiedOperationMarker(5, ExifInterface.GPS_DIRECTION_TRUE);
                T t2 = (T) Enum.valueOf(null, str);
                if (t2 != null) {
                    return t2;
                }
            } catch (Exception unused) {
                throw new BehaviorNotFoundException("unknown value:" + str + " for " + rabbitBehavior + ".key");
            }
        }
        throw new BehaviorNotFoundException("behavior " + rabbitBehavior + ".key not found");
    }

    public static final /* synthetic */ <T extends Enum<T>> T safeEnumValueOf(RabbitBehavior<? extends T> rabbitBehavior, String str) {
        Intrinsics.checkNotNullParameter(rabbitBehavior, "<this>");
        if (str == null) {
            return null;
        }
        try {
            Intrinsics.reifiedOperationMarker(5, ExifInterface.GPS_DIRECTION_TRUE);
            return (T) Enum.valueOf(null, str);
        } catch (Exception unused) {
            return null;
        }
    }
}
