package aws.sdk.kotlin.services.rekognition.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaAnalysisModelVersions.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class MediaAnalysisModelVersions {
    public static final Companion Companion = new Companion(0);
    public final String moderation;

    /* JADX INFO: compiled from: MediaAnalysisModelVersions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisModelVersions$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String moderation;
    }

    /* JADX INFO: compiled from: MediaAnalysisModelVersions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisModelVersions$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public MediaAnalysisModelVersions(Builder builder) {
        this.moderation = builder.moderation;
    }

    public static MediaAnalysisModelVersions copy$default(MediaAnalysisModelVersions x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.MediaAnalysisModelVersions$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(MediaAnalysisModelVersions.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.moderation = x2.moderation;
        block.invoke(builder);
        return new MediaAnalysisModelVersions(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && MediaAnalysisModelVersions.class == obj.getClass() && Intrinsics.areEqual(this.moderation, ((MediaAnalysisModelVersions) obj).moderation);
    }

    public final int hashCode() {
        String str = this.moderation;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return SVGParser$$ExternalSyntheticOutline0.m(new StringBuilder("moderation="), this.moderation, new StringBuilder("MediaAnalysisModelVersions("), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
