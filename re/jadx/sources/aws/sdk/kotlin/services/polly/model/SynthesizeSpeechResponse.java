package aws.sdk.kotlin.services.polly.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.content.ByteStream;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SynthesizeSpeechResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SynthesizeSpeechResponse {
    public static final Companion Companion = new Companion(0);
    public final ByteStream audioStream;
    public final String contentType;
    public final int requestCharacters;

    /* JADX INFO: compiled from: SynthesizeSpeechResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/polly/model/SynthesizeSpeechResponse$Builder;", "", "<init>", "()V", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ByteStream audioStream;
        public String contentType;
        public int requestCharacters;
    }

    /* JADX INFO: compiled from: SynthesizeSpeechResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/polly/model/SynthesizeSpeechResponse$Companion;", "", "<init>", "()V", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public SynthesizeSpeechResponse(Builder builder) {
        this.audioStream = builder.audioStream;
        this.contentType = builder.contentType;
        this.requestCharacters = builder.requestCharacters;
    }

    public static SynthesizeSpeechResponse copy$default(SynthesizeSpeechResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.polly.model.SynthesizeSpeechResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(SynthesizeSpeechResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.audioStream = x2.audioStream;
        builder.contentType = x2.contentType;
        builder.requestCharacters = x2.requestCharacters;
        block.invoke(builder);
        return new SynthesizeSpeechResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SynthesizeSpeechResponse.class != obj.getClass()) {
            return false;
        }
        SynthesizeSpeechResponse synthesizeSpeechResponse = (SynthesizeSpeechResponse) obj;
        return Intrinsics.areEqual(this.audioStream, synthesizeSpeechResponse.audioStream) && Intrinsics.areEqual(this.contentType, synthesizeSpeechResponse.contentType) && this.requestCharacters == synthesizeSpeechResponse.requestCharacters;
    }

    public final int hashCode() {
        ByteStream byteStream = this.audioStream;
        int iHashCode = (byteStream != null ? byteStream.hashCode() : 0) * 31;
        String str = this.contentType;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.requestCharacters;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SynthesizeSpeechResponse(");
        sb.append("audioStream=" + this.audioStream + AbstractJsonLexerKt.COMMA);
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(new StringBuilder("contentType="), this.contentType, AbstractJsonLexerKt.COMMA, sb, "requestCharacters=");
        sbM.append(this.requestCharacters);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
