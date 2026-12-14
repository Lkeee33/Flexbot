package com.amazon.rabbit.communication.homescreen.models;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewsfeedReaction.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0002\u0014\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedReaction;", "", "reactionKey", "", "value", "", "<init>", "(Ljava/lang/String;Z)V", "getReactionKey", "()Ljava/lang/String;", "getValue", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "Builder", "Companion", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NewsfeedReaction {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String reactionKey;
    private final boolean value;

    /* JADX INFO: compiled from: NewsfeedReaction.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedReaction$Builder;", "", "<init>", "()V", "reactionKey", "", "value", "", "key", "v", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedReaction;", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String reactionKey = "";
        private boolean value;

        public final NewsfeedReaction build() {
            return new NewsfeedReaction(this.reactionKey, this.value);
        }

        public final Builder reactionKey(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.reactionKey = key;
            return this;
        }

        public final Builder value(boolean v2) {
            this.value = v2;
            return this;
        }
    }

    /* JADX INFO: compiled from: NewsfeedReaction.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedReaction$Companion;", "", "<init>", "()V", "builder", "Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedReaction$Builder;", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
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

    public NewsfeedReaction(String reactionKey, boolean z2) {
        Intrinsics.checkNotNullParameter(reactionKey, "reactionKey");
        this.reactionKey = reactionKey;
        this.value = z2;
    }

    @JvmStatic
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    public static /* synthetic */ NewsfeedReaction copy$default(NewsfeedReaction newsfeedReaction, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = newsfeedReaction.reactionKey;
        }
        if ((i2 & 2) != 0) {
            z2 = newsfeedReaction.value;
        }
        return newsfeedReaction.copy(str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReactionKey() {
        return this.reactionKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getValue() {
        return this.value;
    }

    public final NewsfeedReaction copy(String reactionKey, boolean value) {
        Intrinsics.checkNotNullParameter(reactionKey, "reactionKey");
        return new NewsfeedReaction(reactionKey, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewsfeedReaction)) {
            return false;
        }
        NewsfeedReaction newsfeedReaction = (NewsfeedReaction) other;
        return Intrinsics.areEqual(this.reactionKey, newsfeedReaction.reactionKey) && this.value == newsfeedReaction.value;
    }

    public final String getReactionKey() {
        return this.reactionKey;
    }

    public final boolean getValue() {
        return this.value;
    }

    public int hashCode() {
        return Boolean.hashCode(this.value) + (this.reactionKey.hashCode() * 31);
    }

    public String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("NewsfeedReaction(reactionKey=", this.reactionKey, ", value=", CrashDetailKeys.CLOSED_PARENTHESIS, this.value);
    }
}
