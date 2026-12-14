package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewsfeedItemIcon.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIcon;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIcon$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIcon$Builder;)V", ExtendedNewsfeedRow.LOCAL_NEWSFEED_ITEM_ICON, "Lcom/amazon/rabbit/instruction/client/kotlin/LocalNewsfeedItemIcon;", "getLocalNewsfeedItemIcon", "()Lcom/amazon/rabbit/instruction/client/kotlin/LocalNewsfeedItemIcon;", ExtendedNewsfeedRow.REMOTE_NEWSFEED_ITEM_ICON, "Lcom/amazon/rabbit/instruction/client/kotlin/RemoteNewsfeedItemIcon;", "getRemoteNewsfeedItemIcon", "()Lcom/amazon/rabbit/instruction/client/kotlin/RemoteNewsfeedItemIcon;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewsfeedItemIcon {
    private final LocalNewsfeedItemIcon localNewsfeedItemIcon;
    private final RemoteNewsfeedItemIcon remoteNewsfeedItemIcon;

    /* JADX INFO: compiled from: NewsfeedItemIcon.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u0012\u001a\u00020\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIcon$Builder;", "", "<init>", "()V", "internallocalNewsfeedItemIcon", "Lcom/amazon/rabbit/instruction/client/kotlin/LocalNewsfeedItemIcon;", "getInternallocalNewsfeedItemIcon$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/LocalNewsfeedItemIcon;", "setInternallocalNewsfeedItemIcon$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/LocalNewsfeedItemIcon;)V", "internalremoteNewsfeedItemIcon", "Lcom/amazon/rabbit/instruction/client/kotlin/RemoteNewsfeedItemIcon;", "getInternalremoteNewsfeedItemIcon$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/RemoteNewsfeedItemIcon;", "setInternalremoteNewsfeedItemIcon$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/RemoteNewsfeedItemIcon;)V", ExtendedNewsfeedRow.LOCAL_NEWSFEED_ITEM_ICON, ExtendedNewsfeedRow.REMOTE_NEWSFEED_ITEM_ICON, JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIcon;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private LocalNewsfeedItemIcon internallocalNewsfeedItemIcon;
        private RemoteNewsfeedItemIcon internalremoteNewsfeedItemIcon;

        public final NewsfeedItemIcon build() {
            return new NewsfeedItemIcon(this, null);
        }

        /* JADX INFO: renamed from: getInternallocalNewsfeedItemIcon$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final LocalNewsfeedItemIcon getInternallocalNewsfeedItemIcon() {
            return this.internallocalNewsfeedItemIcon;
        }

        /* JADX INFO: renamed from: getInternalremoteNewsfeedItemIcon$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final RemoteNewsfeedItemIcon getInternalremoteNewsfeedItemIcon() {
            return this.internalremoteNewsfeedItemIcon;
        }

        public final Builder localNewsfeedItemIcon(LocalNewsfeedItemIcon localNewsfeedItemIcon) {
            this.internallocalNewsfeedItemIcon = localNewsfeedItemIcon;
            return this;
        }

        public final Builder remoteNewsfeedItemIcon(RemoteNewsfeedItemIcon remoteNewsfeedItemIcon) {
            this.internalremoteNewsfeedItemIcon = remoteNewsfeedItemIcon;
            return this;
        }

        public final void setInternallocalNewsfeedItemIcon$RabbitInstructionServiceClient_Kotlin_release(LocalNewsfeedItemIcon localNewsfeedItemIcon) {
            this.internallocalNewsfeedItemIcon = localNewsfeedItemIcon;
        }

        public final void setInternalremoteNewsfeedItemIcon$RabbitInstructionServiceClient_Kotlin_release(RemoteNewsfeedItemIcon remoteNewsfeedItemIcon) {
            this.internalremoteNewsfeedItemIcon = remoteNewsfeedItemIcon;
        }
    }

    private NewsfeedItemIcon(Builder builder) {
        this.localNewsfeedItemIcon = builder.getInternallocalNewsfeedItemIcon();
        this.remoteNewsfeedItemIcon = builder.getInternalremoteNewsfeedItemIcon();
    }

    public /* synthetic */ NewsfeedItemIcon(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, NewsfeedItemIcon.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.NewsfeedItemIcon");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((NewsfeedItemIcon) other).hashCode()));
    }

    public final LocalNewsfeedItemIcon getLocalNewsfeedItemIcon() {
        return this.localNewsfeedItemIcon;
    }

    public final RemoteNewsfeedItemIcon getRemoteNewsfeedItemIcon() {
        return this.remoteNewsfeedItemIcon;
    }

    public int hashCode() {
        LocalNewsfeedItemIcon localNewsfeedItemIcon = this.localNewsfeedItemIcon;
        String string = localNewsfeedItemIcon != null ? localNewsfeedItemIcon.toString() : null;
        int iHashCode = (string != null ? string.hashCode() : 0) * 31;
        RemoteNewsfeedItemIcon remoteNewsfeedItemIcon = this.remoteNewsfeedItemIcon;
        String string2 = remoteNewsfeedItemIcon != null ? remoteNewsfeedItemIcon.toString() : null;
        return iHashCode + (string2 != null ? string2.hashCode() : 0);
    }
}
