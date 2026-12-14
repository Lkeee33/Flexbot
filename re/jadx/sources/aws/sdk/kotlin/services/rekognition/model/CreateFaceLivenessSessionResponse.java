package aws.sdk.kotlin.services.rekognition.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateFaceLivenessSessionResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class CreateFaceLivenessSessionResponse {
    public static final Companion Companion = new Companion(0);
    public final String sessionId;

    /* JADX INFO: compiled from: CreateFaceLivenessSessionResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/CreateFaceLivenessSessionResponse$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String sessionId;
    }

    /* JADX INFO: compiled from: CreateFaceLivenessSessionResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/CreateFaceLivenessSessionResponse$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public CreateFaceLivenessSessionResponse(Builder builder) {
        String str = builder.sessionId;
        if (str == null) {
            throw new IllegalArgumentException("A non-null value must be provided for sessionId");
        }
        this.sessionId = str;
    }

    public static CreateFaceLivenessSessionResponse copy$default(CreateFaceLivenessSessionResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.CreateFaceLivenessSessionResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(CreateFaceLivenessSessionResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.sessionId = x2.sessionId;
        block.invoke(builder);
        return new CreateFaceLivenessSessionResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && CreateFaceLivenessSessionResponse.class == obj.getClass() && Intrinsics.areEqual(this.sessionId, ((CreateFaceLivenessSessionResponse) obj).sessionId);
    }

    public final int hashCode() {
        return this.sessionId.hashCode();
    }

    public final String toString() {
        return SVGParser$$ExternalSyntheticOutline0.m(new StringBuilder("sessionId="), this.sessionId, new StringBuilder("CreateFaceLivenessSessionResponse("), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
