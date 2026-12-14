package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndEvent.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u0000 &2\u00020\u0001:\u0002&'B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\bR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\"\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006("}, d2 = {"Lcom/amazon/geostudiogam/model/EndEvent;", "", "Lcom/amazon/geostudiogam/model/EndEvent$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/EndEvent$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/EndEvent;", "Lcom/amazon/geostudiogam/model/StreamCompletionStatus;", "completionStatus", "Lcom/amazon/geostudiogam/model/StreamCompletionStatus;", "getCompletionStatus", "()Lcom/amazon/geostudiogam/model/StreamCompletionStatus;", "sessionId", "Ljava/lang/String;", "getSessionId", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Ljava/lang/Long;", "getTimestamp", "()Ljava/lang/Long;", "totalChunks", "Ljava/lang/Integer;", "getTotalChunks", "()Ljava/lang/Integer;", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EndEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final StreamCompletionStatus completionStatus;
    private final String sessionId;
    private final Long timestamp;
    private final Integer totalChunks;

    /* JADX INFO: compiled from: EndEvent.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010!\u001a\u00020\u0005H\u0001J\r\u0010\"\u001a\u00020\u0000H\u0000¢\u0006\u0002\b#R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lcom/amazon/geostudiogam/model/EndEvent$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/EndEvent;", "(Lcom/amazon/geostudiogam/model/EndEvent;)V", "completionStatus", "Lcom/amazon/geostudiogam/model/StreamCompletionStatus;", "getCompletionStatus", "()Lcom/amazon/geostudiogam/model/StreamCompletionStatus;", "setCompletionStatus", "(Lcom/amazon/geostudiogam/model/StreamCompletionStatus;)V", "sessionId", "", "getSessionId", "()Ljava/lang/String;", "setSessionId", "(Ljava/lang/String;)V", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "getTimestamp", "()Ljava/lang/Long;", "setTimestamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "totalChunks", "", "getTotalChunks", "()Ljava/lang/Integer;", "setTotalChunks", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private StreamCompletionStatus completionStatus;
        private String sessionId;
        private Long timestamp;
        private Integer totalChunks;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(EndEvent x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.completionStatus = x2.getCompletionStatus();
            this.sessionId = x2.getSessionId();
            this.timestamp = x2.getTimestamp();
            this.totalChunks = x2.getTotalChunks();
        }

        public final EndEvent build() {
            return new EndEvent(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final StreamCompletionStatus getCompletionStatus() {
            return this.completionStatus;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final Long getTimestamp() {
            return this.timestamp;
        }

        public final Integer getTotalChunks() {
            return this.totalChunks;
        }

        public final void setCompletionStatus(StreamCompletionStatus streamCompletionStatus) {
            this.completionStatus = streamCompletionStatus;
        }

        public final void setSessionId(String str) {
            this.sessionId = str;
        }

        public final void setTimestamp(Long l2) {
            this.timestamp = l2;
        }

        public final void setTotalChunks(Integer num) {
            this.totalChunks = num;
        }
    }

    /* JADX INFO: compiled from: EndEvent.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/EndEvent$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/EndEvent$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/EndEvent;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/EndEvent;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EndEvent invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private EndEvent(Builder builder) {
        this.completionStatus = builder.getCompletionStatus();
        this.sessionId = builder.getSessionId();
        this.timestamp = builder.getTimestamp();
        this.totalChunks = builder.getTotalChunks();
    }

    public /* synthetic */ EndEvent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ EndEvent copy$default(EndEvent endEvent, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.EndEvent.copy.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Builder builder) {
                    invoke2(builder);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(endEvent);
        block.invoke(builder);
        return builder.build();
    }

    public final EndEvent copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || EndEvent.class != other.getClass()) {
            return false;
        }
        EndEvent endEvent = (EndEvent) other;
        return Intrinsics.areEqual(this.completionStatus, endEvent.completionStatus) && Intrinsics.areEqual(this.sessionId, endEvent.sessionId) && Intrinsics.areEqual(this.timestamp, endEvent.timestamp) && Intrinsics.areEqual(this.totalChunks, endEvent.totalChunks);
    }

    public final StreamCompletionStatus getCompletionStatus() {
        return this.completionStatus;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public final Integer getTotalChunks() {
        return this.totalChunks;
    }

    public int hashCode() {
        StreamCompletionStatus streamCompletionStatus = this.completionStatus;
        int iHashCode = (streamCompletionStatus != null ? streamCompletionStatus.hashCode() : 0) * 31;
        String str = this.sessionId;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Long l2 = this.timestamp;
        int iHashCode3 = (iHashCode2 + (l2 != null ? Long.hashCode(l2.longValue()) : 0)) * 31;
        Integer num = this.totalChunks;
        return iHashCode3 + (num != null ? num.intValue() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("EndEvent(");
        sb.append("completionStatus=" + this.completionStatus + ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "sessionId=", this.sessionId, ",");
        sb.append("timestamp=" + this.timestamp + ",");
        sb.append("totalChunks=" + this.totalChunks);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
