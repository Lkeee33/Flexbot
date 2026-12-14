package com.amazon.rabbit.activityhub.standingsV3.details.workhistory;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkHistoryGraphViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001e\u001f B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0016\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J8\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001¢\u0006\u0002\u0010\u001bJ\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState;", "", "minPosition", "", "buckets", "", "Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryBucket;", "nodes", "Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryNode;", "<init>", "(I[Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryBucket;[Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryNode;)V", "getMinPosition", "()I", "getBuckets", "()[Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryBucket;", "[Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryBucket;", "getNodes", "()[Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryNode;", "[Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryNode;", "equals", "", "other", "hashCode", "component1", "component2", "component3", "copy", "(I[Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryBucket;[Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryNode;)Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState;", "toString", "", "WorkHistoryBucket", "WorkHistoryEntry", "WorkHistoryNode", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkHistoryGraphViewState {
    public static final int $stable = 8;
    private final WorkHistoryBucket[] buckets;
    private final int minPosition;
    private final WorkHistoryNode[] nodes;

    /* JADX INFO: compiled from: WorkHistoryGraphViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryBucket;", "", "standingName", "", "upperBound", "", "<init>", "(Ljava/lang/String;I)V", "getStandingName", "()Ljava/lang/String;", "getUpperBound", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WorkHistoryBucket {
        public static final int $stable = 0;
        private final String standingName;
        private final int upperBound;

        public WorkHistoryBucket(String standingName, int i2) {
            Intrinsics.checkNotNullParameter(standingName, "standingName");
            this.standingName = standingName;
            this.upperBound = i2;
        }

        public static /* synthetic */ WorkHistoryBucket copy$default(WorkHistoryBucket workHistoryBucket, String str, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = workHistoryBucket.standingName;
            }
            if ((i3 & 2) != 0) {
                i2 = workHistoryBucket.upperBound;
            }
            return workHistoryBucket.copy(str, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStandingName() {
            return this.standingName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getUpperBound() {
            return this.upperBound;
        }

        public final WorkHistoryBucket copy(String standingName, int upperBound) {
            Intrinsics.checkNotNullParameter(standingName, "standingName");
            return new WorkHistoryBucket(standingName, upperBound);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WorkHistoryBucket)) {
                return false;
            }
            WorkHistoryBucket workHistoryBucket = (WorkHistoryBucket) other;
            return Intrinsics.areEqual(this.standingName, workHistoryBucket.standingName) && this.upperBound == workHistoryBucket.upperBound;
        }

        public final String getStandingName() {
            return this.standingName;
        }

        public final int getUpperBound() {
            return this.upperBound;
        }

        public int hashCode() {
            return Integer.hashCode(this.upperBound) + (this.standingName.hashCode() * 31);
        }

        public String toString() {
            return AudioConfigUtil$$ExternalSyntheticOutline0.m(this.upperBound, "WorkHistoryBucket(standingName=", this.standingName, ", upperBound=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WorkHistoryGraphViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryEntry;", "", "isStandingsIncrease", "", "message", "", "messageKey", "link", "categoryId", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "getMessage", "()Ljava/lang/String;", "getMessageKey", "getLink", "getCategoryId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WorkHistoryEntry {
        public static final int $stable = 0;
        private final String categoryId;
        private final boolean isStandingsIncrease;
        private final String link;
        private final String message;
        private final String messageKey;

        public WorkHistoryEntry(boolean z2, String message, String messageKey, String link, String str) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(messageKey, "messageKey");
            Intrinsics.checkNotNullParameter(link, "link");
            this.isStandingsIncrease = z2;
            this.message = message;
            this.messageKey = messageKey;
            this.link = link;
            this.categoryId = str;
        }

        public static /* synthetic */ WorkHistoryEntry copy$default(WorkHistoryEntry workHistoryEntry, boolean z2, String str, String str2, String str3, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = workHistoryEntry.isStandingsIncrease;
            }
            if ((i2 & 2) != 0) {
                str = workHistoryEntry.message;
            }
            if ((i2 & 4) != 0) {
                str2 = workHistoryEntry.messageKey;
            }
            if ((i2 & 8) != 0) {
                str3 = workHistoryEntry.link;
            }
            if ((i2 & 16) != 0) {
                str4 = workHistoryEntry.categoryId;
            }
            String str5 = str4;
            String str6 = str2;
            return workHistoryEntry.copy(z2, str, str6, str3, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsStandingsIncrease() {
            return this.isStandingsIncrease;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessageKey() {
            return this.messageKey;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCategoryId() {
            return this.categoryId;
        }

        public final WorkHistoryEntry copy(boolean isStandingsIncrease, String message, String messageKey, String link, String categoryId) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(messageKey, "messageKey");
            Intrinsics.checkNotNullParameter(link, "link");
            return new WorkHistoryEntry(isStandingsIncrease, message, messageKey, link, categoryId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WorkHistoryEntry)) {
                return false;
            }
            WorkHistoryEntry workHistoryEntry = (WorkHistoryEntry) other;
            return this.isStandingsIncrease == workHistoryEntry.isStandingsIncrease && Intrinsics.areEqual(this.message, workHistoryEntry.message) && Intrinsics.areEqual(this.messageKey, workHistoryEntry.messageKey) && Intrinsics.areEqual(this.link, workHistoryEntry.link) && Intrinsics.areEqual(this.categoryId, workHistoryEntry.categoryId);
        }

        public final String getCategoryId() {
            return this.categoryId;
        }

        public final String getLink() {
            return this.link;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getMessageKey() {
            return this.messageKey;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isStandingsIncrease) * 31, 31, this.message), 31, this.messageKey), 31, this.link);
            String str = this.categoryId;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public final boolean isStandingsIncrease() {
            return this.isStandingsIncrease;
        }

        public String toString() {
            boolean z2 = this.isStandingsIncrease;
            String str = this.message;
            String str2 = this.messageKey;
            String str3 = this.link;
            String str4 = this.categoryId;
            StringBuilder sbM = GraphLocation$$ExternalSyntheticOutline0.m("WorkHistoryEntry(isStandingsIncrease=", ", message=", str, ", messageKey=", z2);
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str2, ", link=", str3, ", categoryId=");
            return G$$ExternalSyntheticOutline0.m(sbM, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WorkHistoryGraphViewState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0004\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\fJ\u0006\u0010\u0018\u001a\u00020\u0019J\u0014\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u001c\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\n\u0010\u001f\u001a\u00020\u000bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryNode;", "", "standingPosition", "", "<init>", "(I)V", "entries", "", "Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryEntry;", "(I[Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryEntry;)V", "label", "", "(ILjava/lang/String;)V", "getStandingPosition", "()I", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "getEntries", "()[Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryEntry;", "setEntries", "([Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryEntry;)V", "[Lcom/amazon/rabbit/activityhub/standingsV3/details/workhistory/WorkHistoryGraphViewState$WorkHistoryEntry;", "hasContent", "", "equals", "other", "hashCode", "component1", "copy", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WorkHistoryNode {
        public static final int $stable = 8;
        private WorkHistoryEntry[] entries;
        private String label;
        private final int standingPosition;

        public WorkHistoryNode(int i2) {
            this.standingPosition = i2;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public WorkHistoryNode(int i2, String label) {
            this(i2);
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public WorkHistoryNode(int i2, WorkHistoryEntry[] entries) {
            this(i2);
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.entries = entries;
        }

        public static /* synthetic */ WorkHistoryNode copy$default(WorkHistoryNode workHistoryNode, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = workHistoryNode.standingPosition;
            }
            return workHistoryNode.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStandingPosition() {
            return this.standingPosition;
        }

        public final WorkHistoryNode copy(int standingPosition) {
            return new WorkHistoryNode(standingPosition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(WorkHistoryNode.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.activityhub.standingsV3.details.workhistory.WorkHistoryGraphViewState.WorkHistoryNode");
            WorkHistoryNode workHistoryNode = (WorkHistoryNode) other;
            if (this.standingPosition != workHistoryNode.standingPosition || !Intrinsics.areEqual(this.label, workHistoryNode.label)) {
                return false;
            }
            WorkHistoryEntry[] workHistoryEntryArr = this.entries;
            if (workHistoryEntryArr != null) {
                if (workHistoryNode.entries == null) {
                    return false;
                }
                Intrinsics.checkNotNull(workHistoryEntryArr);
                WorkHistoryEntry[] workHistoryEntryArr2 = workHistoryNode.entries;
                Intrinsics.checkNotNull(workHistoryEntryArr2);
                if (!Arrays.equals(workHistoryEntryArr, workHistoryEntryArr2)) {
                    return false;
                }
            } else if (workHistoryNode.entries != null) {
                return false;
            }
            return true;
        }

        public final WorkHistoryEntry[] getEntries() {
            return this.entries;
        }

        public final String getLabel() {
            return this.label;
        }

        public final int getStandingPosition() {
            return this.standingPosition;
        }

        public final boolean hasContent() {
            if (this.label == null) {
                WorkHistoryEntry[] workHistoryEntryArr = this.entries;
                if (workHistoryEntryArr != null) {
                    Intrinsics.checkNotNull(workHistoryEntryArr);
                    if (!(workHistoryEntryArr.length == 0)) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            int i2 = this.standingPosition * 31;
            String str = this.label;
            int iHashCode = (i2 + (str != null ? str.hashCode() : 0)) * 31;
            WorkHistoryEntry[] workHistoryEntryArr = this.entries;
            return iHashCode + (workHistoryEntryArr != null ? Arrays.hashCode(workHistoryEntryArr) : 0);
        }

        public final void setEntries(WorkHistoryEntry[] workHistoryEntryArr) {
            this.entries = workHistoryEntryArr;
        }

        public final void setLabel(String str) {
            this.label = str;
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.standingPosition, "WorkHistoryNode(standingPosition=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public WorkHistoryGraphViewState(int i2, WorkHistoryBucket[] buckets, WorkHistoryNode[] nodes) {
        Intrinsics.checkNotNullParameter(buckets, "buckets");
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.minPosition = i2;
        this.buckets = buckets;
        this.nodes = nodes;
    }

    public static /* synthetic */ WorkHistoryGraphViewState copy$default(WorkHistoryGraphViewState workHistoryGraphViewState, int i2, WorkHistoryBucket[] workHistoryBucketArr, WorkHistoryNode[] workHistoryNodeArr, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = workHistoryGraphViewState.minPosition;
        }
        if ((i3 & 2) != 0) {
            workHistoryBucketArr = workHistoryGraphViewState.buckets;
        }
        if ((i3 & 4) != 0) {
            workHistoryNodeArr = workHistoryGraphViewState.nodes;
        }
        return workHistoryGraphViewState.copy(i2, workHistoryBucketArr, workHistoryNodeArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMinPosition() {
        return this.minPosition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WorkHistoryBucket[] getBuckets() {
        return this.buckets;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WorkHistoryNode[] getNodes() {
        return this.nodes;
    }

    public final WorkHistoryGraphViewState copy(int minPosition, WorkHistoryBucket[] buckets, WorkHistoryNode[] nodes) {
        Intrinsics.checkNotNullParameter(buckets, "buckets");
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        return new WorkHistoryGraphViewState(minPosition, buckets, nodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(WorkHistoryGraphViewState.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.activityhub.standingsV3.details.workhistory.WorkHistoryGraphViewState");
        WorkHistoryGraphViewState workHistoryGraphViewState = (WorkHistoryGraphViewState) other;
        return this.minPosition == workHistoryGraphViewState.minPosition && Arrays.equals(this.buckets, workHistoryGraphViewState.buckets) && Arrays.equals(this.nodes, workHistoryGraphViewState.nodes);
    }

    public final WorkHistoryBucket[] getBuckets() {
        return this.buckets;
    }

    public final int getMinPosition() {
        return this.minPosition;
    }

    public final WorkHistoryNode[] getNodes() {
        return this.nodes;
    }

    public int hashCode() {
        return Arrays.hashCode(this.nodes) + ((Arrays.hashCode(this.buckets) + (this.minPosition * 31)) * 31);
    }

    public String toString() {
        int i2 = this.minPosition;
        String string = Arrays.toString(this.buckets);
        return G$$ExternalSyntheticOutline0.m(ReactInstance$$ExternalSyntheticLambda1.m(i2, "WorkHistoryGraphViewState(minPosition=", ", buckets=", string, ", nodes="), Arrays.toString(this.nodes), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
