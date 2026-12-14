package aws.sdk.kotlin.services.rekognition.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DetectFacesRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DetectFacesRequest {
    public static final Companion Companion = new Companion(0);
    public final List<Attribute> attributes;
    public final Image image;

    /* JADX INFO: compiled from: DetectFacesRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DetectFacesRequest$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public List<? extends Attribute> attributes;
        public Image image;
    }

    /* JADX INFO: compiled from: DetectFacesRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DetectFacesRequest$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DetectFacesRequest(Builder builder) {
        this.attributes = builder.attributes;
        this.image = builder.image;
    }

    public static DetectFacesRequest copy$default(DetectFacesRequest x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.DetectFacesRequest$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DetectFacesRequest.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.attributes = x2.attributes;
        builder.image = x2.image;
        block.invoke(builder);
        return new DetectFacesRequest(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DetectFacesRequest.class != obj.getClass()) {
            return false;
        }
        DetectFacesRequest detectFacesRequest = (DetectFacesRequest) obj;
        return Intrinsics.areEqual(this.attributes, detectFacesRequest.attributes) && Intrinsics.areEqual(this.image, detectFacesRequest.image);
    }

    public final int hashCode() {
        List<Attribute> list = this.attributes;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        Image image = this.image;
        return iHashCode + (image != null ? image.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DetectFacesRequest(");
        sb.append("attributes=" + this.attributes + AbstractJsonLexerKt.COMMA);
        StringBuilder sb2 = new StringBuilder("image=");
        sb2.append(this.image);
        sb.append(sb2.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
