package com.amazon.rabbit.android.deeplink.push;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.bunny.BunnyControllerImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.deeplink.LearningPortalDeepLinkPaths;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkNotification.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/deeplink/push/DeepLinkNotification;", "", "<init>", "()V", BunnyControllerImpl.METRIC_ITINERARY_SYNC_FLOW_TYPE_V1, "Lcom/amazon/rabbit/android/deeplink/push/DeepLinkNotification$V1;", "RabbitDeepLinking-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DeepLinkNotification {

    /* JADX INFO: compiled from: DeepLinkNotification.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/deeplink/push/DeepLinkNotification$V1;", "Lcom/amazon/rabbit/android/deeplink/push/DeepLinkNotification;", "title", "", ExtendedNewsfeedRow.BODY, RabbitGeoStudioLaunchContext.PARAM_PATH, LearningPortalDeepLinkPaths.ARTICLE, "category", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBody", "getPath", "getArticle", "getCategory", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitDeepLinking-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class V1 extends DeepLinkNotification {
        private final String article;
        private final String body;
        private final String category;
        private final String path;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public V1(String title, String body, String path, String article, String category) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(article, "article");
            Intrinsics.checkNotNullParameter(category, "category");
            this.title = title;
            this.body = body;
            this.path = path;
            this.article = article;
            this.category = category;
        }

        public static /* synthetic */ V1 copy$default(V1 v1, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = v1.title;
            }
            if ((i2 & 2) != 0) {
                str2 = v1.body;
            }
            if ((i2 & 4) != 0) {
                str3 = v1.path;
            }
            if ((i2 & 8) != 0) {
                str4 = v1.article;
            }
            if ((i2 & 16) != 0) {
                str5 = v1.category;
            }
            String str6 = str5;
            String str7 = str3;
            return v1.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getArticle() {
            return this.article;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        public final V1 copy(String title, String body, String path, String article, String category) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(article, "article");
            Intrinsics.checkNotNullParameter(category, "category");
            return new V1(title, body, path, article, category);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof V1)) {
                return false;
            }
            V1 v1 = (V1) other;
            return Intrinsics.areEqual(this.title, v1.title) && Intrinsics.areEqual(this.body, v1.body) && Intrinsics.areEqual(this.path, v1.path) && Intrinsics.areEqual(this.article, v1.article) && Intrinsics.areEqual(this.category, v1.category);
        }

        public final String getArticle() {
            return this.article;
        }

        public final String getBody() {
            return this.body;
        }

        public final String getCategory() {
            return this.category;
        }

        public final String getPath() {
            return this.path;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.category.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.body), 31, this.path), 31, this.article);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.body;
            String str3 = this.path;
            String str4 = this.article;
            String str5 = this.category;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("V1(title=", str, ", body=", str2, ", path=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", article=", str4, ", category=");
            return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private DeepLinkNotification() {
    }

    public /* synthetic */ DeepLinkNotification(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
