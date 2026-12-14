package com.amazon.rabbit.communication.homescreen.models;

import a.B$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.brics.newsfeed.utils.NewsfeedEventUtils;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewsfeedEventContent.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001b\u001c\u001dB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedEventContent;", "", "action", "Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedEventContent$Action;", "newsfeedItemIds", "", "Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedItemIdentifier;", "availableReactionsKey", "", "<init>", "(Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedEventContent$Action;Ljava/util/List;Ljava/lang/String;)V", "getAction", "()Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedEventContent$Action;", "getNewsfeedItemIds", "()Ljava/util/List;", "getAvailableReactionsKey", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", JsonDocumentFields.ACTION, "Builder", "Companion", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NewsfeedEventContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Action action;
    private final String availableReactionsKey;
    private final List<NewsfeedItemIdentifier> newsfeedItemIds;

    /* JADX INFO: compiled from: NewsfeedEventContent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedEventContent$Action;", "", "<init>", "(Ljava/lang/String;I)V", NewsfeedEventUtils.EVENT_ACTION_DISPLAYED, NewsfeedEventUtils.EVENT_ACTION_PROCESSED, "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Action {
        DISPLAYED,
        PROCESSED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: NewsfeedEventContent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005J\u0014\u0010\u0006\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0010\u0010\t\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedEventContent$Builder;", "", "<init>", "()V", "action", "Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedEventContent$Action;", "newsfeedItemIds", "", "Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedItemIdentifier;", "availableReactionsKey", "", "eventAction", "itemIds", "key", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedEventContent;", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String availableReactionsKey;
        private Action action = Action.DISPLAYED;
        private List<NewsfeedItemIdentifier> newsfeedItemIds = CollectionsKt__CollectionsKt.emptyList();

        public final Builder action(Action eventAction) {
            Intrinsics.checkNotNullParameter(eventAction, "eventAction");
            this.action = eventAction;
            return this;
        }

        public final Builder availableReactionsKey(String key) {
            this.availableReactionsKey = key;
            return this;
        }

        public final NewsfeedEventContent build() {
            return new NewsfeedEventContent(this.action, this.newsfeedItemIds, this.availableReactionsKey);
        }

        public final Builder newsfeedItemIds(List<NewsfeedItemIdentifier> itemIds) {
            Intrinsics.checkNotNullParameter(itemIds, "itemIds");
            this.newsfeedItemIds = itemIds;
            return this;
        }
    }

    /* JADX INFO: compiled from: NewsfeedEventContent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedEventContent$Companion;", "", "<init>", "()V", "builder", "Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedEventContent$Builder;", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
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

    public NewsfeedEventContent(Action action, List<NewsfeedItemIdentifier> newsfeedItemIds, String str) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(newsfeedItemIds, "newsfeedItemIds");
        this.action = action;
        this.newsfeedItemIds = newsfeedItemIds;
        this.availableReactionsKey = str;
    }

    @JvmStatic
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewsfeedEventContent copy$default(NewsfeedEventContent newsfeedEventContent, Action action, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            action = newsfeedEventContent.action;
        }
        if ((i2 & 2) != 0) {
            list = newsfeedEventContent.newsfeedItemIds;
        }
        if ((i2 & 4) != 0) {
            str = newsfeedEventContent.availableReactionsKey;
        }
        return newsfeedEventContent.copy(action, list, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    public final List<NewsfeedItemIdentifier> component2() {
        return this.newsfeedItemIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAvailableReactionsKey() {
        return this.availableReactionsKey;
    }

    public final NewsfeedEventContent copy(Action action, List<NewsfeedItemIdentifier> newsfeedItemIds, String availableReactionsKey) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(newsfeedItemIds, "newsfeedItemIds");
        return new NewsfeedEventContent(action, newsfeedItemIds, availableReactionsKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewsfeedEventContent)) {
            return false;
        }
        NewsfeedEventContent newsfeedEventContent = (NewsfeedEventContent) other;
        return this.action == newsfeedEventContent.action && Intrinsics.areEqual(this.newsfeedItemIds, newsfeedEventContent.newsfeedItemIds) && Intrinsics.areEqual(this.availableReactionsKey, newsfeedEventContent.availableReactionsKey);
    }

    public final Action getAction() {
        return this.action;
    }

    public final String getAvailableReactionsKey() {
        return this.availableReactionsKey;
    }

    public final List<NewsfeedItemIdentifier> getNewsfeedItemIds() {
        return this.newsfeedItemIds;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m(this.action.hashCode() * 31, 31, this.newsfeedItemIds);
        String str = this.availableReactionsKey;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        Action action = this.action;
        List<NewsfeedItemIdentifier> list = this.newsfeedItemIds;
        String str = this.availableReactionsKey;
        StringBuilder sb = new StringBuilder("NewsfeedEventContent(action=");
        sb.append(action);
        sb.append(", newsfeedItemIds=");
        sb.append(list);
        sb.append(", availableReactionsKey=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
