package com.amazon.nebulasdk.utils;

import com.amazon.keygatewayservice.constants.AccessPointType;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: AccessPointTypeHelper.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J\u0014\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J!\u0010\n\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0082\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/nebulasdk/utils/AccessPointTypeHelper;", "", "<init>", "()V", "DEFAULT_ACCESS_POINT_TYPE", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", "getAccessPointTypeOrDefault", "strValue", "", "getAccessPointTypeOrNull", "getAccessPointTypeOrElse", "elseBlock", "Lkotlin/Function0;", "", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AccessPointTypeHelper {
    public static final AccessPointTypeHelper INSTANCE = new AccessPointTypeHelper();
    private static final AccessPointType DEFAULT_ACCESS_POINT_TYPE = AccessPointType.LEO_LITE;

    private AccessPointTypeHelper() {
    }

    @JvmStatic
    public static final AccessPointType getAccessPointTypeOrDefault(String strValue) {
        try {
            AccessPointType.Companion companion = AccessPointType.INSTANCE;
            if (strValue == null) {
                strValue = "";
            }
            return companion.forValue(strValue);
        } catch (Exception unused) {
            return DEFAULT_ACCESS_POINT_TYPE;
        }
    }

    private final AccessPointType getAccessPointTypeOrElse(String strValue, Function0 elseBlock) {
        try {
            AccessPointType.Companion companion = AccessPointType.INSTANCE;
            if (strValue == null) {
                strValue = "";
            }
            return companion.forValue(strValue);
        } catch (Exception unused) {
            elseBlock.invoke();
            throw new KotlinNothingValueException();
        }
    }

    @JvmStatic
    public static final AccessPointType getAccessPointTypeOrNull(String strValue) {
        try {
            AccessPointType.Companion companion = AccessPointType.INSTANCE;
            if (strValue == null) {
                strValue = "";
            }
            return companion.forValue(strValue);
        } catch (Exception unused) {
            return null;
        }
    }
}
