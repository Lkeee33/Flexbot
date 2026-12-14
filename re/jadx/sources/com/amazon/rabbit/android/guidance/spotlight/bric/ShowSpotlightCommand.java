package com.amazon.rabbit.android.guidance.spotlight.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.SpotlightGuidanceStatusEventContent;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowSpotlightInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightCommand;", "", "<init>", "()V", "SpotlightResultMap", "Complete", "Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightCommand$Complete;", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ShowSpotlightCommand {

    /* JADX INFO: compiled from: ShowSpotlightInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightCommand$Complete;", "Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightCommand;", "result", "Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightCommand$SpotlightResultMap;", "<init>", "(Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightCommand$SpotlightResultMap;)V", "getResult", "()Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightCommand$SpotlightResultMap;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ShowSpotlightCommand {
        private final SpotlightResultMap result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(SpotlightResultMap result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, SpotlightResultMap spotlightResultMap, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                spotlightResultMap = complete.result;
            }
            return complete.copy(spotlightResultMap);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SpotlightResultMap getResult() {
            return this.result;
        }

        public final Complete copy(SpotlightResultMap result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final SpotlightResultMap getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ShowSpotlightInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J%\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003JU\u0010\u000f\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0004HÖ\u0081\u0004R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR-\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightCommand$SpotlightResultMap;", "", "spotlightCompletions", "Ljava/util/HashMap;", "", "Lcom/amazon/rabbit/instruction/client/kotlin/SpotlightGuidanceStatusEventContent$Status;", "Lkotlin/collections/HashMap;", "spotlightCompletionsByIndex", "<init>", "(Ljava/util/HashMap;Ljava/util/HashMap;)V", "getSpotlightCompletions", "()Ljava/util/HashMap;", "getSpotlightCompletionsByIndex", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SpotlightResultMap {
        private final HashMap<String, SpotlightGuidanceStatusEventContent.Status> spotlightCompletions;
        private final HashMap<String, SpotlightGuidanceStatusEventContent.Status> spotlightCompletionsByIndex;

        public SpotlightResultMap(HashMap<String, SpotlightGuidanceStatusEventContent.Status> spotlightCompletions, HashMap<String, SpotlightGuidanceStatusEventContent.Status> spotlightCompletionsByIndex) {
            Intrinsics.checkNotNullParameter(spotlightCompletions, "spotlightCompletions");
            Intrinsics.checkNotNullParameter(spotlightCompletionsByIndex, "spotlightCompletionsByIndex");
            this.spotlightCompletions = spotlightCompletions;
            this.spotlightCompletionsByIndex = spotlightCompletionsByIndex;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SpotlightResultMap copy$default(SpotlightResultMap spotlightResultMap, HashMap map, HashMap map2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                map = spotlightResultMap.spotlightCompletions;
            }
            if ((i2 & 2) != 0) {
                map2 = spotlightResultMap.spotlightCompletionsByIndex;
            }
            return spotlightResultMap.copy(map, map2);
        }

        public final HashMap<String, SpotlightGuidanceStatusEventContent.Status> component1() {
            return this.spotlightCompletions;
        }

        public final HashMap<String, SpotlightGuidanceStatusEventContent.Status> component2() {
            return this.spotlightCompletionsByIndex;
        }

        public final SpotlightResultMap copy(HashMap<String, SpotlightGuidanceStatusEventContent.Status> spotlightCompletions, HashMap<String, SpotlightGuidanceStatusEventContent.Status> spotlightCompletionsByIndex) {
            Intrinsics.checkNotNullParameter(spotlightCompletions, "spotlightCompletions");
            Intrinsics.checkNotNullParameter(spotlightCompletionsByIndex, "spotlightCompletionsByIndex");
            return new SpotlightResultMap(spotlightCompletions, spotlightCompletionsByIndex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpotlightResultMap)) {
                return false;
            }
            SpotlightResultMap spotlightResultMap = (SpotlightResultMap) other;
            return Intrinsics.areEqual(this.spotlightCompletions, spotlightResultMap.spotlightCompletions) && Intrinsics.areEqual(this.spotlightCompletionsByIndex, spotlightResultMap.spotlightCompletionsByIndex);
        }

        public final HashMap<String, SpotlightGuidanceStatusEventContent.Status> getSpotlightCompletions() {
            return this.spotlightCompletions;
        }

        public final HashMap<String, SpotlightGuidanceStatusEventContent.Status> getSpotlightCompletionsByIndex() {
            return this.spotlightCompletionsByIndex;
        }

        public int hashCode() {
            return this.spotlightCompletionsByIndex.hashCode() + (this.spotlightCompletions.hashCode() * 31);
        }

        public String toString() {
            return "SpotlightResultMap(spotlightCompletions=" + this.spotlightCompletions + ", spotlightCompletionsByIndex=" + this.spotlightCompletionsByIndex + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ShowSpotlightCommand() {
    }

    public /* synthetic */ ShowSpotlightCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
