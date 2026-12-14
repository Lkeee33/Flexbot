package com.amplifyframework.notifications.pushnotifications;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.firebase.messaging.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationPayload.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 !2\u00020\u0001:\u0002!\"B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\fJ\u0014\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0014H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0014¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006#"}, d2 = {"Lcom/amplifyframework/notifications/pushnotifications/NotificationPayload;", "Landroid/os/Parcelable;", "contentProvider", "Lcom/amplifyframework/notifications/pushnotifications/NotificationContentProvider;", "channelId", "", "targetClass", "Ljava/lang/Class;", "<init>", "(Lcom/amplifyframework/notifications/pushnotifications/NotificationContentProvider;Ljava/lang/String;Ljava/lang/Class;)V", "builder", "Lcom/amplifyframework/notifications/pushnotifications/NotificationPayload$Builder;", "(Lcom/amplifyframework/notifications/pushnotifications/NotificationPayload$Builder;)V", "getContentProvider", "()Lcom/amplifyframework/notifications/pushnotifications/NotificationContentProvider;", "getChannelId", "()Ljava/lang/String;", "getTargetClass", "()Ljava/lang/Class;", Constants.MessagePayloadKeys.RAW_DATA, "", "getRawData$annotations", "()V", "getRawData", "()Ljava/util/Map;", "extractRawData", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "Builder", "common-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class NotificationPayload implements Parcelable {
    private final String channelId;
    private final NotificationContentProvider contentProvider;
    private final Map<String, String> rawData;
    private final Class<?> targetClass;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<NotificationPayload> CREATOR = new Creator();

    /* JADX INFO: compiled from: NotificationPayload.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0014\u0010\u000e\u001a\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\rJ\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR*\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r2\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/amplifyframework/notifications/pushnotifications/NotificationPayload$Builder;", "", "contentProvider", "Lcom/amplifyframework/notifications/pushnotifications/NotificationContentProvider;", "<init>", "(Lcom/amplifyframework/notifications/pushnotifications/NotificationContentProvider;)V", "getContentProvider", "()Lcom/amplifyframework/notifications/pushnotifications/NotificationContentProvider;", "value", "", "channelId", "getChannelId", "()Ljava/lang/String;", "Ljava/lang/Class;", "targetClass", "getTargetClass", "()Ljava/lang/Class;", "notificationChannelId", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amplifyframework/notifications/pushnotifications/NotificationPayload;", "common-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        private String channelId;
        private final NotificationContentProvider contentProvider;
        private Class<?> targetClass;

        public Builder(NotificationContentProvider contentProvider) {
            Intrinsics.checkNotNullParameter(contentProvider, "contentProvider");
            this.contentProvider = contentProvider;
        }

        public final NotificationPayload build() {
            return new NotificationPayload(this);
        }

        public final String getChannelId() {
            return this.channelId;
        }

        public final NotificationContentProvider getContentProvider() {
            return this.contentProvider;
        }

        public final Class<?> getTargetClass() {
            return this.targetClass;
        }

        public final Builder notificationChannelId(String channelId) {
            this.channelId = channelId;
            return this;
        }

        public final Builder targetClass(Class<?> targetClass) {
            this.targetClass = targetClass;
            return this;
        }
    }

    /* JADX INFO: compiled from: NotificationPayload.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\tH\u0086\nø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0013"}, d2 = {"Lcom/amplifyframework/notifications/pushnotifications/NotificationPayload$Companion;", "", "<init>", "()V", "Lcom/amplifyframework/notifications/pushnotifications/NotificationContentProvider;", "contentProvider", "Lcom/amplifyframework/notifications/pushnotifications/NotificationPayload$Builder;", "builder", "(Lcom/amplifyframework/notifications/pushnotifications/NotificationContentProvider;)Lcom/amplifyframework/notifications/pushnotifications/NotificationPayload$Builder;", "Lkotlin/Function1;", "", "block", "Lcom/amplifyframework/notifications/pushnotifications/NotificationPayload;", "invoke", "(Lcom/amplifyframework/notifications/pushnotifications/NotificationContentProvider;Lkotlin/jvm/functions/Function1;)Lcom/amplifyframework/notifications/pushnotifications/NotificationPayload;", "Landroid/content/Intent;", "intent", "fromIntent", "(Landroid/content/Intent;)Lcom/amplifyframework/notifications/pushnotifications/NotificationPayload;", "common-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Builder builder(NotificationContentProvider contentProvider) {
            Intrinsics.checkNotNullParameter(contentProvider, "contentProvider");
            return new Builder(contentProvider);
        }

        @JvmStatic
        public final NotificationPayload fromIntent(Intent intent) {
            if (intent != null) {
                return (NotificationPayload) intent.getParcelableExtra("amplifyNotificationPayload");
            }
            return null;
        }

        public final NotificationPayload invoke(NotificationContentProvider contentProvider, Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(contentProvider, "contentProvider");
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder(contentProvider);
            block.invoke(builder);
            return builder.build();
        }
    }

    /* JADX INFO: compiled from: NotificationPayload.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<NotificationPayload> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NotificationPayload createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NotificationPayload((NotificationContentProvider) parcel.readParcelable(NotificationPayload.class.getClassLoader()), parcel.readString(), (Class) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NotificationPayload[] newArray(int i2) {
            return new NotificationPayload[i2];
        }
    }

    public NotificationPayload(NotificationContentProvider contentProvider, String str, Class<?> cls) {
        Intrinsics.checkNotNullParameter(contentProvider, "contentProvider");
        this.contentProvider = contentProvider;
        this.channelId = str;
        this.targetClass = cls;
        this.rawData = extractRawData();
    }

    public /* synthetic */ NotificationPayload(NotificationContentProvider notificationContentProvider, String str, Class cls, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(notificationContentProvider, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : cls);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NotificationPayload(Builder builder) {
        this(builder.getContentProvider(), builder.getChannelId(), builder.getTargetClass());
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    @JvmStatic
    public static final Builder builder(NotificationContentProvider notificationContentProvider) {
        return INSTANCE.builder(notificationContentProvider);
    }

    private final Map<String, String> extractRawData() {
        NotificationContentProvider notificationContentProvider = this.contentProvider;
        return notificationContentProvider instanceof NotificationContentProvider.FCM ? ((NotificationContentProvider.FCM) notificationContentProvider).getContent() : MapsKt__MapsKt.emptyMap();
    }

    @JvmStatic
    public static final NotificationPayload fromIntent(Intent intent) {
        return INSTANCE.fromIntent(intent);
    }

    public static /* synthetic */ void getRawData$annotations() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final NotificationContentProvider getContentProvider() {
        return this.contentProvider;
    }

    public final Map<String, String> getRawData() {
        return this.rawData;
    }

    public final Class<?> getTargetClass() {
        return this.targetClass;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.contentProvider, flags);
        dest.writeString(this.channelId);
        dest.writeSerializable(this.targetClass);
    }
}
