package com.amazon.rabbit.lasthundredyards.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Parcel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelState;", "", "<init>", "()V", "Pending", "Reattemptable", "Successful", "Failed", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelState$Failed;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelState$Pending;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelState$Reattemptable;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelState$Successful;", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ParcelState {

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelState$Failed;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelState;", "isMissing", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failed extends ParcelState {
        private final boolean isMissing;

        public Failed(boolean z2) {
            super(null);
            this.isMissing = z2;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = failed.isMissing;
            }
            return failed.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsMissing() {
            return this.isMissing;
        }

        public final Failed copy(boolean isMissing) {
            return new Failed(isMissing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && this.isMissing == ((Failed) other).isMissing;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isMissing);
        }

        public final boolean isMissing() {
            return this.isMissing;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Failed(isMissing=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isMissing);
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelState$Pending;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelState;", "isReattempt", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Pending extends ParcelState {
        private final boolean isReattempt;

        public Pending() {
            this(false, 1, null);
        }

        public Pending(boolean z2) {
            super(null);
            this.isReattempt = z2;
        }

        public /* synthetic */ Pending(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z2);
        }

        public static /* synthetic */ Pending copy$default(Pending pending, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = pending.isReattempt;
            }
            return pending.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsReattempt() {
            return this.isReattempt;
        }

        public final Pending copy(boolean isReattempt) {
            return new Pending(isReattempt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Pending) && this.isReattempt == ((Pending) other).isReattempt;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isReattempt);
        }

        public final boolean isReattempt() {
            return this.isReattempt;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Pending(isReattempt=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isReattempt);
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelState$Reattemptable;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelState;", "isMissing", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Reattemptable extends ParcelState {
        private final boolean isMissing;

        public Reattemptable(boolean z2) {
            super(null);
            this.isMissing = z2;
        }

        public static /* synthetic */ Reattemptable copy$default(Reattemptable reattemptable, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = reattemptable.isMissing;
            }
            return reattemptable.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsMissing() {
            return this.isMissing;
        }

        public final Reattemptable copy(boolean isMissing) {
            return new Reattemptable(isMissing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Reattemptable) && this.isMissing == ((Reattemptable) other).isMissing;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isMissing);
        }

        public final boolean isMissing() {
            return this.isMissing;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Reattemptable(isMissing=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isMissing);
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelState$Successful;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelState;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Successful extends ParcelState {
        public static final Successful INSTANCE = new Successful();

        private Successful() {
            super(null);
        }
    }

    private ParcelState() {
    }

    public /* synthetic */ ParcelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
