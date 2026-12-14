package com.amazon.rabbit.lmp.earnings.presentation.earningslist.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EarningsHomePageInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageViewState;", "", "<init>", "()V", "earningsHomePageData", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageData;", "getEarningsHomePageData", "()Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageData;", "AddEarningsData", "DataLoadFailed", "DisplayLoader", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageViewState$AddEarningsData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageViewState$DataLoadFailed;", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageViewState$DisplayLoader;", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EarningsHomePageViewState {

    /* JADX INFO: compiled from: EarningsHomePageInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageViewState$AddEarningsData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageViewState;", "earningsHomePageData", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageData;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageData;)V", "getEarningsHomePageData", "()Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AddEarningsData extends EarningsHomePageViewState {
        private final EarningsHomePageData earningsHomePageData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddEarningsData(EarningsHomePageData earningsHomePageData) {
            super(null);
            Intrinsics.checkNotNullParameter(earningsHomePageData, "earningsHomePageData");
            this.earningsHomePageData = earningsHomePageData;
        }

        public static /* synthetic */ AddEarningsData copy$default(AddEarningsData addEarningsData, EarningsHomePageData earningsHomePageData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                earningsHomePageData = addEarningsData.earningsHomePageData;
            }
            return addEarningsData.copy(earningsHomePageData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EarningsHomePageData getEarningsHomePageData() {
            return this.earningsHomePageData;
        }

        public final AddEarningsData copy(EarningsHomePageData earningsHomePageData) {
            Intrinsics.checkNotNullParameter(earningsHomePageData, "earningsHomePageData");
            return new AddEarningsData(earningsHomePageData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddEarningsData) && Intrinsics.areEqual(this.earningsHomePageData, ((AddEarningsData) other).earningsHomePageData);
        }

        @Override // com.amazon.rabbit.lmp.earnings.presentation.earningslist.bric.EarningsHomePageViewState
        public EarningsHomePageData getEarningsHomePageData() {
            return this.earningsHomePageData;
        }

        public int hashCode() {
            return this.earningsHomePageData.hashCode();
        }

        public String toString() {
            return "AddEarningsData(earningsHomePageData=" + this.earningsHomePageData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EarningsHomePageInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageViewState$DataLoadFailed;", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageViewState;", "earningsHomePageData", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageData;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageData;)V", "getEarningsHomePageData", "()Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DataLoadFailed extends EarningsHomePageViewState {
        private final EarningsHomePageData earningsHomePageData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DataLoadFailed(EarningsHomePageData earningsHomePageData) {
            super(null);
            Intrinsics.checkNotNullParameter(earningsHomePageData, "earningsHomePageData");
            this.earningsHomePageData = earningsHomePageData;
        }

        public static /* synthetic */ DataLoadFailed copy$default(DataLoadFailed dataLoadFailed, EarningsHomePageData earningsHomePageData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                earningsHomePageData = dataLoadFailed.earningsHomePageData;
            }
            return dataLoadFailed.copy(earningsHomePageData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EarningsHomePageData getEarningsHomePageData() {
            return this.earningsHomePageData;
        }

        public final DataLoadFailed copy(EarningsHomePageData earningsHomePageData) {
            Intrinsics.checkNotNullParameter(earningsHomePageData, "earningsHomePageData");
            return new DataLoadFailed(earningsHomePageData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DataLoadFailed) && Intrinsics.areEqual(this.earningsHomePageData, ((DataLoadFailed) other).earningsHomePageData);
        }

        @Override // com.amazon.rabbit.lmp.earnings.presentation.earningslist.bric.EarningsHomePageViewState
        public EarningsHomePageData getEarningsHomePageData() {
            return this.earningsHomePageData;
        }

        public int hashCode() {
            return this.earningsHomePageData.hashCode();
        }

        public String toString() {
            return "DataLoadFailed(earningsHomePageData=" + this.earningsHomePageData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EarningsHomePageInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageViewState$DisplayLoader;", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageViewState;", "earningsHomePageData", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageData;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageData;)V", "getEarningsHomePageData", "()Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayLoader extends EarningsHomePageViewState {
        private final EarningsHomePageData earningsHomePageData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayLoader(EarningsHomePageData earningsHomePageData) {
            super(null);
            Intrinsics.checkNotNullParameter(earningsHomePageData, "earningsHomePageData");
            this.earningsHomePageData = earningsHomePageData;
        }

        public static /* synthetic */ DisplayLoader copy$default(DisplayLoader displayLoader, EarningsHomePageData earningsHomePageData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                earningsHomePageData = displayLoader.earningsHomePageData;
            }
            return displayLoader.copy(earningsHomePageData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EarningsHomePageData getEarningsHomePageData() {
            return this.earningsHomePageData;
        }

        public final DisplayLoader copy(EarningsHomePageData earningsHomePageData) {
            Intrinsics.checkNotNullParameter(earningsHomePageData, "earningsHomePageData");
            return new DisplayLoader(earningsHomePageData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayLoader) && Intrinsics.areEqual(this.earningsHomePageData, ((DisplayLoader) other).earningsHomePageData);
        }

        @Override // com.amazon.rabbit.lmp.earnings.presentation.earningslist.bric.EarningsHomePageViewState
        public EarningsHomePageData getEarningsHomePageData() {
            return this.earningsHomePageData;
        }

        public int hashCode() {
            return this.earningsHomePageData.hashCode();
        }

        public String toString() {
            return "DisplayLoader(earningsHomePageData=" + this.earningsHomePageData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private EarningsHomePageViewState() {
    }

    public /* synthetic */ EarningsHomePageViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract EarningsHomePageData getEarningsHomePageData();
}
