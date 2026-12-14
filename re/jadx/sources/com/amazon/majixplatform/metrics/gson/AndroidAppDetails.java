package com.amazon.majixplatform.metrics.gson;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.core.content.pm.PackageInfoCompat;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.identity.auth.device.actor.ActorManagerCommunication;
import com.amazon.majixplatform.log.MLog;
import com.amazon.rabbit.BuildConfig;
import com.amazon.rabbit.android.RabbitANRHandler;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.ClientContext;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidAppDetails.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00058\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/majixplatform/metrics/gson/AndroidAppDetails;", "", "applicationContext", "Landroid/content/Context;", "appId", "", "identityPoolId", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "appTitle", "value", "packageName", "getPackageName", "()Ljava/lang/String;", "versionCode", "versionName", MetricsConstants.ATTR_SDK, "Lcom/amazon/majixplatform/metrics/gson/AndroidAppDetails$Sdk;", "Companion", "Sdk", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidAppDetails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(ClientContext.APP_ID_KEY)
    private String appId;

    @SerializedName("title")
    private String appTitle;

    @SerializedName("cognito_identity_pool_id")
    private String identityPoolId;

    @SerializedName(ActorManagerCommunication.SwitchActorAction.KEY_PACAKGE_NAME)
    private String packageName;

    @SerializedName(MetricsConstants.ATTR_SDK)
    private Sdk sdk;

    @SerializedName("version_code")
    private String versionCode;

    @SerializedName("version_name")
    private String versionName;

    /* JADX INFO: compiled from: AndroidAppDetails.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/majixplatform/metrics/gson/AndroidAppDetails$Companion;", "", "<init>", "()V", "getOriginalRabbitApplicationId", "", "newApplicationId", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getOriginalRabbitApplicationId(String newApplicationId) {
            Intrinsics.checkNotNullParameter(newApplicationId, "newApplicationId");
            if (Intrinsics.areEqual(newApplicationId, BuildConfig.APPLICATION_ID)) {
                return RabbitANRHandler.PACKAGE_PREFIX;
            }
            return Intrinsics.areEqual(newApplicationId, "com.amazon.flex.rabbit.gamma") ? "com.amazon.rabbit.gamma" : newApplicationId;
        }
    }

    /* JADX INFO: compiled from: AndroidAppDetails.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u00058\u0002X\u0083D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00058\u0002X\u0083D¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/majixplatform/metrics/gson/AndroidAppDetails$Sdk;", "", "<init>", "()V", "name", "", "version", "Companion", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Sdk {
        private static final String SDK_NAME = "maps-sdk-android";
        private static final String SDK_VERSION = "1.0";

        @SerializedName("name")
        private final String name = SDK_NAME;

        @SerializedName("version")
        private final String version = "1.0";
    }

    public AndroidAppDetails(Context applicationContext, String appId, String identityPoolId) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(identityPoolId, "identityPoolId");
        try {
            PackageManager packageManager = applicationContext.getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(applicationContext.getPackageName(), 0);
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageInfo.packageName, 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            CharSequence applicationLabel = packageManager.getApplicationLabel(applicationInfo);
            Intrinsics.checkNotNull(applicationLabel, "null cannot be cast to non-null type kotlin.String");
            this.appTitle = (String) applicationLabel;
            Companion companion = INSTANCE;
            String packageName = packageInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            this.packageName = companion.getOriginalRabbitApplicationId(packageName);
            this.versionCode = String.valueOf(PackageInfoCompat.getLongVersionCode(packageInfo));
            String str = packageInfo.versionName;
            if (str == null) {
                throw new IllegalStateException("Package has a null versionName");
            }
            Intrinsics.checkNotNull(str);
            this.versionName = str;
            this.appId = appId;
            this.identityPoolId = identityPoolId;
            this.sdk = new Sdk();
        } catch (PackageManager.NameNotFoundException unused) {
            MLog.w$default(MLog.INSTANCE, "AndroidAppDetails", TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Unable to get details for package ", applicationContext.getPackageName()), null, null, 12, null);
            this.appTitle = "Unknown";
            this.packageName = "Unknown";
            this.versionCode = "Unknown";
            this.versionName = "Unknown";
        }
    }

    public final String getPackageName() {
        return this.packageName;
    }
}
