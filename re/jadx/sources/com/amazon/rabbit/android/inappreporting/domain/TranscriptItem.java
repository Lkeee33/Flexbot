package com.amazon.rabbit.android.inappreporting.domain;

import a.B$$ExternalSyntheticOutline0;
import a.C0742g$$ExternalSyntheticOutline0;
import a.Q$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.inappreporting.domain.model.BannerStyle;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rabbit.pickup.commingle.metrics.CommingledMetricsDelegate;
import com.amazon.rabbit.platform.tasks.aspects.AspectExecutorInteractor;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkflowModels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem;", "", "<init>", "()V", "Banner", "Instructions", "SystemMessage", CommingledMetricsDelegate.PAGE.PROGRESS, "UserAnswer", "Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem$Banner;", "Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem$Instructions;", "Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem$Progress;", "Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem$SystemMessage;", "Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem$UserAnswer;", "RabbitAndroidInAppReporting-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TranscriptItem {

    /* JADX INFO: compiled from: WorkflowModels.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem$Banner;", "Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem;", AspectExecutorInteractor.RUNTIME_RESOURCE, "Lcom/amazon/rabbit/android/inappreporting/domain/model/BannerStyle;", "title", "", "text", "emphasis", "<init>", "(Lcom/amazon/rabbit/android/inappreporting/domain/model/BannerStyle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStyle", "()Lcom/amazon/rabbit/android/inappreporting/domain/model/BannerStyle;", "getTitle", "()Ljava/lang/String;", "getText", "getEmphasis", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidInAppReporting-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Banner extends TranscriptItem {
        private final String emphasis;
        private final BannerStyle style;
        private final String text;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Banner(BannerStyle style, String str, String text, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(text, "text");
            this.style = style;
            this.title = str;
            this.text = text;
            this.emphasis = str2;
        }

        public /* synthetic */ Banner(BannerStyle bannerStyle, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(bannerStyle, str, str2, (i2 & 8) != 0 ? null : str3);
        }

        public static /* synthetic */ Banner copy$default(Banner banner, BannerStyle bannerStyle, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bannerStyle = banner.style;
            }
            if ((i2 & 2) != 0) {
                str = banner.title;
            }
            if ((i2 & 4) != 0) {
                str2 = banner.text;
            }
            if ((i2 & 8) != 0) {
                str3 = banner.emphasis;
            }
            return banner.copy(bannerStyle, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BannerStyle getStyle() {
            return this.style;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getEmphasis() {
            return this.emphasis;
        }

        public final Banner copy(BannerStyle style, String title, String text, String emphasis) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Banner(style, title, text, emphasis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) other;
            return this.style == banner.style && Intrinsics.areEqual(this.title, banner.title) && Intrinsics.areEqual(this.text, banner.text) && Intrinsics.areEqual(this.emphasis, banner.emphasis);
        }

        public final String getEmphasis() {
            return this.emphasis;
        }

        public final BannerStyle getStyle() {
            return this.style;
        }

        public final String getText() {
            return this.text;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.style.hashCode() * 31;
            String str = this.title;
            int iM = c$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.text);
            String str2 = this.emphasis;
            return iM + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            BannerStyle bannerStyle = this.style;
            String str = this.title;
            String str2 = this.text;
            String str3 = this.emphasis;
            StringBuilder sb = new StringBuilder("Banner(style=");
            sb.append(bannerStyle);
            sb.append(", title=");
            sb.append(str);
            sb.append(", text=");
            return C0742g$$ExternalSyntheticOutline0.m(sb, str2, ", emphasis=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WorkflowModels.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003JA\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem$Instructions;", "Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem;", "title", "", ExtendedNewsfeedRow.BODY, "items", "", "emphasis", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getBody", "getItems", "()Ljava/util/List;", "getEmphasis", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidInAppReporting-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Instructions extends TranscriptItem {
        private final String body;
        private final List<String> emphasis;
        private final List<String> items;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Instructions(String str, String str2, List<String> items, List<String> emphasis) {
            super(null);
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(emphasis, "emphasis");
            this.title = str;
            this.body = str2;
            this.items = items;
            this.emphasis = emphasis;
        }

        public /* synthetic */ Instructions(String str, String str2, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, list, (i2 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Instructions copy$default(Instructions instructions, String str, String str2, List list, List list2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = instructions.title;
            }
            if ((i2 & 2) != 0) {
                str2 = instructions.body;
            }
            if ((i2 & 4) != 0) {
                list = instructions.items;
            }
            if ((i2 & 8) != 0) {
                list2 = instructions.emphasis;
            }
            return instructions.copy(str, str2, list, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final List<String> component3() {
            return this.items;
        }

        public final List<String> component4() {
            return this.emphasis;
        }

        public final Instructions copy(String title, String body, List<String> items, List<String> emphasis) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(emphasis, "emphasis");
            return new Instructions(title, body, items, emphasis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Instructions)) {
                return false;
            }
            Instructions instructions = (Instructions) other;
            return Intrinsics.areEqual(this.title, instructions.title) && Intrinsics.areEqual(this.body, instructions.body) && Intrinsics.areEqual(this.items, instructions.items) && Intrinsics.areEqual(this.emphasis, instructions.emphasis);
        }

        public final String getBody() {
            return this.body;
        }

        public final List<String> getEmphasis() {
            return this.emphasis;
        }

        public final List<String> getItems() {
            return this.items;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.body;
            return this.emphasis.hashCode() + B$$ExternalSyntheticOutline0.m((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.items);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.body;
            return ArraySet$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Instructions(title=", str, ", body=", str2, ", items="), this.items, ", emphasis=", this.emphasis, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WorkflowModels.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem$Progress;", "Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidInAppReporting-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Progress extends TranscriptItem {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Progress(String text) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public static /* synthetic */ Progress copy$default(Progress progress, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = progress.text;
            }
            return progress.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Progress copy(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Progress(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Progress) && Intrinsics.areEqual(this.text, ((Progress) other).text);
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Progress(text=", this.text, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WorkflowModels.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem$SystemMessage;", "Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem;", "text", "", "emphasis", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getEmphasis", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidInAppReporting-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SystemMessage extends TranscriptItem {
        private final String emphasis;
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SystemMessage(String text, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.emphasis = str;
        }

        public /* synthetic */ SystemMessage(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : str2);
        }

        public static /* synthetic */ SystemMessage copy$default(SystemMessage systemMessage, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = systemMessage.text;
            }
            if ((i2 & 2) != 0) {
                str2 = systemMessage.emphasis;
            }
            return systemMessage.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEmphasis() {
            return this.emphasis;
        }

        public final SystemMessage copy(String text, String emphasis) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new SystemMessage(text, emphasis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SystemMessage)) {
                return false;
            }
            SystemMessage systemMessage = (SystemMessage) other;
            return Intrinsics.areEqual(this.text, systemMessage.text) && Intrinsics.areEqual(this.emphasis, systemMessage.emphasis);
        }

        public final String getEmphasis() {
            return this.emphasis;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.emphasis;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("SystemMessage(text=", this.text, ", emphasis=", this.emphasis, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WorkflowModels.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem$UserAnswer;", "Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidInAppReporting-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UserAnswer extends TranscriptItem {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserAnswer(String text) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public static /* synthetic */ UserAnswer copy$default(UserAnswer userAnswer, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = userAnswer.text;
            }
            return userAnswer.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final UserAnswer copy(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new UserAnswer(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UserAnswer) && Intrinsics.areEqual(this.text, ((UserAnswer) other).text);
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UserAnswer(text=", this.text, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private TranscriptItem() {
    }

    public /* synthetic */ TranscriptItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
