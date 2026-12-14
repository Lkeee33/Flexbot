package com.amazon.rabbit.android.presentation.permissions;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.navigation3.scene.DialogSceneStrategy;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsMetricsHelper.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0006\u0010\r\u001a\u00020\u0007J\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tJ\u0006\u0010\u0011\u001a\u00020\u0007J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/permissions/PermissionsMetricsHelper;", "", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "recordRequestPermission", "", "permission", "", "recordAcceptPermission", "recordSimpleDenyPermission", "recordPermanentDenyPermission", "recordRationaleDialog", "recordPermanentDenyDialog", "recordPermissionsDialog", DialogSceneStrategy.DIALOG_KEY, "recordPermissionsSettings", "recordMissingPermission", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PermissionsMetricsHelper {
    public static final int $stable = 8;
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    @Inject
    public PermissionsMetricsHelper(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    public void recordAcceptPermission(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.APP_PERMISSION_REQUEST).addAttribute(EventAttributes.DESCRIPTION, permission).addAttribute(EventAttributes.ACTION_TYPE, PermissionsMetricConstants.INSTANCE.getACCEPT()));
    }

    public void recordMissingPermission(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.APP_PERMISSION_REQUEST).addAttribute(EventAttributes.DESCRIPTION, permission).addAttribute(EventAttributes.ACTION_TYPE, PermissionsMetricConstants.INSTANCE.getMISSING_USED_PERMISSION()));
    }

    public final void recordPermanentDenyDialog() {
        recordPermissionsDialog(PermissionsMetricConstants.INSTANCE.getPERMANENT_DENIED_DIALOG_NAME());
    }

    public void recordPermanentDenyPermission(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.APP_PERMISSION_REQUEST).addAttribute(EventAttributes.DESCRIPTION, permission).addAttribute(EventAttributes.ACTION_TYPE, PermissionsMetricConstants.INSTANCE.getPERMANENT_DENY()));
    }

    public final void recordPermissionsDialog(String dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.APP_DISPLAYED_DIALOG).addAttribute(EventAttributes.DIALOG_TYPE, dialog));
    }

    public final void recordPermissionsSettings() {
        this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.APP_PERMISSION_REQUEST).addAttribute(EventAttributes.DESCRIPTION, PermissionsMetricConstants.INSTANCE.getGO_TO_SETTINGS()));
    }

    public final void recordRationaleDialog() {
        recordPermissionsDialog(PermissionsMetricConstants.INSTANCE.getRATIONALE_DIALOG_NAME());
    }

    public void recordRequestPermission(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.APP_PERMISSION_REQUEST).addAttribute(EventAttributes.DESCRIPTION, permission).addAttribute(EventAttributes.ACTION_TYPE, PermissionsMetricConstants.INSTANCE.getREQUEST_PERMISSION()));
    }

    public void recordSimpleDenyPermission(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.APP_PERMISSION_REQUEST).addAttribute(EventAttributes.DESCRIPTION, permission).addAttribute(EventAttributes.ACTION_TYPE, PermissionsMetricConstants.INSTANCE.getSIMPLE_DENY()));
    }
}
