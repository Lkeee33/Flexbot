package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckInDisplayMessage.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CheckInDisplayMessage;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInDisplayMessage$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/CheckInDisplayMessage$Builder;)V", "title", "", "getTitle", "()Ljava/lang/String;", ExtendedNewsfeedRow.BODY, "getBody", "actionText", "getActionText", "level", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInDisplayMessage$Level;", "getLevel", "()Lcom/amazon/rabbit/instruction/client/kotlin/CheckInDisplayMessage$Level;", "equals", "", "other", "hashCode", "", "Level", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CheckInDisplayMessage {
    private final String actionText;
    private final String body;
    private final Level level;
    private final String title;

    /* JADX INFO: compiled from: CheckInDisplayMessage.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u001a\u001a\u00020\u001bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CheckInDisplayMessage$Builder;", "", "<init>", "()V", "internaltitle", "", "getInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalbody", "getInternalbody$RabbitInstructionServiceClient_Kotlin_release", "setInternalbody$RabbitInstructionServiceClient_Kotlin_release", "internalactionText", "getInternalactionText$RabbitInstructionServiceClient_Kotlin_release", "setInternalactionText$RabbitInstructionServiceClient_Kotlin_release", "internallevel", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInDisplayMessage$Level;", "getInternallevel$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/CheckInDisplayMessage$Level;", "setInternallevel$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/CheckInDisplayMessage$Level;)V", "title", ExtendedNewsfeedRow.BODY, "actionText", "level", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInDisplayMessage;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalactionText;
        private String internalbody;
        private Level internallevel;
        private String internaltitle;

        public final Builder actionText(String actionText) {
            this.internalactionText = actionText;
            return this;
        }

        public final Builder body(String body) {
            this.internalbody = body;
            return this;
        }

        public final CheckInDisplayMessage build() {
            return new CheckInDisplayMessage(this, null);
        }

        /* JADX INFO: renamed from: getInternalactionText$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalactionText() {
            return this.internalactionText;
        }

        /* JADX INFO: renamed from: getInternalbody$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalbody() {
            return this.internalbody;
        }

        /* JADX INFO: renamed from: getInternallevel$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Level getInternallevel() {
            return this.internallevel;
        }

        /* JADX INFO: renamed from: getInternaltitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltitle() {
            return this.internaltitle;
        }

        public final Builder level(Level level) {
            this.internallevel = level;
            return this;
        }

        public final void setInternalactionText$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalactionText = str;
        }

        public final void setInternalbody$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalbody = str;
        }

        public final void setInternallevel$RabbitInstructionServiceClient_Kotlin_release(Level level) {
            this.internallevel = level;
        }

        public final void setInternaltitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltitle = str;
        }

        public final Builder title(String title) {
            this.internaltitle = title;
            return this;
        }
    }

    /* JADX INFO: compiled from: CheckInDisplayMessage.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CheckInDisplayMessage$Level;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "INFO", "WARN", "ERROR", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Level {
        INFO("INFO"),
        WARN("WARN"),
        ERROR("ERROR");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        Level(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<Level> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    private CheckInDisplayMessage(Builder builder) {
        this.title = builder.getInternaltitle();
        this.body = builder.getInternalbody();
        this.actionText = builder.getInternalactionText();
        this.level = builder.getInternallevel();
    }

    public /* synthetic */ CheckInDisplayMessage(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, CheckInDisplayMessage.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.CheckInDisplayMessage");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((CheckInDisplayMessage) other).hashCode()));
    }

    public final String getActionText() {
        return this.actionText;
    }

    public final String getBody() {
        return this.body;
    }

    public final Level getLevel() {
        return this.level;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.body;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.actionText;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Level level = this.level;
        return iHashCode3 + (level != null ? level.hashCode() : 0);
    }
}
