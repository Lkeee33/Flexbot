package com.amazon.rabbit.activityhub.challengesV2.widget;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.objectives.ObjectiveType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChallengesV2WidgetInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2Event;", "", "<init>", "()V", "ChallengesV2DetailsClicked", "ChallengesV2Clicked", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2Event$ChallengesV2Clicked;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2Event$ChallengesV2DetailsClicked;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ChallengesV2Event {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ChallengesV2WidgetInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2Event$ChallengesV2Clicked;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2Event;", "id", "", "objectiveType", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "cellType", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2CellType;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2CellType;)V", "getId", "()Ljava/lang/String;", "getObjectiveType", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "getCellType", "()Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2CellType;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ChallengesV2Clicked extends ChallengesV2Event {
        public static final int $stable = 0;
        private final ChallengesV2CellType cellType;
        private final String id;
        private final ObjectiveType objectiveType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChallengesV2Clicked(String id, ObjectiveType objectiveType, ChallengesV2CellType cellType) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(objectiveType, "objectiveType");
            Intrinsics.checkNotNullParameter(cellType, "cellType");
            this.id = id;
            this.objectiveType = objectiveType;
            this.cellType = cellType;
        }

        public static /* synthetic */ ChallengesV2Clicked copy$default(ChallengesV2Clicked challengesV2Clicked, String str, ObjectiveType objectiveType, ChallengesV2CellType challengesV2CellType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = challengesV2Clicked.id;
            }
            if ((i2 & 2) != 0) {
                objectiveType = challengesV2Clicked.objectiveType;
            }
            if ((i2 & 4) != 0) {
                challengesV2CellType = challengesV2Clicked.cellType;
            }
            return challengesV2Clicked.copy(str, objectiveType, challengesV2CellType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ObjectiveType getObjectiveType() {
            return this.objectiveType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ChallengesV2CellType getCellType() {
            return this.cellType;
        }

        public final ChallengesV2Clicked copy(String id, ObjectiveType objectiveType, ChallengesV2CellType cellType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(objectiveType, "objectiveType");
            Intrinsics.checkNotNullParameter(cellType, "cellType");
            return new ChallengesV2Clicked(id, objectiveType, cellType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChallengesV2Clicked)) {
                return false;
            }
            ChallengesV2Clicked challengesV2Clicked = (ChallengesV2Clicked) other;
            return Intrinsics.areEqual(this.id, challengesV2Clicked.id) && this.objectiveType == challengesV2Clicked.objectiveType && this.cellType == challengesV2Clicked.cellType;
        }

        public final ChallengesV2CellType getCellType() {
            return this.cellType;
        }

        public final String getId() {
            return this.id;
        }

        public final ObjectiveType getObjectiveType() {
            return this.objectiveType;
        }

        public int hashCode() {
            return this.cellType.hashCode() + ((this.objectiveType.hashCode() + (this.id.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "ChallengesV2Clicked(id=" + this.id + ", objectiveType=" + this.objectiveType + ", cellType=" + this.cellType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ChallengesV2WidgetInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2Event$ChallengesV2DetailsClicked;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2Event;", "<init>", "()V", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ChallengesV2DetailsClicked extends ChallengesV2Event {
        public static final int $stable = 0;
        public static final ChallengesV2DetailsClicked INSTANCE = new ChallengesV2DetailsClicked();

        private ChallengesV2DetailsClicked() {
            super(null);
        }
    }

    private ChallengesV2Event() {
    }

    public /* synthetic */ ChallengesV2Event(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
