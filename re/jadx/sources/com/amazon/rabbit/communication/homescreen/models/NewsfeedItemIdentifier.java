package com.amazon.rabbit.communication.homescreen.models;

import a.F$$ExternalSyntheticOutline1;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.lux.instrumentation.event.GlanceViewTracker;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewsfeedItemIdentifier.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedItemIdentifier;", "", "id", "", "version", "", ExtendedNewsfeedRow.REACTIONS, "", "Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedReaction;", "<init>", "(Ljava/lang/String;JLjava/util/List;)V", "getId", "()Ljava/lang/String;", "getVersion", "()J", "getReactions", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Builder", "Companion", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NewsfeedItemIdentifier {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String id;
    private final List<NewsfeedReaction> reactions;
    private final long version;

    /* JADX INFO: compiled from: NewsfeedItemIdentifier.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\u00002\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedItemIdentifier$Builder;", "", "<init>", "()V", "id", "", "version", "", ExtendedNewsfeedRow.REACTIONS, "", "Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedReaction;", GlanceViewTracker.JSON_KEY_ITEM_ID, "itemVersion", "itemReactions", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedItemIdentifier;", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String id = "";
        private List<NewsfeedReaction> reactions;
        private long version;

        public final NewsfeedItemIdentifier build() {
            return new NewsfeedItemIdentifier(this.id, this.version, this.reactions);
        }

        public final Builder id(String itemId) {
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            this.id = itemId;
            return this;
        }

        public final Builder reactions(List<NewsfeedReaction> itemReactions) {
            this.reactions = itemReactions;
            return this;
        }

        public final Builder version(long itemVersion) {
            this.version = itemVersion;
            return this;
        }
    }

    /* JADX INFO: compiled from: NewsfeedItemIdentifier.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedItemIdentifier$Companion;", "", "<init>", "()V", "builder", "Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedItemIdentifier$Builder;", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Builder builder() {
            return new Builder();
        }
    }

    public NewsfeedItemIdentifier(String id, long j2, List<NewsfeedReaction> list) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.version = j2;
        this.reactions = list;
    }

    @JvmStatic
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewsfeedItemIdentifier copy$default(NewsfeedItemIdentifier newsfeedItemIdentifier, String str, long j2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = newsfeedItemIdentifier.id;
        }
        if ((i2 & 2) != 0) {
            j2 = newsfeedItemIdentifier.version;
        }
        if ((i2 & 4) != 0) {
            list = newsfeedItemIdentifier.reactions;
        }
        return newsfeedItemIdentifier.copy(str, j2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getVersion() {
        return this.version;
    }

    public final List<NewsfeedReaction> component3() {
        return this.reactions;
    }

    public final NewsfeedItemIdentifier copy(String id, long version, List<NewsfeedReaction> reactions) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new NewsfeedItemIdentifier(id, version, reactions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewsfeedItemIdentifier)) {
            return false;
        }
        NewsfeedItemIdentifier newsfeedItemIdentifier = (NewsfeedItemIdentifier) other;
        return Intrinsics.areEqual(this.id, newsfeedItemIdentifier.id) && this.version == newsfeedItemIdentifier.version && Intrinsics.areEqual(this.reactions, newsfeedItemIdentifier.reactions);
    }

    public final String getId() {
        return this.id;
    }

    public final List<NewsfeedReaction> getReactions() {
        return this.reactions;
    }

    public final long getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline1.m(this.id.hashCode() * 31, 31, this.version);
        List<NewsfeedReaction> list = this.reactions;
        return iM + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        String str = this.id;
        long j2 = this.version;
        List<NewsfeedReaction> list = this.reactions;
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(j2, "NewsfeedItemIdentifier(id=", str, ", version=");
        sbM.append(", reactions=");
        sbM.append(list);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
