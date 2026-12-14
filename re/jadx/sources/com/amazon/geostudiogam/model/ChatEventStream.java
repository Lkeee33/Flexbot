package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatEventStream.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0082\u0001\u0004\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/amazon/geostudiogam/model/ChatEventStream;", "", "<init>", "()V", "asContentChunk", "Lcom/amazon/geostudiogam/model/ContentChunk;", "asContentChunkOrNull", "asEndEvent", "Lcom/amazon/geostudiogam/model/EndEvent;", "asEndEventOrNull", "asErrorEvent", "Lcom/amazon/geostudiogam/model/ErrorEvent;", "asErrorEventOrNull", "ContentChunk", "EndEvent", "ErrorEvent", "SdkUnknown", "Lcom/amazon/geostudiogam/model/ChatEventStream$ContentChunk;", "Lcom/amazon/geostudiogam/model/ChatEventStream$EndEvent;", "Lcom/amazon/geostudiogam/model/ChatEventStream$ErrorEvent;", "Lcom/amazon/geostudiogam/model/ChatEventStream$SdkUnknown;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ChatEventStream {

    /* JADX INFO: compiled from: ChatEventStream.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/geostudiogam/model/ChatEventStream$ContentChunk;", "Lcom/amazon/geostudiogam/model/ChatEventStream;", "value", "Lcom/amazon/geostudiogam/model/ContentChunk;", "<init>", "(Lcom/amazon/geostudiogam/model/ContentChunk;)V", "getValue", "()Lcom/amazon/geostudiogam/model/ContentChunk;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ContentChunk extends ChatEventStream {
        private final com.amazon.geostudiogam.model.ContentChunk value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentChunk(com.amazon.geostudiogam.model.ContentChunk value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ ContentChunk copy$default(ContentChunk contentChunk, com.amazon.geostudiogam.model.ContentChunk contentChunk2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                contentChunk2 = contentChunk.value;
            }
            return contentChunk.copy(contentChunk2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.amazon.geostudiogam.model.ContentChunk getValue() {
            return this.value;
        }

        public final ContentChunk copy(com.amazon.geostudiogam.model.ContentChunk value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new ContentChunk(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContentChunk) && Intrinsics.areEqual(this.value, ((ContentChunk) other).value);
        }

        public final com.amazon.geostudiogam.model.ContentChunk getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "ContentChunk(value=" + this.value + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ChatEventStream.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/geostudiogam/model/ChatEventStream$EndEvent;", "Lcom/amazon/geostudiogam/model/ChatEventStream;", "value", "Lcom/amazon/geostudiogam/model/EndEvent;", "<init>", "(Lcom/amazon/geostudiogam/model/EndEvent;)V", "getValue", "()Lcom/amazon/geostudiogam/model/EndEvent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EndEvent extends ChatEventStream {
        private final com.amazon.geostudiogam.model.EndEvent value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EndEvent(com.amazon.geostudiogam.model.EndEvent value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ EndEvent copy$default(EndEvent endEvent, com.amazon.geostudiogam.model.EndEvent endEvent2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                endEvent2 = endEvent.value;
            }
            return endEvent.copy(endEvent2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.amazon.geostudiogam.model.EndEvent getValue() {
            return this.value;
        }

        public final EndEvent copy(com.amazon.geostudiogam.model.EndEvent value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new EndEvent(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EndEvent) && Intrinsics.areEqual(this.value, ((EndEvent) other).value);
        }

        public final com.amazon.geostudiogam.model.EndEvent getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "EndEvent(value=" + this.value + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ChatEventStream.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/geostudiogam/model/ChatEventStream$ErrorEvent;", "Lcom/amazon/geostudiogam/model/ChatEventStream;", "value", "Lcom/amazon/geostudiogam/model/ErrorEvent;", "<init>", "(Lcom/amazon/geostudiogam/model/ErrorEvent;)V", "getValue", "()Lcom/amazon/geostudiogam/model/ErrorEvent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ErrorEvent extends ChatEventStream {
        private final com.amazon.geostudiogam.model.ErrorEvent value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorEvent(com.amazon.geostudiogam.model.ErrorEvent value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ ErrorEvent copy$default(ErrorEvent errorEvent, com.amazon.geostudiogam.model.ErrorEvent errorEvent2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                errorEvent2 = errorEvent.value;
            }
            return errorEvent.copy(errorEvent2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.amazon.geostudiogam.model.ErrorEvent getValue() {
            return this.value;
        }

        public final ErrorEvent copy(com.amazon.geostudiogam.model.ErrorEvent value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new ErrorEvent(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorEvent) && Intrinsics.areEqual(this.value, ((ErrorEvent) other).value);
        }

        public final com.amazon.geostudiogam.model.ErrorEvent getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "ErrorEvent(value=" + this.value + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ChatEventStream.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/geostudiogam/model/ChatEventStream$SdkUnknown;", "Lcom/amazon/geostudiogam/model/ChatEventStream;", "<init>", "()V", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SdkUnknown extends ChatEventStream {
        public static final SdkUnknown INSTANCE = new SdkUnknown();

        private SdkUnknown() {
            super(null);
        }
    }

    private ChatEventStream() {
    }

    public /* synthetic */ ChatEventStream(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final com.amazon.geostudiogam.model.ContentChunk asContentChunk() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.amazon.geostudiogam.model.ChatEventStream.ContentChunk");
        return ((ContentChunk) this).getValue();
    }

    public final com.amazon.geostudiogam.model.ContentChunk asContentChunkOrNull() {
        ContentChunk contentChunk = this instanceof ContentChunk ? (ContentChunk) this : null;
        if (contentChunk != null) {
            return contentChunk.getValue();
        }
        return null;
    }

    public final com.amazon.geostudiogam.model.EndEvent asEndEvent() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.amazon.geostudiogam.model.ChatEventStream.EndEvent");
        return ((EndEvent) this).getValue();
    }

    public final com.amazon.geostudiogam.model.EndEvent asEndEventOrNull() {
        EndEvent endEvent = this instanceof EndEvent ? (EndEvent) this : null;
        if (endEvent != null) {
            return endEvent.getValue();
        }
        return null;
    }

    public final com.amazon.geostudiogam.model.ErrorEvent asErrorEvent() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.amazon.geostudiogam.model.ChatEventStream.ErrorEvent");
        return ((ErrorEvent) this).getValue();
    }

    public final com.amazon.geostudiogam.model.ErrorEvent asErrorEventOrNull() {
        ErrorEvent errorEvent = this instanceof ErrorEvent ? (ErrorEvent) this : null;
        if (errorEvent != null) {
            return errorEvent.getValue();
        }
        return null;
    }
}
