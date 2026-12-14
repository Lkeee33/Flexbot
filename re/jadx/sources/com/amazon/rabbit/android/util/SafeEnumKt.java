package com.amazon.rabbit.android.util;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselVideoHelperKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeEnum.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u001a,\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\u0010\b\u0000\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00030\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0086\b¢\u0006\u0002\u0010\u0006\u001a,\u0010\u0007\u001a\u0004\u0018\u0001H\u0003\"\u0010\b\u0000\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00030\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0086\b¢\u0006\u0002\u0010\u0006\u001a\u0010\u0010\b\u001a\u00020\t*\b\u0012\u0002\b\u0003\u0018\u00010\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"UNKNOWN_ENUM_NAME", "", "safeValueOf", ExifInterface.GPS_DIRECTION_TRUE, "", ViewGuidanceCarouselVideoHelperKt.RESOURCE_DEF_TYPE_RAW, "(Ljava/lang/String;)Ljava/lang/Enum;", "safeValueFor", "isUnknownOrAbsent", "", "public_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SafeEnumKt {
    public static final String UNKNOWN_ENUM_NAME = "UNKNOWN";

    public static final boolean isUnknownOrAbsent(Enum<?> r1) {
        return r1 == null || Intrinsics.areEqual(r1.name(), "UNKNOWN");
    }

    public static final /* synthetic */ <T extends Enum<T>> T safeValueFor(String str) {
        Object objM21538constructorimpl;
        if (str == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            Intrinsics.reifiedOperationMarker(5, ExifInterface.GPS_DIRECTION_TRUE);
            objM21538constructorimpl = Result.m21538constructorimpl(Enum.valueOf(null, str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        return (T) (Result.m21544isFailureimpl(objM21538constructorimpl) ? null : objM21538constructorimpl);
    }

    public static final /* synthetic */ <T extends Enum<T>> T safeValueOf(String str) {
        Object objM21538constructorimpl;
        if (str == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            Intrinsics.reifiedOperationMarker(5, ExifInterface.GPS_DIRECTION_TRUE);
            objM21538constructorimpl = Result.m21538constructorimpl(Enum.valueOf(null, str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        return (T) (Result.m21544isFailureimpl(objM21538constructorimpl) ? null : objM21538constructorimpl);
    }
}
