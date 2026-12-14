package aws.sdk.kotlin.services.rekognition.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Face.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Face {
    public static final Companion Companion = new Companion(0);
    public final BoundingBox boundingBox;
    public final Float confidence;
    public final String externalImageId;
    public final String faceId;
    public final String imageId;
    public final String indexFacesModelVersion;
    public final String userId;

    /* JADX INFO: compiled from: Face.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Face$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public BoundingBox boundingBox;
        public Float confidence;
        public String externalImageId;
        public String faceId;
        public String imageId;
        public String indexFacesModelVersion;
        public String userId;
    }

    /* JADX INFO: compiled from: Face.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Face$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Face(Builder builder) {
        this.boundingBox = builder.boundingBox;
        this.confidence = builder.confidence;
        this.externalImageId = builder.externalImageId;
        this.faceId = builder.faceId;
        this.imageId = builder.imageId;
        this.indexFacesModelVersion = builder.indexFacesModelVersion;
        this.userId = builder.userId;
    }

    public static Face copy$default(Face x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.Face$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Face.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.boundingBox = x2.boundingBox;
        builder.confidence = x2.confidence;
        builder.externalImageId = x2.externalImageId;
        builder.faceId = x2.faceId;
        builder.imageId = x2.imageId;
        builder.indexFacesModelVersion = x2.indexFacesModelVersion;
        builder.userId = x2.userId;
        block.invoke(builder);
        return new Face(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj == null || Face.class != obj.getClass()) {
            return false;
        }
        Face face = (Face) obj;
        Float f2 = face.confidence;
        if (!Intrinsics.areEqual(this.boundingBox, face.boundingBox)) {
            return false;
        }
        Float f3 = this.confidence;
        if (f3 != null) {
            zEquals = f3.equals(f2);
        } else {
            zEquals = f2 == null;
        }
        return zEquals && Intrinsics.areEqual(this.externalImageId, face.externalImageId) && Intrinsics.areEqual(this.faceId, face.faceId) && Intrinsics.areEqual(this.imageId, face.imageId) && Intrinsics.areEqual(this.indexFacesModelVersion, face.indexFacesModelVersion) && Intrinsics.areEqual(this.userId, face.userId);
    }

    public final int hashCode() {
        BoundingBox boundingBox = this.boundingBox;
        int iHashCode = (boundingBox != null ? boundingBox.hashCode() : 0) * 31;
        Float f2 = this.confidence;
        int iHashCode2 = (iHashCode + (f2 != null ? f2.hashCode() : 0)) * 31;
        String str = this.externalImageId;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.faceId;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.imageId;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.indexFacesModelVersion;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.userId;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Face(");
        sb.append("boundingBox=" + this.boundingBox + AbstractJsonLexerKt.COMMA);
        return SVGParser$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("confidence="), this.confidence, AbstractJsonLexerKt.COMMA, sb, "externalImageId="), this.externalImageId, AbstractJsonLexerKt.COMMA, sb, "faceId="), this.faceId, AbstractJsonLexerKt.COMMA, sb, "imageId="), this.imageId, AbstractJsonLexerKt.COMMA, sb, "indexFacesModelVersion="), this.indexFacesModelVersion, AbstractJsonLexerKt.COMMA, sb, "userId="), this.userId, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
