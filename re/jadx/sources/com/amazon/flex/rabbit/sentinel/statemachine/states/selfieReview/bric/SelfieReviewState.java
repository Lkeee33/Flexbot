package com.amazon.flex.rabbit.sentinel.statemachine.states.selfieReview.bric;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfieReviewInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewState;", "", "<init>", "()V", "contract", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewContract;", "getContract", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewContract;", "ConfirmingSelfie", "Done", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewState$ConfirmingSelfie;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewState$Done;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelfieReviewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SelfieReviewInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewState$ConfirmingSelfie;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewState;", "contract", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewContract;", "formattedBitmap", "Landroid/graphics/Bitmap;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewContract;Landroid/graphics/Bitmap;)V", "getContract", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewContract;", "getFormattedBitmap", "()Landroid/graphics/Bitmap;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ConfirmingSelfie extends SelfieReviewState {
        public static final int $stable = 8;
        private final SelfieReviewContract contract;
        private final Bitmap formattedBitmap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConfirmingSelfie(SelfieReviewContract contract, Bitmap bitmap) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
            this.formattedBitmap = bitmap;
        }

        public static /* synthetic */ ConfirmingSelfie copy$default(ConfirmingSelfie confirmingSelfie, SelfieReviewContract selfieReviewContract, Bitmap bitmap, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selfieReviewContract = confirmingSelfie.contract;
            }
            if ((i2 & 2) != 0) {
                bitmap = confirmingSelfie.formattedBitmap;
            }
            return confirmingSelfie.copy(selfieReviewContract, bitmap);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SelfieReviewContract getContract() {
            return this.contract;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Bitmap getFormattedBitmap() {
            return this.formattedBitmap;
        }

        public final ConfirmingSelfie copy(SelfieReviewContract contract, Bitmap formattedBitmap) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new ConfirmingSelfie(contract, formattedBitmap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConfirmingSelfie)) {
                return false;
            }
            ConfirmingSelfie confirmingSelfie = (ConfirmingSelfie) other;
            return Intrinsics.areEqual(this.contract, confirmingSelfie.contract) && Intrinsics.areEqual(this.formattedBitmap, confirmingSelfie.formattedBitmap);
        }

        @Override // com.amazon.flex.rabbit.sentinel.statemachine.states.selfieReview.bric.SelfieReviewState
        public SelfieReviewContract getContract() {
            return this.contract;
        }

        public final Bitmap getFormattedBitmap() {
            return this.formattedBitmap;
        }

        public int hashCode() {
            int iHashCode = this.contract.hashCode() * 31;
            Bitmap bitmap = this.formattedBitmap;
            return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
        }

        public String toString() {
            return "ConfirmingSelfie(contract=" + this.contract + ", formattedBitmap=" + this.formattedBitmap + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SelfieReviewInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewState$Done;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewState;", "contract", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewContract;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewContract;)V", "getContract", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Done extends SelfieReviewState {
        public static final int $stable = 8;
        private final SelfieReviewContract contract;

        /* JADX WARN: Multi-variable type inference failed */
        public Done() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Done(SelfieReviewContract selfieReviewContract) {
            super(null);
            this.contract = selfieReviewContract;
        }

        public /* synthetic */ Done(SelfieReviewContract selfieReviewContract, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : selfieReviewContract);
        }

        public static /* synthetic */ Done copy$default(Done done, SelfieReviewContract selfieReviewContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selfieReviewContract = done.contract;
            }
            return done.copy(selfieReviewContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SelfieReviewContract getContract() {
            return this.contract;
        }

        public final Done copy(SelfieReviewContract contract) {
            return new Done(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Done) && Intrinsics.areEqual(this.contract, ((Done) other).contract);
        }

        @Override // com.amazon.flex.rabbit.sentinel.statemachine.states.selfieReview.bric.SelfieReviewState
        public SelfieReviewContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            SelfieReviewContract selfieReviewContract = this.contract;
            if (selfieReviewContract == null) {
                return 0;
            }
            return selfieReviewContract.hashCode();
        }

        public String toString() {
            return "Done(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private SelfieReviewState() {
    }

    public /* synthetic */ SelfieReviewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract SelfieReviewContract getContract();
}
