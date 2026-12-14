package com.amazon.rabbit.android.presentation.selectsingleoption;

import com.amazon.meridian.alert.MeridianAlert;
import com.amazon.rabbit.android.delivery.R;
import com.amazon.rabbit.android.pod.selectsingleoption.UnableToTakePhotoConfig;
import com.amazon.rabbit.android.presentation.selectsingleoption.SelectSingleOption;
import com.amazon.rabbit.android.presentation.selectsingleoption.TextWithSubtextSelectSingleOption;
import com.amazon.rabbit.android.presentation.selectsingleoption.config.SelectSingleOptionConfig;
import com.amazon.rabbit.android.shared.resources.StringsProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectSingleOptionConfigType.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionConfigType;", "", "config", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/config/SelectSingleOptionConfig;", "<init>", "(Ljava/lang/String;ILcom/amazon/rabbit/android/presentation/selectsingleoption/config/SelectSingleOptionConfig;)V", "getConfig", "()Lcom/amazon/rabbit/android/presentation/selectsingleoption/config/SelectSingleOptionConfig;", "UNABLE_TO_TAKE_PHOTO", "UNABLE_TO_TAKE_EXCEPTION_PHOTO", "UNABLE_TO_TAKE_PICKUP_PHOTO", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SelectSingleOptionConfigType {
    UNABLE_TO_TAKE_PHOTO(UnableToTakePhotoConfig.INSTANCE),
    UNABLE_TO_TAKE_EXCEPTION_PHOTO(new SelectSingleOptionConfig() { // from class: com.amazon.rabbit.android.pod.selectsingleoption.UnableToTakeExceptionPhotoConfig
        private static final String CAMERA_NOT_WORKING = "CAMERA_NOT_WORKING";
        private static final String UNABLE_TO_TAKE_PHOTO_OF_ISSUE = "UNABLE_TO_TAKE_PHOTO_OF_ISSUE";
        private static final String UNSAFE_TO_TAKE_PHOTO = "UNSAFE_TO_TAKE_PHOTO";

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.amazon.rabbit.android.presentation.selectsingleoption.config.SelectSingleOptionConfig
        public List<SelectSingleOption> options(StringsProvider stringsProvider) {
            Intrinsics.checkNotNullParameter(stringsProvider, "stringsProvider");
            boolean z2 = false;
            boolean z3 = false;
            TextWithSubtextSelectSingleOption textWithSubtextSelectSingleOption = new TextWithSubtextSelectSingleOption(CAMERA_NOT_WORKING, stringsProvider.getString(R.string.cameraNotWorkingTitle), false, z2, z3, null, null, 124, null);
            boolean z4 = false;
            Object[] objArr = 0 == true ? 1 : 0;
            MeridianAlert.Type type = null;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new TextWithSubtextSelectSingleOption[]{textWithSubtextSelectSingleOption, new TextWithSubtextSelectSingleOption(UNSAFE_TO_TAKE_PHOTO, stringsProvider.getString(R.string.UnsafeToTakePhotoTitle), z2, z3, z4, objArr, null, 124, null), new TextWithSubtextSelectSingleOption(UNABLE_TO_TAKE_PHOTO_OF_ISSUE, stringsProvider.getString(R.string.UnableToTakePhotoOfIssueTitle), z3, z4, false, 0 == true ? 1 : 0, type, 124, null)});
        }
    }),
    UNABLE_TO_TAKE_PICKUP_PHOTO(new SelectSingleOptionConfig() { // from class: com.amazon.rabbit.android.pod.selectsingleoption.UnableToTakePickupPhotoConfig
        private static final String CAMERA_NOT_WORKING = "CAMERA_NOT_WORKING";
        private static final String CUSTOMER_REFUSED_PHOTO = "CUSTOMER_REFUSED_PHOTO";

        @Override // com.amazon.rabbit.android.presentation.selectsingleoption.config.SelectSingleOptionConfig
        public List<SelectSingleOption> options(StringsProvider stringsProvider) {
            Intrinsics.checkNotNullParameter(stringsProvider, "stringsProvider");
            boolean z2 = false;
            boolean z3 = false;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new TextWithSubtextSelectSingleOption[]{new TextWithSubtextSelectSingleOption(CAMERA_NOT_WORKING, stringsProvider.getString(R.string.cameraNotWorkingTitle), false, z2, z3, null, null, 124, null), new TextWithSubtextSelectSingleOption(CUSTOMER_REFUSED_PHOTO, stringsProvider.getString(R.string.customerRefusedPhotoTitle), z2, z3, true, stringsProvider.getString(R.string.customerRefusedPhotoSubtitle), MeridianAlert.Type.INFORMATIONAL, 12, null)});
        }
    });

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final SelectSingleOptionConfig config;

    SelectSingleOptionConfigType(SelectSingleOptionConfig selectSingleOptionConfig) {
        this.config = selectSingleOptionConfig;
    }

    public static EnumEntries<SelectSingleOptionConfigType> getEntries() {
        return $ENTRIES;
    }

    public final SelectSingleOptionConfig getConfig() {
        return this.config;
    }
}
