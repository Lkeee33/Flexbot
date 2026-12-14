package com.amazon.rabbit.android.onroad.presentation.itemselectionlist;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemSelectionListInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent;", "", "<init>", "()V", "OnScreenLaunched", "OnSearchTextChanged", "OnAllItemsSelected", "OnConfirmButtonPressed", "OnCheckboxToggled", "Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent$OnAllItemsSelected;", "Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent$OnCheckboxToggled;", "Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent$OnConfirmButtonPressed;", "Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent$OnScreenLaunched;", "Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent$OnSearchTextChanged;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ItemSelectionEvent {

    /* JADX INFO: compiled from: ItemSelectionListInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent$OnAllItemsSelected;", "Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnAllItemsSelected extends ItemSelectionEvent {
        public static final OnAllItemsSelected INSTANCE = new OnAllItemsSelected();

        private OnAllItemsSelected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ItemSelectionListInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent$OnCheckboxToggled;", "Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent;", "checkBoxId", "", "<init>", "(Ljava/lang/String;)V", "getCheckBoxId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnCheckboxToggled extends ItemSelectionEvent {
        private final String checkBoxId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnCheckboxToggled(String checkBoxId) {
            super(null);
            Intrinsics.checkNotNullParameter(checkBoxId, "checkBoxId");
            this.checkBoxId = checkBoxId;
        }

        public static /* synthetic */ OnCheckboxToggled copy$default(OnCheckboxToggled onCheckboxToggled, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = onCheckboxToggled.checkBoxId;
            }
            return onCheckboxToggled.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCheckBoxId() {
            return this.checkBoxId;
        }

        public final OnCheckboxToggled copy(String checkBoxId) {
            Intrinsics.checkNotNullParameter(checkBoxId, "checkBoxId");
            return new OnCheckboxToggled(checkBoxId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnCheckboxToggled) && Intrinsics.areEqual(this.checkBoxId, ((OnCheckboxToggled) other).checkBoxId);
        }

        public final String getCheckBoxId() {
            return this.checkBoxId;
        }

        public int hashCode() {
            return this.checkBoxId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("OnCheckboxToggled(checkBoxId=", this.checkBoxId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ItemSelectionListInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent$OnConfirmButtonPressed;", "Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnConfirmButtonPressed extends ItemSelectionEvent {
        public static final OnConfirmButtonPressed INSTANCE = new OnConfirmButtonPressed();

        private OnConfirmButtonPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ItemSelectionListInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent$OnScreenLaunched;", "Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnScreenLaunched extends ItemSelectionEvent {
        public static final OnScreenLaunched INSTANCE = new OnScreenLaunched();

        private OnScreenLaunched() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ItemSelectionListInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent$OnSearchTextChanged;", "Lcom/amazon/rabbit/android/onroad/presentation/itemselectionlist/ItemSelectionEvent;", "searchText", "", "<init>", "(Ljava/lang/String;)V", "getSearchText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnSearchTextChanged extends ItemSelectionEvent {
        private final String searchText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnSearchTextChanged(String searchText) {
            super(null);
            Intrinsics.checkNotNullParameter(searchText, "searchText");
            this.searchText = searchText;
        }

        public static /* synthetic */ OnSearchTextChanged copy$default(OnSearchTextChanged onSearchTextChanged, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = onSearchTextChanged.searchText;
            }
            return onSearchTextChanged.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSearchText() {
            return this.searchText;
        }

        public final OnSearchTextChanged copy(String searchText) {
            Intrinsics.checkNotNullParameter(searchText, "searchText");
            return new OnSearchTextChanged(searchText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnSearchTextChanged) && Intrinsics.areEqual(this.searchText, ((OnSearchTextChanged) other).searchText);
        }

        public final String getSearchText() {
            return this.searchText;
        }

        public int hashCode() {
            return this.searchText.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("OnSearchTextChanged(searchText=", this.searchText, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ItemSelectionEvent() {
    }

    public /* synthetic */ ItemSelectionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
