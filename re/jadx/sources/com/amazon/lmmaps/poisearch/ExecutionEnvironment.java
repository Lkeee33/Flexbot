package com.amazon.lmmaps.poisearch;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import androidx.autofill.HintConstants;
import androidx.core.content.ContextCompat;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiSearchServiceBuilder.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/amazon/lmmaps/poisearch/ExecutionEnvironment;", "", "stage", "Lcom/amazon/lmmaps/poisearch/Stage;", BaseTexMexInfoProvider.CLIENT_ID, "", BaseTexMexInfoProvider.CLIENT_VERSION, "deviceId", "metadata", "Lcom/amazon/lmmaps/poisearch/EnvironmentMetadata;", "<init>", "(Lcom/amazon/lmmaps/poisearch/Stage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/lmmaps/poisearch/EnvironmentMetadata;)V", "getStage", "()Lcom/amazon/lmmaps/poisearch/Stage;", "getClientId", "()Ljava/lang/String;", "getClientVersion", "getDeviceId", "getMetadata", "()Lcom/amazon/lmmaps/poisearch/EnvironmentMetadata;", "Companion", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExecutionEnvironment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String UNKNOWN = "UNKNOWN";
    private final String clientId;
    private final String clientVersion;
    private final String deviceId;
    private final EnvironmentMetadata metadata;
    private final Stage stage;

    /* JADX INFO: compiled from: PoiSearchServiceBuilder.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/lmmaps/poisearch/ExecutionEnvironment$Companion;", "", "<init>", "()V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/lmmaps/poisearch/ExecutionEnvironment;", "stage", "Lcom/amazon/lmmaps/poisearch/Stage;", "context", "Landroid/content/Context;", "metadata", "Lcom/amazon/lmmaps/poisearch/EnvironmentMetadata;", "UNKNOWN", "", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0055  */
        /* JADX WARN: Code duplicated, block: B:20:0x0061  */
        public final ExecutionEnvironment build(Stage stage, Context context, EnvironmentMetadata metadata) throws PackageManager.NameNotFoundException {
            String string;
            Intrinsics.checkNotNullParameter(stage, "stage");
            if (context == null) {
                return new ExecutionEnvironment(stage, "UNKNOWN", "UNKNOWN", "UNKNOWN", metadata);
            }
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0);
            String str = packageInfo.versionName;
            String packageName = packageInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            if (ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") != 0) {
                this = null;
            }
            if (this != null) {
                Object systemService = context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
                if ((systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null) == null || (string = Build.SERIAL) == null) {
                    string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                    if (string == null) {
                        string = Build.SERIAL;
                    }
                }
            } else {
                string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (string == null) {
                    string = Build.SERIAL;
                }
            }
            if (str == null) {
                throw new IllegalStateException("Package has a null versionName");
            }
            Intrinsics.checkNotNull(string);
            return new ExecutionEnvironment(stage, packageName, str, string, metadata);
        }
    }

    public ExecutionEnvironment() {
        this(null, null, null, null, null, 31, null);
    }

    public ExecutionEnvironment(Stage stage, String clientId, String clientVersion, String deviceId, EnvironmentMetadata environmentMetadata) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.stage = stage;
        this.clientId = clientId;
        this.clientVersion = clientVersion;
        this.deviceId = deviceId;
        this.metadata = environmentMetadata;
    }

    public /* synthetic */ ExecutionEnvironment(Stage stage, String str, String str2, String str3, EnvironmentMetadata environmentMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Stage.PROD : stage, (i2 & 2) != 0 ? "UNKNOWN" : str, (i2 & 4) != 0 ? "UNKNOWN" : str2, (i2 & 8) != 0 ? "UNKNOWN" : str3, (i2 & 16) != 0 ? null : environmentMetadata);
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getClientVersion() {
        return this.clientVersion;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final EnvironmentMetadata getMetadata() {
        return this.metadata;
    }

    public final Stage getStage() {
        return this.stage;
    }
}
