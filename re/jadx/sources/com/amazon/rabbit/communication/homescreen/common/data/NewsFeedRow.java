package com.amazon.rabbit.communication.homescreen.common.data;

import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.common.R;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.amazonaws.services.s3.internal.Constants;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: NewsFeedRow.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0016\u0018\u00002\u00020\u0001:\u0003#$%BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow;", "", "id", "", "version", "", ExtendedNewsfeedRow.ICON, "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Icon;", "title", ExtendedNewsfeedRow.PRIORITY, "", "message", "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Message;", "arrivalDateTime", "Lorg/joda/time/DateTime;", ExtendedNewsfeedRow.REACTIONS, "", "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Reaction;", "<init>", "(Ljava/lang/String;JLcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Icon;Ljava/lang/String;ILcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Message;Lorg/joda/time/DateTime;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getVersion", "()J", "getIcon", "()Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Icon;", "getTitle", "getPriority", "()I", "getMessage", "()Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Message;", "getArrivalDateTime", "()Lorg/joda/time/DateTime;", "getReactions", "()Ljava/util/List;", "Reaction", "Icon", MadsConstants.JSON_MESSAGE, "RabbitAndroidHomescreenCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class NewsFeedRow {
    private final DateTime arrivalDateTime;
    private final Icon icon;
    private final String id;
    private final Message message;
    private final int priority;
    private final List<Reaction> reactions;
    private final String title;
    private final long version;

    /* JADX INFO: compiled from: NewsFeedRow.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Icon;", "", "<init>", "()V", "LocalIcon", "RemoteIcon", "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Icon$LocalIcon;", "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Icon$RemoteIcon;", "RabbitAndroidHomescreenCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Icon {

        /* JADX INFO: compiled from: NewsFeedRow.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Icon$LocalIcon;", "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Icon;", "iconName", "", "<init>", "(Ljava/lang/String;)V", "icons", "", "", "iconRes", "getIconRes", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "RabbitAndroidHomescreenCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class LocalIcon extends Icon {
            private static final String CRITICAL = "critical";
            private static final String FLEX = "flex";
            private static final String FLEX_PRIORITY = "flex_priority";
            private static final String FLEX_STANDARD = "flex_standard";
            private static final String IRIS_STANDARD = "iris_standard";
            private static final String SAFETY = "safety";
            private static final String SAFETY_PRIORITY = "safety_priority";
            private static final String SAFETY_STANDARD = "safety_standard";
            private final String iconName;
            private final Map<String, Integer> icons;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LocalIcon(String iconName) {
                super(null);
                Intrinsics.checkNotNullParameter(iconName, "iconName");
                this.iconName = iconName;
                this.icons = MapsKt__MapsKt.mapOf(TuplesKt.to(CRITICAL, Integer.valueOf(R.drawable.ic_critical_alert)), TuplesKt.to(FLEX_PRIORITY, Integer.valueOf(R.drawable.ic_flex_priority)), TuplesKt.to(SAFETY_STANDARD, Integer.valueOf(R.drawable.ic_safety_standard)), TuplesKt.to(FLEX_STANDARD, Integer.valueOf(R.drawable.ic_flex_standard)), TuplesKt.to(SAFETY_PRIORITY, Integer.valueOf(R.drawable.ic_safety_priority)), TuplesKt.to("flex", Integer.valueOf(R.drawable.ic_flex_standard)), TuplesKt.to(SAFETY, Integer.valueOf(R.drawable.ic_safety_priority)), TuplesKt.to(IRIS_STANDARD, Integer.valueOf(R.drawable.ic_iris_standard)));
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            private final String getIconName() {
                return this.iconName;
            }

            public static /* synthetic */ LocalIcon copy$default(LocalIcon localIcon, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = localIcon.iconName;
                }
                return localIcon.copy(str);
            }

            public final LocalIcon copy(String iconName) {
                Intrinsics.checkNotNullParameter(iconName, "iconName");
                return new LocalIcon(iconName);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LocalIcon) && Intrinsics.areEqual(this.iconName, ((LocalIcon) other).iconName);
            }

            public final int getIconRes() {
                Integer num = this.icons.get(this.iconName);
                return num != null ? num.intValue() : R.drawable.ic_flex_standard;
            }

            public int hashCode() {
                return this.iconName.hashCode();
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("LocalIcon(iconName=", this.iconName, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: NewsFeedRow.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Icon$RemoteIcon;", "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Icon;", Constants.URL_ENCODING, "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidHomescreenCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class RemoteIcon extends Icon {
            private final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RemoteIcon(String url) {
                super(null);
                Intrinsics.checkNotNullParameter(url, "url");
                this.url = url;
            }

            public static /* synthetic */ RemoteIcon copy$default(RemoteIcon remoteIcon, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = remoteIcon.url;
                }
                return remoteIcon.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public final RemoteIcon copy(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return new RemoteIcon(url);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RemoteIcon) && Intrinsics.areEqual(this.url, ((RemoteIcon) other).url);
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                return this.url.hashCode();
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("RemoteIcon(url=", this.url, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        private Icon() {
        }

        public /* synthetic */ Icon(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: NewsFeedRow.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Message;", "", "<init>", "()V", "text", "", "getText", "()Ljava/lang/String;", "TextOnly", "TextWithUrl", "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Message$TextOnly;", "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Message$TextWithUrl;", "RabbitAndroidHomescreenCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Message {

        /* JADX INFO: compiled from: NewsFeedRow.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Message$TextOnly;", "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Message;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidHomescreenCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class TextOnly extends Message {
            private final String text;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TextOnly(String text) {
                super(null);
                Intrinsics.checkNotNullParameter(text, "text");
                this.text = text;
            }

            public static /* synthetic */ TextOnly copy$default(TextOnly textOnly, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = textOnly.text;
                }
                return textOnly.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            public final TextOnly copy(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                return new TextOnly(text);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof TextOnly) && Intrinsics.areEqual(this.text, ((TextOnly) other).text);
            }

            @Override // com.amazon.rabbit.communication.homescreen.common.data.NewsFeedRow.Message
            public String getText() {
                return this.text;
            }

            public int hashCode() {
                return this.text.hashCode();
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("TextOnly(text=", this.text, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: NewsFeedRow.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Message$TextWithUrl;", "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Message;", "text", "", Constants.URL_ENCODING, "urlName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getUrl", "getUrlName", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidHomescreenCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class TextWithUrl extends Message {
            private final String text;
            private final String url;
            private final String urlName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TextWithUrl(String text, String url, String urlName) {
                super(null);
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(urlName, "urlName");
                this.text = text;
                this.url = url;
                this.urlName = urlName;
            }

            public /* synthetic */ TextWithUrl(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3);
            }

            public static /* synthetic */ TextWithUrl copy$default(TextWithUrl textWithUrl, String str, String str2, String str3, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = textWithUrl.text;
                }
                if ((i2 & 2) != 0) {
                    str2 = textWithUrl.url;
                }
                if ((i2 & 4) != 0) {
                    str3 = textWithUrl.urlName;
                }
                return textWithUrl.copy(str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getUrlName() {
                return this.urlName;
            }

            public final TextWithUrl copy(String text, String url, String urlName) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(urlName, "urlName");
                return new TextWithUrl(text, url, urlName);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TextWithUrl)) {
                    return false;
                }
                TextWithUrl textWithUrl = (TextWithUrl) other;
                return Intrinsics.areEqual(this.text, textWithUrl.text) && Intrinsics.areEqual(this.url, textWithUrl.url) && Intrinsics.areEqual(this.urlName, textWithUrl.urlName);
            }

            @Override // com.amazon.rabbit.communication.homescreen.common.data.NewsFeedRow.Message
            public String getText() {
                return this.text;
            }

            public final String getUrl() {
                return this.url;
            }

            public final String getUrlName() {
                return this.urlName;
            }

            public int hashCode() {
                return this.urlName.hashCode() + c$$ExternalSyntheticOutline0.m(this.text.hashCode() * 31, 31, this.url);
            }

            public String toString() {
                String str = this.text;
                String str2 = this.url;
                return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("TextWithUrl(text=", str, ", url=", str2, ", urlName="), this.urlName, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        private Message() {
        }

        public /* synthetic */ Message(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract String getText();
    }

    /* JADX INFO: compiled from: NewsFeedRow.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow$Reaction;", "", "reaction", "", "voted", "", "votes", "", "<init>", "(Ljava/lang/String;ZI)V", "getReaction", "()Ljava/lang/String;", "getVoted", "()Z", "getVotes", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "RabbitAndroidHomescreenCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Reaction {
        private final String reaction;
        private final boolean voted;
        private final int votes;

        public Reaction(String reaction, boolean z2, int i2) {
            Intrinsics.checkNotNullParameter(reaction, "reaction");
            this.reaction = reaction;
            this.voted = z2;
            this.votes = i2;
        }

        public /* synthetic */ Reaction(String str, boolean z2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z2, (i3 & 4) != 0 ? 0 : i2);
        }

        public static /* synthetic */ Reaction copy$default(Reaction reaction, String str, boolean z2, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = reaction.reaction;
            }
            if ((i3 & 2) != 0) {
                z2 = reaction.voted;
            }
            if ((i3 & 4) != 0) {
                i2 = reaction.votes;
            }
            return reaction.copy(str, z2, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReaction() {
            return this.reaction;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getVoted() {
            return this.voted;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getVotes() {
            return this.votes;
        }

        public final Reaction copy(String reaction, boolean voted, int votes) {
            Intrinsics.checkNotNullParameter(reaction, "reaction");
            return new Reaction(reaction, voted, votes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Reaction)) {
                return false;
            }
            Reaction reaction = (Reaction) other;
            return Intrinsics.areEqual(this.reaction, reaction.reaction) && this.voted == reaction.voted && this.votes == reaction.votes;
        }

        public final String getReaction() {
            return this.reaction;
        }

        public final boolean getVoted() {
            return this.voted;
        }

        public final int getVotes() {
            return this.votes;
        }

        public int hashCode() {
            return Integer.hashCode(this.votes) + J$$ExternalSyntheticOutline0.m(this.reaction.hashCode() * 31, 31, this.voted);
        }

        public String toString() {
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.votes, AppLaunchChecker$$ExternalSyntheticOutline0.m("Reaction(reaction=", this.reaction, ", voted=", ", votes=", this.voted));
        }
    }

    public NewsFeedRow(String id, long j2, Icon icon, String title, int i2, Message message, DateTime arrivalDateTime, List<Reaction> reactions) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(arrivalDateTime, "arrivalDateTime");
        Intrinsics.checkNotNullParameter(reactions, "reactions");
        this.id = id;
        this.version = j2;
        this.icon = icon;
        this.title = title;
        this.priority = i2;
        this.message = message;
        this.arrivalDateTime = arrivalDateTime;
        this.reactions = reactions;
    }

    public /* synthetic */ NewsFeedRow(String str, long j2, Icon icon, String str2, int i2, Message message, DateTime dateTime, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j2, icon, str2, i2, message, dateTime, (i3 & 128) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    public final DateTime getArrivalDateTime() {
        return this.arrivalDateTime;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final List<Reaction> getReactions() {
        return this.reactions;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getVersion() {
        return this.version;
    }
}
