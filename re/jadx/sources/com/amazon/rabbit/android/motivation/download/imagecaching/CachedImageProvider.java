package com.amazon.rabbit.android.motivation.download.imagecaching;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.room.RoomMasterTable$$ExternalSyntheticOutline0;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.motivation.data.model.MotivationalScreenType;
import com.amazon.rabbit.android.motivation.metrics.TransporterMotivationMetricsHelper;
import com.amazon.rabbit.platform.logging.LogExtensionsKt;
import com.amazon.rabbit.platform.logging.Logger;
import com.amazonaws.services.s3.internal.Constants;
import java.io.File;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: CachedImageProvider.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/motivation/download/imagecaching/CachedImageProvider;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "transporterMotivationMetricsHelper", "Lcom/amazon/rabbit/android/motivation/metrics/TransporterMotivationMetricsHelper;", "getTransporterMotivationMetricsHelper$RabbitTransporterMotivation_Kotlin_release", "()Lcom/amazon/rabbit/android/motivation/metrics/TransporterMotivationMetricsHelper;", "setTransporterMotivationMetricsHelper$RabbitTransporterMotivation_Kotlin_release", "(Lcom/amazon/rabbit/android/motivation/metrics/TransporterMotivationMetricsHelper;)V", "getImage", "Landroid/graphics/Bitmap;", Constants.URL_ENCODING, "", "motivationalScreenType", "Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;", "Companion", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CachedImageProvider {
    public static final String CACHED_DIR = "/motivationCache/";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String IMAGE_FORMAT = ".png";
    private final Context context;

    @Inject
    public TransporterMotivationMetricsHelper transporterMotivationMetricsHelper;

    /* JADX INFO: compiled from: CachedImageProvider.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ \u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/motivation/download/imagecaching/CachedImageProvider$Companion;", "", "<init>", "()V", "CACHED_DIR", "", "IMAGE_FORMAT", "getScreenTypePath", "screenType", "Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;", "getPathPrefix", "context", "Landroid/content/Context;", "getImageFilePath", Constants.URL_ENCODING, "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getImageFilePath(Context context, String url, MotivationalScreenType screenType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            String strM = StringUtils$$ExternalSyntheticLambda0.m(getPathPrefix(context), getScreenTypePath(screenType), CommonExtensionsKt.md5(url), CachedImageProvider.IMAGE_FORMAT);
            Logger platformLogger = LogExtensionsKt.getPlatformLogger();
            String simpleName = Companion.class.getSimpleName();
            platformLogger.d(simpleName, RoomMasterTable$$ExternalSyntheticOutline0.m(simpleName, "getSimpleName(...)", "File path to save/fetch Motivational content Image: ", strM), null);
            return strM;
        }

        public final String getPathPrefix(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(context.getFilesDir().getAbsolutePath(), CachedImageProvider.CACHED_DIR);
        }

        public final String getScreenTypePath(MotivationalScreenType screenType) {
            if (screenType == null) {
                return "";
            }
            String lowerCase = screenType.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String str = lowerCase + "/";
            return str == null ? "" : str;
        }
    }

    public CachedImageProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        DaggerAndroid.inject(this);
    }

    public final Context getContext() {
        return this.context;
    }

    public final Bitmap getImage(String url, MotivationalScreenType motivationalScreenType) {
        Intrinsics.checkNotNullParameter(url, "url");
        File file = new File(INSTANCE.getImageFilePath(this.context, url, motivationalScreenType));
        if (file.exists()) {
            return BitmapFactory.decodeFile(file.getAbsolutePath());
        }
        Logger platformLogger = LogExtensionsKt.getPlatformLogger();
        Intrinsics.checkNotNullExpressionValue("CachedImageProvider", "getSimpleName(...)");
        platformLogger.w("CachedImageProvider", "Image File doesn't exists", null);
        getTransporterMotivationMetricsHelper$RabbitTransporterMotivation_Kotlin_release().recordPlaceholderImageUsed(motivationalScreenType, url);
        return null;
    }

    public final TransporterMotivationMetricsHelper getTransporterMotivationMetricsHelper$RabbitTransporterMotivation_Kotlin_release() {
        TransporterMotivationMetricsHelper transporterMotivationMetricsHelper = this.transporterMotivationMetricsHelper;
        if (transporterMotivationMetricsHelper != null) {
            return transporterMotivationMetricsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("transporterMotivationMetricsHelper");
        return null;
    }

    public final void setTransporterMotivationMetricsHelper$RabbitTransporterMotivation_Kotlin_release(TransporterMotivationMetricsHelper transporterMotivationMetricsHelper) {
        Intrinsics.checkNotNullParameter(transporterMotivationMetricsHelper, "<set-?>");
        this.transporterMotivationMetricsHelper = transporterMotivationMetricsHelper;
    }
}
