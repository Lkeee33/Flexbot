package com.amazon.rabbit.communication.homescreen.brics.newsfeed.data;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewsFeedUrgentMessage.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/brics/newsfeed/data/NewsFeedUrgentMessage;", "", "title", "", ExtendedNewsfeedRow.BODY, "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBody", "getId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NewsFeedUrgentMessage {
    private final String body;
    private final String id;
    private final String title;

    public NewsFeedUrgentMessage(String title, String body, String id) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(id, "id");
        this.title = title;
        this.body = body;
        this.id = id;
    }

    public static /* synthetic */ NewsFeedUrgentMessage copy$default(NewsFeedUrgentMessage newsFeedUrgentMessage, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = newsFeedUrgentMessage.title;
        }
        if ((i2 & 2) != 0) {
            str2 = newsFeedUrgentMessage.body;
        }
        if ((i2 & 4) != 0) {
            str3 = newsFeedUrgentMessage.id;
        }
        return newsFeedUrgentMessage.copy(str, str2, str3);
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
    public final String getId() {
        return this.id;
    }

    public final NewsFeedUrgentMessage copy(String title, String body, String id) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(id, "id");
        return new NewsFeedUrgentMessage(title, body, id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewsFeedUrgentMessage)) {
            return false;
        }
        NewsFeedUrgentMessage newsFeedUrgentMessage = (NewsFeedUrgentMessage) other;
        return Intrinsics.areEqual(this.title, newsFeedUrgentMessage.title) && Intrinsics.areEqual(this.body, newsFeedUrgentMessage.body) && Intrinsics.areEqual(this.id, newsFeedUrgentMessage.id);
    }

    public final String getBody() {
        return this.body;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.id.hashCode() + c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.body);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.body;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("NewsFeedUrgentMessage(title=", str, ", body=", str2, ", id="), this.id, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
