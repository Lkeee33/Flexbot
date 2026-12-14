package aws.sdk.kotlin.services.rekognition.model;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SearchFacesByImageRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SearchFacesByImageRequest {
    public static final Companion Companion = new Companion(0);
    public final String collectionId;
    public final Image image;
    public final Integer maxFaces;

    /* JADX INFO: compiled from: SearchFacesByImageRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/SearchFacesByImageRequest$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String collectionId;
        public Image image;
        public Integer maxFaces;
    }

    /* JADX INFO: compiled from: SearchFacesByImageRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/SearchFacesByImageRequest$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public SearchFacesByImageRequest(Builder builder) {
        this.collectionId = builder.collectionId;
        this.image = builder.image;
        this.maxFaces = builder.maxFaces;
    }

    public static SearchFacesByImageRequest copy$default(SearchFacesByImageRequest x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.SearchFacesByImageRequest$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(SearchFacesByImageRequest.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.collectionId = x2.collectionId;
        builder.image = x2.image;
        builder.maxFaces = x2.maxFaces;
        block.invoke(builder);
        return new SearchFacesByImageRequest(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SearchFacesByImageRequest.class != obj.getClass()) {
            return false;
        }
        SearchFacesByImageRequest searchFacesByImageRequest = (SearchFacesByImageRequest) obj;
        return Intrinsics.areEqual(this.collectionId, searchFacesByImageRequest.collectionId) && Intrinsics.areEqual(this.image, searchFacesByImageRequest.image) && Intrinsics.areEqual(this.maxFaces, searchFacesByImageRequest.maxFaces) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        String str = this.collectionId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 961;
        Image image = this.image;
        int iHashCode2 = (iHashCode + (image != null ? image.hashCode() : 0)) * 31;
        Integer num = this.maxFaces;
        return (iHashCode2 + (num != null ? num.intValue() : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchFacesByImageRequest(");
        sb.append("collectionId=" + this.collectionId + AbstractJsonLexerKt.COMMA);
        sb.append("faceMatchThreshold=null,");
        sb.append("image=" + this.image + AbstractJsonLexerKt.COMMA);
        sb.append("maxFaces=" + this.maxFaces + AbstractJsonLexerKt.COMMA);
        sb.append("qualityFilter=null)");
        return sb.toString();
    }
}
