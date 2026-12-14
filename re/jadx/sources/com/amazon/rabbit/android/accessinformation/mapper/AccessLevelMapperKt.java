package com.amazon.rabbit.android.accessinformation.mapper;

import com.amazon.rabbit.android.accessinformation.api.model.AccessLevel;
import com.amazon.rabbit.android.accessinformation.api.model.DetailedAccessLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessLevelMapper.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toAccessLevel", "Lcom/amazon/rabbit/android/accessinformation/api/model/AccessLevel;", "Lcom/amazon/rabbit/android/accessinformation/api/model/DetailedAccessLevel;", "RabbitAndroidAccessInformation_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AccessLevelMapperKt {
    public static final AccessLevel toAccessLevel(DetailedAccessLevel detailedAccessLevel) {
        Intrinsics.checkNotNullParameter(detailedAccessLevel, "<this>");
        if (detailedAccessLevel.hasAccessCodes() && detailedAccessLevel.hasAmazonAccess()) {
            return AccessLevel.ACCESS_CODES_AND_AMAZON_ACCESS;
        }
        if (detailedAccessLevel.hasAccessCodes()) {
            return AccessLevel.ACCESS_CODES;
        }
        return detailedAccessLevel.hasAmazonAccess() ? AccessLevel.AMAZON_ACCESS : AccessLevel.NONE;
    }
}
