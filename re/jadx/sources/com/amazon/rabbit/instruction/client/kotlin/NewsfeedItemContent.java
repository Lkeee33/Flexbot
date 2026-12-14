package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewsfeedItemContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContent;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContent$Builder;)V", "title", "", "getTitle", "()Ljava/lang/String;", ExtendedNewsfeedRow.BODY, "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContentBody;", "getBody", "()Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContentBody;", ExtendedNewsfeedRow.ICON, "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIcon;", "getIcon", "()Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIcon;", "supportedActions", "", "getSupportedActions", "()Ljava/util/List;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewsfeedItemContent {
    private final NewsfeedItemContentBody body;
    private final NewsfeedItemIcon icon;
    private final List<String> supportedActions;
    private final String title;

    /* JADX INFO: compiled from: NewsfeedItemContent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0011J\u0016\u0010\u001f\u001a\u00020\u00002\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017J\u0006\u0010 \u001a\u00020!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContent$Builder;", "", "<init>", "()V", "internaltitle", "", "getInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalbody", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContentBody;", "getInternalbody$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContentBody;", "setInternalbody$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContentBody;)V", "internalicon", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIcon;", "getInternalicon$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIcon;", "setInternalicon$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIcon;)V", "internalsupportedActions", "", "getInternalsupportedActions$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalsupportedActions$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "title", ExtendedNewsfeedRow.BODY, ExtendedNewsfeedRow.ICON, "supportedActions", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private NewsfeedItemContentBody internalbody;
        private NewsfeedItemIcon internalicon;
        private List<String> internalsupportedActions;
        private String internaltitle;

        public final Builder body(NewsfeedItemContentBody body) {
            this.internalbody = body;
            return this;
        }

        public final NewsfeedItemContent build() {
            return new NewsfeedItemContent(this, null);
        }

        /* JADX INFO: renamed from: getInternalbody$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final NewsfeedItemContentBody getInternalbody() {
            return this.internalbody;
        }

        /* JADX INFO: renamed from: getInternalicon$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final NewsfeedItemIcon getInternalicon() {
            return this.internalicon;
        }

        public final List<String> getInternalsupportedActions$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalsupportedActions;
        }

        /* JADX INFO: renamed from: getInternaltitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltitle() {
            return this.internaltitle;
        }

        public final Builder icon(NewsfeedItemIcon icon) {
            this.internalicon = icon;
            return this;
        }

        public final void setInternalbody$RabbitInstructionServiceClient_Kotlin_release(NewsfeedItemContentBody newsfeedItemContentBody) {
            this.internalbody = newsfeedItemContentBody;
        }

        public final void setInternalicon$RabbitInstructionServiceClient_Kotlin_release(NewsfeedItemIcon newsfeedItemIcon) {
            this.internalicon = newsfeedItemIcon;
        }

        public final void setInternalsupportedActions$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalsupportedActions = list;
        }

        public final void setInternaltitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltitle = str;
        }

        public final Builder supportedActions(List<String> supportedActions) {
            this.internalsupportedActions = supportedActions;
            return this;
        }

        public final Builder title(String title) {
            this.internaltitle = title;
            return this;
        }
    }

    private NewsfeedItemContent(Builder builder) {
        String internaltitle = builder.getInternaltitle();
        Intrinsics.checkNotNull(internaltitle);
        this.title = internaltitle;
        NewsfeedItemContentBody internalbody = builder.getInternalbody();
        Intrinsics.checkNotNull(internalbody);
        this.body = internalbody;
        NewsfeedItemIcon internalicon = builder.getInternalicon();
        Intrinsics.checkNotNull(internalicon);
        this.icon = internalicon;
        List<String> internalsupportedActions$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalsupportedActions$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalsupportedActions$RabbitInstructionServiceClient_Kotlin_release);
        this.supportedActions = internalsupportedActions$RabbitInstructionServiceClient_Kotlin_release;
    }

    public /* synthetic */ NewsfeedItemContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, NewsfeedItemContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.NewsfeedItemContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((NewsfeedItemContent) other).hashCode()));
    }

    public final NewsfeedItemContentBody getBody() {
        return this.body;
    }

    public final NewsfeedItemIcon getIcon() {
        return this.icon;
    }

    public final List<String> getSupportedActions() {
        return this.supportedActions;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.supportedActions.hashCode() + ((this.icon.toString().hashCode() + ((this.body.toString().hashCode() + (this.title.hashCode() * 31)) * 31)) * 31);
    }
}
