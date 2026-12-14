package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GoToLocation.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001$B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u001f\u001a\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010!H\u0096\u0082\u0004J\n\u0010\"\u001a\u00020#H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\r¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/GoToLocation;", "Lcom/amazon/rabbit/instruction/client/kotlin/InstructionTypeData;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/GoToLocation$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/GoToLocation$Builder;)V", "followTurnByTurn", "Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn;", "getFollowTurnByTurn", "()Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn;", "headerText", "", "getHeaderText", "()Ljava/lang/String;", "addressTitle", "getAddressTitle", "addressLine1", "getAddressLine1", "addressLine2", "getAddressLine2", "timeWindow", "Lcom/amazon/rabbit/instruction/client/kotlin/TimeWindow;", "getTimeWindow", "()Lcom/amazon/rabbit/instruction/client/kotlin/TimeWindow;", "canSkipTravel", "", "getCanSkipTravel", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "drivingInstructions", "getDrivingInstructions", "equals", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GoToLocation extends InstructionTypeData {
    private final String addressLine1;
    private final String addressLine2;
    private final String addressTitle;
    private final Boolean canSkipTravel;
    private final String drivingInstructions;
    private final FollowTurnByTurn followTurnByTurn;
    private final String headerText;
    private final TimeWindow timeWindow;

    /* JADX INFO: compiled from: GoToLocation.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010)\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0005J\u0010\u0010*\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010+\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010,\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010-\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010.\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\u001aJ\u0015\u0010/\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010 ¢\u0006\u0002\u00100J\u0010\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u000bJ\u0006\u00102\u001a\u000203R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u0004\u0018\u00010 X\u0080\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010&\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\r\"\u0004\b(\u0010\u000f¨\u00064"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/GoToLocation$Builder;", "", "<init>", "()V", "internalfollowTurnByTurn", "Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn;", "getInternalfollowTurnByTurn$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn;", "setInternalfollowTurnByTurn$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn;)V", "internaladdressTitle", "", "getInternaladdressTitle$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaladdressTitle$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internaladdressLine1", "getInternaladdressLine1$RabbitInstructionServiceClient_Kotlin_release", "setInternaladdressLine1$RabbitInstructionServiceClient_Kotlin_release", "internaladdressLine2", "getInternaladdressLine2$RabbitInstructionServiceClient_Kotlin_release", "setInternaladdressLine2$RabbitInstructionServiceClient_Kotlin_release", "internalheaderText", "getInternalheaderText$RabbitInstructionServiceClient_Kotlin_release", "setInternalheaderText$RabbitInstructionServiceClient_Kotlin_release", "internaltimeWindow", "Lcom/amazon/rabbit/instruction/client/kotlin/TimeWindow;", "getInternaltimeWindow$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/TimeWindow;", "setInternaltimeWindow$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/TimeWindow;)V", "internalcanSkipTravel", "", "getInternalcanSkipTravel$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalcanSkipTravel$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "internaldrivingInstructions", "getInternaldrivingInstructions$RabbitInstructionServiceClient_Kotlin_release", "setInternaldrivingInstructions$RabbitInstructionServiceClient_Kotlin_release", "followTurnByTurn", "addressTitle", "addressLine1", "addressLine2", "headerText", "timeWindow", "canSkipTravel", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/GoToLocation$Builder;", "drivingInstructions", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/GoToLocation;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internaladdressLine1;
        private String internaladdressLine2;
        private String internaladdressTitle;
        private Boolean internalcanSkipTravel;
        private String internaldrivingInstructions;
        private FollowTurnByTurn internalfollowTurnByTurn;
        private String internalheaderText;
        private TimeWindow internaltimeWindow;

        public final Builder addressLine1(String addressLine1) {
            this.internaladdressLine1 = addressLine1;
            return this;
        }

        public final Builder addressLine2(String addressLine2) {
            this.internaladdressLine2 = addressLine2;
            return this;
        }

        public final Builder addressTitle(String addressTitle) {
            this.internaladdressTitle = addressTitle;
            return this;
        }

        public final GoToLocation build() {
            return new GoToLocation(this, null);
        }

        public final Builder canSkipTravel(Boolean canSkipTravel) {
            this.internalcanSkipTravel = canSkipTravel;
            return this;
        }

        public final Builder drivingInstructions(String drivingInstructions) {
            this.internaldrivingInstructions = drivingInstructions;
            return this;
        }

        public final Builder followTurnByTurn(FollowTurnByTurn followTurnByTurn) {
            this.internalfollowTurnByTurn = followTurnByTurn;
            return this;
        }

        /* JADX INFO: renamed from: getInternaladdressLine1$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaladdressLine1() {
            return this.internaladdressLine1;
        }

        /* JADX INFO: renamed from: getInternaladdressLine2$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaladdressLine2() {
            return this.internaladdressLine2;
        }

        /* JADX INFO: renamed from: getInternaladdressTitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaladdressTitle() {
            return this.internaladdressTitle;
        }

        /* JADX INFO: renamed from: getInternalcanSkipTravel$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalcanSkipTravel() {
            return this.internalcanSkipTravel;
        }

        /* JADX INFO: renamed from: getInternaldrivingInstructions$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldrivingInstructions() {
            return this.internaldrivingInstructions;
        }

        /* JADX INFO: renamed from: getInternalfollowTurnByTurn$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final FollowTurnByTurn getInternalfollowTurnByTurn() {
            return this.internalfollowTurnByTurn;
        }

        /* JADX INFO: renamed from: getInternalheaderText$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalheaderText() {
            return this.internalheaderText;
        }

        /* JADX INFO: renamed from: getInternaltimeWindow$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final TimeWindow getInternaltimeWindow() {
            return this.internaltimeWindow;
        }

        public final Builder headerText(String headerText) {
            this.internalheaderText = headerText;
            return this;
        }

        public final void setInternaladdressLine1$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaladdressLine1 = str;
        }

        public final void setInternaladdressLine2$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaladdressLine2 = str;
        }

        public final void setInternaladdressTitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaladdressTitle = str;
        }

        public final void setInternalcanSkipTravel$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalcanSkipTravel = bool;
        }

        public final void setInternaldrivingInstructions$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldrivingInstructions = str;
        }

        public final void setInternalfollowTurnByTurn$RabbitInstructionServiceClient_Kotlin_release(FollowTurnByTurn followTurnByTurn) {
            this.internalfollowTurnByTurn = followTurnByTurn;
        }

        public final void setInternalheaderText$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalheaderText = str;
        }

        public final void setInternaltimeWindow$RabbitInstructionServiceClient_Kotlin_release(TimeWindow timeWindow) {
            this.internaltimeWindow = timeWindow;
        }

        public final Builder timeWindow(TimeWindow timeWindow) {
            this.internaltimeWindow = timeWindow;
            return this;
        }
    }

    private GoToLocation(Builder builder) {
        FollowTurnByTurn internalfollowTurnByTurn = builder.getInternalfollowTurnByTurn();
        Intrinsics.checkNotNull(internalfollowTurnByTurn);
        this.followTurnByTurn = internalfollowTurnByTurn;
        String internalheaderText = builder.getInternalheaderText();
        Intrinsics.checkNotNull(internalheaderText);
        this.headerText = internalheaderText;
        this.addressTitle = builder.getInternaladdressTitle();
        this.addressLine1 = builder.getInternaladdressLine1();
        this.addressLine2 = builder.getInternaladdressLine2();
        this.timeWindow = builder.getInternaltimeWindow();
        this.canSkipTravel = builder.getInternalcanSkipTravel();
        this.drivingInstructions = builder.getInternaldrivingInstructions();
    }

    public /* synthetic */ GoToLocation(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, GoToLocation.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.GoToLocation");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((GoToLocation) other).hashCode()));
    }

    public final String getAddressLine1() {
        return this.addressLine1;
    }

    public final String getAddressLine2() {
        return this.addressLine2;
    }

    public final String getAddressTitle() {
        return this.addressTitle;
    }

    public final Boolean getCanSkipTravel() {
        return this.canSkipTravel;
    }

    public final String getDrivingInstructions() {
        return this.drivingInstructions;
    }

    public final FollowTurnByTurn getFollowTurnByTurn() {
        return this.followTurnByTurn;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public final TimeWindow getTimeWindow() {
        return this.timeWindow;
    }

    public int hashCode() {
        int iHashCode = this.followTurnByTurn.toString().hashCode() * 31;
        String str = this.addressTitle;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.addressLine1;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.addressLine2;
        int iM = c$$ExternalSyntheticOutline0.m((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.headerText);
        TimeWindow timeWindow = this.timeWindow;
        String string = timeWindow != null ? timeWindow.toString() : null;
        int iHashCode4 = (iM + (string != null ? string.hashCode() : 0)) * 31;
        Boolean bool = this.canSkipTravel;
        int iHashCode5 = (iHashCode4 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        String str4 = this.drivingInstructions;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }
}
