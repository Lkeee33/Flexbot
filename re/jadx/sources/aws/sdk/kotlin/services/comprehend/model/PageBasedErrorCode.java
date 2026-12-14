package aws.sdk.kotlin.services.comprehend.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageBasedErrorCode.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0007\u0005\u0006\u0007\b\t\n\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode;", "", "<init>", "()V", "Companion", "InternalServerError", "PageCharactersExceeded", "PageSizeExceeded", "TextractBadPage", "TextractProvisionedThroughputExceeded", "SdkUnknown", "Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode$InternalServerError;", "Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode$PageCharactersExceeded;", "Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode$PageSizeExceeded;", "Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode$SdkUnknown;", "Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode$TextractBadPage;", "Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode$TextractProvisionedThroughputExceeded;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PageBasedErrorCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<PageBasedErrorCode> values = CollectionsKt__CollectionsKt.listOf((Object[]) new PageBasedErrorCode[]{InternalServerError.INSTANCE, PageCharactersExceeded.INSTANCE, PageSizeExceeded.INSTANCE, TextractBadPage.INSTANCE, TextractProvisionedThroughputExceeded.INSTANCE});

    /* JADX INFO: compiled from: PageBasedErrorCode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode;", "values", "Ljava/util/List;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: PageBasedErrorCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode$InternalServerError;", "Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InternalServerError extends PageBasedErrorCode {
        public static final InternalServerError INSTANCE = new InternalServerError();
        private static final String value = "INTERNAL_SERVER_ERROR";

        private InternalServerError() {
            super(0);
        }

        public final String toString() {
            return "InternalServerError";
        }
    }

    /* JADX INFO: compiled from: PageBasedErrorCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode$PageCharactersExceeded;", "Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PageCharactersExceeded extends PageBasedErrorCode {
        public static final PageCharactersExceeded INSTANCE = new PageCharactersExceeded();
        private static final String value = "PAGE_CHARACTERS_EXCEEDED";

        private PageCharactersExceeded() {
            super(0);
        }

        public final String toString() {
            return "PageCharactersExceeded";
        }
    }

    /* JADX INFO: compiled from: PageBasedErrorCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode$PageSizeExceeded;", "Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PageSizeExceeded extends PageBasedErrorCode {
        public static final PageSizeExceeded INSTANCE = new PageSizeExceeded();
        private static final String value = "PAGE_SIZE_EXCEEDED";

        private PageSizeExceeded() {
            super(0);
        }

        public final String toString() {
            return "PageSizeExceeded";
        }
    }

    /* JADX INFO: compiled from: PageBasedErrorCode.kt */
    public static final class SdkUnknown extends PageBasedErrorCode {
        public final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SdkUnknown(String value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static SdkUnknown copy$default(SdkUnknown sdkUnknown, String value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                value = sdkUnknown.value;
            }
            sdkUnknown.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            return new SdkUnknown(value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SdkUnknown) && Intrinsics.areEqual(this.value, ((SdkUnknown) obj).value);
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.value, new StringBuilder("SdkUnknown("));
        }
    }

    /* JADX INFO: compiled from: PageBasedErrorCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode$TextractBadPage;", "Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TextractBadPage extends PageBasedErrorCode {
        public static final TextractBadPage INSTANCE = new TextractBadPage();
        private static final String value = "TEXTRACT_BAD_PAGE";

        private TextractBadPage() {
            super(0);
        }

        public final String toString() {
            return "TextractBadPage";
        }
    }

    /* JADX INFO: compiled from: PageBasedErrorCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode$TextractProvisionedThroughputExceeded;", "Laws/sdk/kotlin/services/comprehend/model/PageBasedErrorCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TextractProvisionedThroughputExceeded extends PageBasedErrorCode {
        public static final TextractProvisionedThroughputExceeded INSTANCE = new TextractProvisionedThroughputExceeded();
        private static final String value = "TEXTRACT_PROVISIONED_THROUGHPUT_EXCEEDED";

        private TextractProvisionedThroughputExceeded() {
            super(0);
        }

        public final String toString() {
            return "TextractProvisionedThroughputExceeded";
        }
    }

    private PageBasedErrorCode() {
    }

    public /* synthetic */ PageBasedErrorCode(int i2) {
        this();
    }
}
