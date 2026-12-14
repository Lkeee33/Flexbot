package com.amazon.rabbit.android.presentation.permissions;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: PermissionsMetricsHelper.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/permissions/PermissionsMetricConstants;", "", "<init>", "()V", "REQUEST_PERMISSION", "", "getREQUEST_PERMISSION", "()Ljava/lang/String;", "ACCEPT", "getACCEPT", "SIMPLE_DENY", "getSIMPLE_DENY", "PERMANENT_DENY", "getPERMANENT_DENY", "RATIONALE_DIALOG_NAME", "getRATIONALE_DIALOG_NAME", "PERMANENT_DENIED_DIALOG_NAME", "getPERMANENT_DENIED_DIALOG_NAME", "GO_TO_SETTINGS", "getGO_TO_SETTINGS", "MISSING_USED_PERMISSION", "getMISSING_USED_PERMISSION", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PermissionsMetricConstants {
    public static final int $stable = 0;
    public static final PermissionsMetricConstants INSTANCE = new PermissionsMetricConstants();
    private static final String REQUEST_PERMISSION = "Request Permission";
    private static final String ACCEPT = "Accept Permission Request";
    private static final String SIMPLE_DENY = "Simple Deny Permission";
    private static final String PERMANENT_DENY = "Permanent Deny Permission";
    private static final String RATIONALE_DIALOG_NAME = "Rationale Dialog";
    private static final String PERMANENT_DENIED_DIALOG_NAME = "Permanent Denied Dialog";
    private static final String GO_TO_SETTINGS = "Go To Permissions Settings";
    private static final String MISSING_USED_PERMISSION = "Missing Permission At Use";

    private PermissionsMetricConstants() {
    }

    public final String getACCEPT() {
        return ACCEPT;
    }

    public final String getGO_TO_SETTINGS() {
        return GO_TO_SETTINGS;
    }

    public final String getMISSING_USED_PERMISSION() {
        return MISSING_USED_PERMISSION;
    }

    public final String getPERMANENT_DENIED_DIALOG_NAME() {
        return PERMANENT_DENIED_DIALOG_NAME;
    }

    public final String getPERMANENT_DENY() {
        return PERMANENT_DENY;
    }

    public final String getRATIONALE_DIALOG_NAME() {
        return RATIONALE_DIALOG_NAME;
    }

    public final String getREQUEST_PERMISSION() {
        return REQUEST_PERMISSION;
    }

    public final String getSIMPLE_DENY() {
        return SIMPLE_DENY;
    }
}
