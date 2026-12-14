package com.amazon.rabbit.platform.location.integrity;

import android.app.Application;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import com.amazon.rabbit.platform.location.impl.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationIntegrityStringProvider.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/platform/location/integrity/LocationIntegrityStringProvider;", "", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "configProvider", "Lcom/amazon/rabbit/platform/location/integrity/LocationSpoofingDetectorConfigProvider;", "<init>", "(Landroid/app/Application;Lcom/amazon/rabbit/platform/location/integrity/LocationSpoofingDetectorConfigProvider;)V", "title", "", "cause", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityCause;", "content", "unverifiedTitle", "unverifiedContent", "location-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationIntegrityStringProvider {
    public static final int $stable = 8;
    private final Application application;
    private final LocationSpoofingDetectorConfigProvider configProvider;

    /* JADX INFO: compiled from: LocationIntegrityStringProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IntegrityCause.values().length];
            try {
                iArr[IntegrityCause.ACTIVE_MOCKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LocationIntegrityStringProvider(Application application, LocationSpoofingDetectorConfigProvider configProvider) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        this.application = application;
        this.configProvider = configProvider;
    }

    public final String content(IntegrityCause cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        if (WhenMappings.$EnumSwitchMapping$0[cause.ordinal()] != 1) {
            String string = this.application.getString(R.string.location_integrity_content_unverified);
            Intrinsics.checkNotNull(string);
            return string;
        }
        int iCeil = (int) Math.ceil(this.configProvider.config().getMockingPenaltyMinimumHoldMs() / 60000.0f);
        String string2 = iCeil <= 0 ? this.application.getResources().getString(R.string.location_integrity_content_default) : this.application.getResources().getQuantityString(R.plurals.location_integrity_content, iCeil, Integer.valueOf(iCeil));
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final String title(IntegrityCause cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        if (WhenMappings.$EnumSwitchMapping$0[cause.ordinal()] == 1) {
            String string = this.application.getString(R.string.location_integrity_title);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = this.application.getString(R.string.location_integrity_title_unverified);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final String unverifiedContent() {
        String string = this.application.getString(R.string.location_integrity_content_unverified);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String unverifiedTitle() {
        String string = this.application.getString(R.string.location_integrity_title_unverified);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
