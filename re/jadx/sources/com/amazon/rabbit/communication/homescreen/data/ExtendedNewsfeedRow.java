package com.amazon.rabbit.communication.homescreen.data;

import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.common.data.NewsFeedRow;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.facebook.react.uimanager.ViewProps;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: ExtendedNewsfeedRow.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/data/ExtendedNewsfeedRow;", "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow;", "displayedTime", "Lorg/joda/time/DateTime;", "expiryTime", "newsFeedRow", "<init>", "(Lorg/joda/time/DateTime;Lorg/joda/time/DateTime;Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow;)V", "getDisplayedTime", "()Lorg/joda/time/DateTime;", "setDisplayedTime", "(Lorg/joda/time/DateTime;)V", "getExpiryTime", "Companion", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExtendedNewsfeedRow extends NewsFeedRow {
    public static final String BODY = "body";
    public static final String CONTENT = "content";
    public static final String COUNT = "count";
    public static final String CREATED_DATE_TIME = "createdDateTime";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int DOC_REVISION = 1;
    public static final String EXPIRY_DATE_TIME = "expiryTime";
    public static final String EXTERNAL_URL = "externalURL";
    public static final String EXTERNAL_URL_DISPLAY_NAME = "externalURLDisplayName";
    public static final String ICON = "icon";
    public static final String ID = "id";
    public static final String IMAGE_URL = "imageURL";
    public static final String LOCAL_NEWSFEED_ITEM_ICON = "localNewsfeedItemIcon";
    public static final String PRIORITY = "priority";
    public static final String REACTIONS = "reactions";
    public static final String REACTION_KEY = "reactionKey";
    public static final String REMOTE_NEWSFEED_ITEM_ICON = "remoteNewsfeedItemIcon";
    public static final String RESOURCE_NAME = "resourceName";
    public static final String TEXT_ONLY_CONTENT = "textOnlyContent";
    public static final String TEXT_STRING = "text";
    public static final String TEXT_WITH_EXTERNAL_URL_CONTENT = "textWithExternalURLContent";
    public static final String TITLE = "title";
    public static final String VALUE = "value";
    public static final String VERSION = "version";
    private DateTime displayedTime;
    private final DateTime expiryTime;

    /* JADX INFO: compiled from: ExtendedNewsfeedRow.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0002R\u000e\u0010\u0014\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/data/ExtendedNewsfeedRow$Companion;", "", "<init>", "()V", "fromNewsfeedToList", "", "Lcom/amazon/rabbit/communication/homescreen/data/ExtendedNewsfeedRow;", HistoryManagerImpl.INPUT_KEY, "Lcom/google/gson/JsonElement;", "mapToRow", "element", "displayedTime", "", "mapMessage", "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Message;", ExtendedNewsfeedRow.BODY, "Lcom/google/gson/JsonObject;", "mapIcon", "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Icon;", "newsFeedIcon", "DOC_REVISION", "", "ID", "", "ICON", "BODY", "TITLE", "VERSION", "TEXT_STRING", "CONTENT", "PRIORITY", "IMAGE_URL", "EXTERNAL_URL", "RESOURCE_NAME", "TEXT_ONLY_CONTENT", "EXPIRY_DATE_TIME", "CREATED_DATE_TIME", "LOCAL_NEWSFEED_ITEM_ICON", "REMOTE_NEWSFEED_ITEM_ICON", "EXTERNAL_URL_DISPLAY_NAME", "TEXT_WITH_EXTERNAL_URL_CONTENT", "REACTIONS", "REACTION_KEY", "VALUE", "COUNT", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final NewsFeedRow.Icon mapIcon(JsonObject newsFeedIcon) {
            JsonObject asJsonObject = newsFeedIcon.getAsJsonObject(ExtendedNewsfeedRow.LOCAL_NEWSFEED_ITEM_ICON);
            JsonObject asJsonObject2 = newsFeedIcon.getAsJsonObject(ExtendedNewsfeedRow.REMOTE_NEWSFEED_ITEM_ICON);
            if (asJsonObject2 != null) {
                String asString = asJsonObject2.get(ExtendedNewsfeedRow.IMAGE_URL).getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                return new NewsFeedRow.Icon.RemoteIcon(asString);
            }
            if (asJsonObject == null) {
                return new NewsFeedRow.Icon.LocalIcon(ViewProps.FLEX);
            }
            String asString2 = asJsonObject.get(ExtendedNewsfeedRow.RESOURCE_NAME).getAsString();
            Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
            return new NewsFeedRow.Icon.LocalIcon(asString2);
        }

        private final NewsFeedRow.Message mapMessage(JsonObject body) {
            JsonObject asJsonObject = body.getAsJsonObject(ExtendedNewsfeedRow.TEXT_ONLY_CONTENT);
            JsonObject asJsonObject2 = body.getAsJsonObject(ExtendedNewsfeedRow.TEXT_WITH_EXTERNAL_URL_CONTENT);
            if (asJsonObject2 == null) {
                String asString = asJsonObject.get("text").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                return new NewsFeedRow.Message.TextOnly(asString);
            }
            String asString2 = asJsonObject2.get("text").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
            String asString3 = asJsonObject2.get(ExtendedNewsfeedRow.EXTERNAL_URL).getAsString();
            Intrinsics.checkNotNullExpressionValue(asString3, "getAsString(...)");
            String asString4 = asJsonObject2.get(ExtendedNewsfeedRow.EXTERNAL_URL_DISPLAY_NAME).getAsString();
            Intrinsics.checkNotNullExpressionValue(asString4, "getAsString(...)");
            return new NewsFeedRow.Message.TextWithUrl(asString2, asString3, asString4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r19v0, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r9v1 */
        /* JADX WARN: Type inference failed for: r9v3, types: [java.util.ArrayList] */
        private final ExtendedNewsfeedRow mapToRow(JsonElement element, long displayedTime) {
            ?? EmptyList;
            if (element != null) {
                try {
                    JsonObject asJsonObject = element.getAsJsonObject();
                    if (asJsonObject != null) {
                        JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("id");
                        JsonObject asJsonObject3 = asJsonObject.getAsJsonObject("content");
                        JsonObject asJsonObject4 = asJsonObject3.getAsJsonObject(ExtendedNewsfeedRow.BODY);
                        JsonObject asJsonObject5 = asJsonObject3.getAsJsonObject(ExtendedNewsfeedRow.ICON);
                        JsonArray asJsonArray = asJsonObject.getAsJsonArray(ExtendedNewsfeedRow.REACTIONS);
                        if (asJsonArray != null) {
                            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray, 10));
                            for (JsonElement jsonElement : asJsonArray) {
                                String asString = jsonElement.getAsJsonObject().get("reactionKey").getAsString();
                                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                                EmptyList.add(new NewsFeedRow.Reaction(asString, jsonElement.getAsJsonObject().get("value").getAsBoolean(), jsonElement.getAsJsonObject().get("count").getAsInt()));
                            }
                        } else {
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        ?? r19 = EmptyList;
                        DateTime dateTime = new DateTime(displayedTime);
                        DateTime dateTime2 = new DateTime(asJsonObject.get("expiryTime").getAsLong());
                        String asString2 = asJsonObject2.get("id").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                        long asLong = asJsonObject2.get("version").getAsLong();
                        Intrinsics.checkNotNull(asJsonObject5);
                        NewsFeedRow.Icon iconMapIcon = mapIcon(asJsonObject5);
                        String asString3 = asJsonObject3.get("title").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString3, "getAsString(...)");
                        int asInt = asJsonObject.get(ExtendedNewsfeedRow.PRIORITY).getAsInt();
                        Intrinsics.checkNotNull(asJsonObject4);
                        return new ExtendedNewsfeedRow(dateTime, dateTime2, new NewsFeedRow(asString2, asLong, iconMapIcon, asString3, asInt, mapMessage(asJsonObject4), new DateTime(asJsonObject.get(ExtendedNewsfeedRow.CREATED_DATE_TIME).getAsLong()), r19));
                    }
                } catch (Exception e2) {
                    RLog.e(Companion.class.getSimpleName(), "Issue parsing news feed row: (" + e2 + CrashDetailKeys.CLOSED_PARENTHESIS, (Throwable) null);
                    return null;
                }
            }
            throw new IllegalArgumentException("Null input");
        }

        public static /* synthetic */ ExtendedNewsfeedRow mapToRow$default(Companion companion, JsonElement jsonElement, long j2, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                j2 = 0;
            }
            return companion.mapToRow(jsonElement, j2);
        }

        public final List<ExtendedNewsfeedRow> fromNewsfeedToList(JsonElement input) {
            Intrinsics.checkNotNullParameter(input, "input");
            try {
                JsonArray asJsonArray = input.getAsJsonObject().getAsJsonArray("newsfeed");
                Intrinsics.checkNotNull(asJsonArray);
                ArrayList arrayList = new ArrayList();
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    Companion companion = this;
                    ExtendedNewsfeedRow extendedNewsfeedRowMapToRow$default = mapToRow$default(companion, it.next(), 0L, 2, null);
                    if (extendedNewsfeedRowMapToRow$default != null) {
                        arrayList.add(extendedNewsfeedRowMapToRow$default);
                    }
                    this = companion;
                }
                return arrayList;
            } catch (Exception e2) {
                RLog.e(Companion.class.getSimpleName(), "Exception parsing news feed input", e2);
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtendedNewsfeedRow(DateTime displayedTime, DateTime expiryTime, NewsFeedRow newsFeedRow) {
        super(newsFeedRow.getId(), newsFeedRow.getVersion(), newsFeedRow.getIcon(), newsFeedRow.getTitle(), newsFeedRow.getPriority(), newsFeedRow.getMessage(), newsFeedRow.getArrivalDateTime(), newsFeedRow.getReactions());
        Intrinsics.checkNotNullParameter(displayedTime, "displayedTime");
        Intrinsics.checkNotNullParameter(expiryTime, "expiryTime");
        Intrinsics.checkNotNullParameter(newsFeedRow, "newsFeedRow");
        this.displayedTime = displayedTime;
        this.expiryTime = expiryTime;
    }

    public final DateTime getDisplayedTime() {
        return this.displayedTime;
    }

    public final DateTime getExpiryTime() {
        return this.expiryTime;
    }

    public final void setDisplayedTime(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "<set-?>");
        this.displayedTime = dateTime;
    }
}
