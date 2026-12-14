package com.amazon.flex.scheduling.network.service.headers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuseyRequestHeaderProviderImpl.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001b\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/network/service/headers/BuseyRequestHeaderProviderImpl;", "Lcom/amazon/flex/scheduling/network/service/headers/BuseyRequestHeaderProvider;", "appInstanceId", "", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "namespacedUuidGenerator", "Lcom/amazon/flex/scheduling/network/service/headers/NamespacedUuidGenerator;", "dateFormatter", "Ljava/text/SimpleDateFormat;", "requestHeaders", "", "getRequestHeaders", "()Ljava/util/Map;", "generateTimestamp", "generateRequestId", "Ljava/util/UUID;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BuseyRequestHeaderProviderImpl implements BuseyRequestHeaderProvider {
    private static final String AMZ_DATE_HEADER_NAME = "x-Amz-Date";
    private static final String AMZ_REQUEST_ID_HEADER_NAME = "X-Amzn-RequestId";
    private static final String DATE_TIME_FORMAT_PATTERN = "yyyyMMdd'T'HHmmssX";
    private static final String NAME_SPACE_VERSION = "1";
    private final String appInstanceId;
    private final SimpleDateFormat dateFormatter;
    private final NamespacedUuidGenerator namespacedUuidGenerator;
    public static final int $stable = 8;

    @Inject
    public BuseyRequestHeaderProviderImpl(String str, MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.appInstanceId = str;
        this.namespacedUuidGenerator = new NamespacedUuidGenerator(mobileAnalyticsHelper);
        this.dateFormatter = new SimpleDateFormat(DATE_TIME_FORMAT_PATTERN, Locale.US);
    }

    private final UUID generateRequestId(String timestamp) {
        return this.namespacedUuidGenerator.generateNamespacedVersionedUuid(UuidNamespace.DNS, this.appInstanceId, timestamp, "1");
    }

    private final String generateTimestamp() {
        String str = this.dateFormatter.format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.amazon.flex.scheduling.network.service.headers.BuseyRequestHeaderProvider
    public Map<String, String> getRequestHeaders() {
        String strGenerateTimestamp = generateTimestamp();
        return MapsKt__MapsKt.mapOf(TuplesKt.to("X-Amzn-RequestId", generateRequestId(strGenerateTimestamp).toString()), TuplesKt.to(AMZ_DATE_HEADER_NAME, strGenerateTimestamp));
    }
}
