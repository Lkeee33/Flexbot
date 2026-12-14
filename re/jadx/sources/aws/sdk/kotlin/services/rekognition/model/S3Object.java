package aws.sdk.kotlin.services.rekognition.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: S3Object.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class S3Object {
    public static final Companion Companion = new Companion(0);
    public final String bucket;
    public final String name;
    public final String version;

    /* JADX INFO: compiled from: S3Object.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/S3Object$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String bucket;
        public String name;
        public String version;
    }

    /* JADX INFO: compiled from: S3Object.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/S3Object$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public S3Object(Builder builder) {
        this.bucket = builder.bucket;
        this.name = builder.name;
        this.version = builder.version;
    }

    public static S3Object copy$default(S3Object x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.S3Object$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(S3Object.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.bucket = x2.bucket;
        builder.name = x2.name;
        builder.version = x2.version;
        block.invoke(builder);
        return new S3Object(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || S3Object.class != obj.getClass()) {
            return false;
        }
        S3Object s3Object = (S3Object) obj;
        return Intrinsics.areEqual(this.bucket, s3Object.bucket) && Intrinsics.areEqual(this.name, s3Object.name) && Intrinsics.areEqual(this.version, s3Object.version);
    }

    public final int hashCode() {
        String str = this.bucket;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.version;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("S3Object(");
        return SVGParser$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("bucket="), this.bucket, AbstractJsonLexerKt.COMMA, sb, "name="), this.name, AbstractJsonLexerKt.COMMA, sb, "version="), this.version, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
