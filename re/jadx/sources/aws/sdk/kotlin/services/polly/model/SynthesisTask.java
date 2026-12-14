package aws.sdk.kotlin.services.polly.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import androidx.core.content.LocusIdCompat$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.time.Instant;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SynthesisTask.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SynthesisTask {
    public static final Companion Companion = new Companion(0);
    public final Instant creationTime;
    public final Engine engine;
    public final LanguageCode languageCode;
    public final ArrayList lexiconNames;
    public final OutputFormat outputFormat;
    public final String outputUri;
    public final int requestCharacters;
    public final String sampleRate;
    public final String snsTopicArn;
    public final ArrayList speechMarkTypes;
    public final String taskId;
    public final TaskStatus taskStatus;
    public final String taskStatusReason;
    public final TextType textType;
    public final VoiceId voiceId;

    /* JADX INFO: compiled from: SynthesisTask.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/polly/model/SynthesisTask$Builder;", "", "<init>", "()V", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Instant creationTime;
        public Engine engine;
        public LanguageCode languageCode;
        public ArrayList lexiconNames;
        public OutputFormat outputFormat;
        public String outputUri;
        public int requestCharacters;
        public String sampleRate;
        public String snsTopicArn;
        public ArrayList speechMarkTypes;
        public String taskId;
        public TaskStatus taskStatus;
        public String taskStatusReason;
        public TextType textType;
        public VoiceId voiceId;
    }

    /* JADX INFO: compiled from: SynthesisTask.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/polly/model/SynthesisTask$Companion;", "", "<init>", "()V", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public SynthesisTask(Builder builder) {
        this.creationTime = builder.creationTime;
        this.engine = builder.engine;
        this.languageCode = builder.languageCode;
        this.lexiconNames = builder.lexiconNames;
        this.outputFormat = builder.outputFormat;
        this.outputUri = builder.outputUri;
        this.requestCharacters = builder.requestCharacters;
        this.sampleRate = builder.sampleRate;
        this.snsTopicArn = builder.snsTopicArn;
        this.speechMarkTypes = builder.speechMarkTypes;
        this.taskId = builder.taskId;
        this.taskStatus = builder.taskStatus;
        this.taskStatusReason = builder.taskStatusReason;
        this.textType = builder.textType;
        this.voiceId = builder.voiceId;
    }

    public static SynthesisTask copy$default(SynthesisTask x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.polly.model.SynthesisTask$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(SynthesisTask.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.creationTime = x2.creationTime;
        builder.engine = x2.engine;
        builder.languageCode = x2.languageCode;
        builder.lexiconNames = x2.lexiconNames;
        builder.outputFormat = x2.outputFormat;
        builder.outputUri = x2.outputUri;
        builder.requestCharacters = x2.requestCharacters;
        builder.sampleRate = x2.sampleRate;
        builder.snsTopicArn = x2.snsTopicArn;
        builder.speechMarkTypes = x2.speechMarkTypes;
        builder.taskId = x2.taskId;
        builder.taskStatus = x2.taskStatus;
        builder.taskStatusReason = x2.taskStatusReason;
        builder.textType = x2.textType;
        builder.voiceId = x2.voiceId;
        block.invoke(builder);
        return new SynthesisTask(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SynthesisTask.class != obj.getClass()) {
            return false;
        }
        SynthesisTask synthesisTask = (SynthesisTask) obj;
        return Intrinsics.areEqual(this.creationTime, synthesisTask.creationTime) && Intrinsics.areEqual(this.engine, synthesisTask.engine) && Intrinsics.areEqual(this.languageCode, synthesisTask.languageCode) && Intrinsics.areEqual(this.lexiconNames, synthesisTask.lexiconNames) && Intrinsics.areEqual(this.outputFormat, synthesisTask.outputFormat) && Intrinsics.areEqual(this.outputUri, synthesisTask.outputUri) && this.requestCharacters == synthesisTask.requestCharacters && Intrinsics.areEqual(this.sampleRate, synthesisTask.sampleRate) && Intrinsics.areEqual(this.snsTopicArn, synthesisTask.snsTopicArn) && Intrinsics.areEqual(this.speechMarkTypes, synthesisTask.speechMarkTypes) && Intrinsics.areEqual(this.taskId, synthesisTask.taskId) && Intrinsics.areEqual(this.taskStatus, synthesisTask.taskStatus) && Intrinsics.areEqual(this.taskStatusReason, synthesisTask.taskStatusReason) && Intrinsics.areEqual(this.textType, synthesisTask.textType) && Intrinsics.areEqual(this.voiceId, synthesisTask.voiceId);
    }

    public final int hashCode() {
        Instant instant = this.creationTime;
        int iHashCode = (instant != null ? instant.value.hashCode() : 0) * 31;
        Engine engine = this.engine;
        int iHashCode2 = (iHashCode + (engine != null ? engine.hashCode() : 0)) * 31;
        LanguageCode languageCode = this.languageCode;
        int iHashCode3 = (iHashCode2 + (languageCode != null ? languageCode.hashCode() : 0)) * 31;
        ArrayList arrayList = this.lexiconNames;
        int iHashCode4 = (iHashCode3 + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        OutputFormat outputFormat = this.outputFormat;
        int iHashCode5 = (iHashCode4 + (outputFormat != null ? outputFormat.hashCode() : 0)) * 31;
        String str = this.outputUri;
        int iHashCode6 = (((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31) + this.requestCharacters) * 31;
        String str2 = this.sampleRate;
        int iHashCode7 = (iHashCode6 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.snsTopicArn;
        int iHashCode8 = (iHashCode7 + (str3 != null ? str3.hashCode() : 0)) * 31;
        ArrayList arrayList2 = this.speechMarkTypes;
        int iHashCode9 = (iHashCode8 + (arrayList2 != null ? arrayList2.hashCode() : 0)) * 31;
        String str4 = this.taskId;
        int iHashCode10 = (iHashCode9 + (str4 != null ? str4.hashCode() : 0)) * 31;
        TaskStatus taskStatus = this.taskStatus;
        int iHashCode11 = (iHashCode10 + (taskStatus != null ? taskStatus.hashCode() : 0)) * 31;
        String str5 = this.taskStatusReason;
        int iHashCode12 = (iHashCode11 + (str5 != null ? str5.hashCode() : 0)) * 31;
        TextType textType = this.textType;
        int iHashCode13 = (iHashCode12 + (textType != null ? textType.hashCode() : 0)) * 31;
        VoiceId voiceId = this.voiceId;
        return iHashCode13 + (voiceId != null ? voiceId.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SynthesisTask(");
        StringBuilder sbM = LocusIdCompat$$ExternalSyntheticOutline0.m(new StringBuilder("creationTime="), this.creationTime, AbstractJsonLexerKt.COMMA, sb, "engine=");
        sbM.append(this.engine);
        sbM.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM.toString());
        sb.append("languageCode=" + this.languageCode + AbstractJsonLexerKt.COMMA);
        StringBuilder sbM2 = ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("lexiconNames="), this.lexiconNames, AbstractJsonLexerKt.COMMA, sb, "outputFormat=");
        sbM2.append(this.outputFormat);
        sbM2.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM2.toString());
        StringBuilder sbM3 = Util$$ExternalSyntheticOutline0.m(new StringBuilder("outputUri="), this.outputUri, AbstractJsonLexerKt.COMMA, sb, "requestCharacters=");
        sbM3.append(this.requestCharacters);
        sbM3.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM3.toString());
        StringBuilder sbM4 = Util$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("sampleRate="), this.sampleRate, AbstractJsonLexerKt.COMMA, sb, "snsTopicArn="), this.snsTopicArn, AbstractJsonLexerKt.COMMA, sb, "speechMarkTypes="), this.speechMarkTypes, AbstractJsonLexerKt.COMMA, sb, "taskId="), this.taskId, AbstractJsonLexerKt.COMMA, sb, "taskStatus=");
        sbM4.append(this.taskStatus);
        sbM4.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM4.toString());
        StringBuilder sbM5 = Util$$ExternalSyntheticOutline0.m(new StringBuilder("taskStatusReason="), this.taskStatusReason, AbstractJsonLexerKt.COMMA, sb, "textType=");
        sbM5.append(this.textType);
        sbM5.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM5.toString());
        sb.append("voiceId=" + this.voiceId);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
