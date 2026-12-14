package com.amazon.rabbit.android.accessinformation.ftux;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.amazon.rabbit.android.accessinformation.R;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SecureAccessFtuxModalContent.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0006\u001a\u00020\u00078!X \u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078!X \u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078!X \u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tj\u0002\b\u0004j\u0002\b\u0005¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/ftux/SecureAccessFtuxModalContent;", "", "<init>", "(Ljava/lang/String;I)V", TakePhotoTaskHandlerContractKt.DEFAULT, "R2O", "imageResId", "", "getImageResId$RabbitAndroidAccessInformation_release", "()I", "headerResId", "getHeaderResId$RabbitAndroidAccessInformation_release", "bodyResId", "getBodyResId$RabbitAndroidAccessInformation_release", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SecureAccessFtuxModalContent {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SecureAccessFtuxModalContent[] $VALUES;
    public static final SecureAccessFtuxModalContent DEFAULT = new DEFAULT(TakePhotoTaskHandlerContractKt.DEFAULT, 0);
    public static final SecureAccessFtuxModalContent R2O = new SecureAccessFtuxModalContent("R2O", 1) { // from class: com.amazon.rabbit.android.accessinformation.ftux.SecureAccessFtuxModalContent.R2O
        private final int imageResId = R.drawable.amazon_access_ftux_r2o_illustration;
        private final int headerResId = R.string.amazon_access_callbox_access_ftux_header;
        private final int bodyResId = R.string.amazon_access_callbox_access_ftux_body;

        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // com.amazon.rabbit.android.accessinformation.ftux.SecureAccessFtuxModalContent
        /* JADX INFO: renamed from: getBodyResId$RabbitAndroidAccessInformation_release, reason: from getter */
        public int getBodyResId() {
            return this.bodyResId;
        }

        @Override // com.amazon.rabbit.android.accessinformation.ftux.SecureAccessFtuxModalContent
        /* JADX INFO: renamed from: getHeaderResId$RabbitAndroidAccessInformation_release, reason: from getter */
        public int getHeaderResId() {
            return this.headerResId;
        }

        @Override // com.amazon.rabbit.android.accessinformation.ftux.SecureAccessFtuxModalContent
        /* JADX INFO: renamed from: getImageResId$RabbitAndroidAccessInformation_release, reason: from getter */
        public int getImageResId() {
            return this.imageResId;
        }
    };

    /* JADX INFO: compiled from: SecureAccessFtuxModalContent.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u001b\u0010\u0002\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\t8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\tX\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\tX\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"com/amazon/rabbit/android/accessinformation/ftux/SecureAccessFtuxModalContent.DEFAULT", "Lcom/amazon/rabbit/android/accessinformation/ftux/SecureAccessFtuxModalContent;", "ftuxIllustrationProvider", "Lcom/amazon/rabbit/android/accessinformation/ftux/FtuxIllustrationProvider;", "getFtuxIllustrationProvider", "()Lcom/amazon/rabbit/android/accessinformation/ftux/FtuxIllustrationProvider;", "ftuxIllustrationProvider$delegate", "Lkotlin/Lazy;", "imageResId", "", "getImageResId$RabbitAndroidAccessInformation_release", "()I", "headerResId", "getHeaderResId$RabbitAndroidAccessInformation_release", "bodyResId", "getBodyResId$RabbitAndroidAccessInformation_release", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DEFAULT extends SecureAccessFtuxModalContent {
        private final int bodyResId;

        /* JADX INFO: renamed from: ftuxIllustrationProvider$delegate, reason: from kotlin metadata */
        private final Lazy ftuxIllustrationProvider;
        private final int headerResId;

        public DEFAULT(String str, int i2) {
            super(str, i2, null);
            this.ftuxIllustrationProvider = LazyKt.lazy(new SecureAccessFtuxModalContent$DEFAULT$$ExternalSyntheticLambda0());
            this.headerResId = R.string.first_amazon_access_title;
            this.bodyResId = R.string.first_amazon_access_message;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final FtuxIllustrationProvider ftuxIllustrationProvider_delegate$lambda$0() {
            return new FtuxIllustrationProvider();
        }

        private final FtuxIllustrationProvider getFtuxIllustrationProvider() {
            return (FtuxIllustrationProvider) this.ftuxIllustrationProvider.getValue();
        }

        @Override // com.amazon.rabbit.android.accessinformation.ftux.SecureAccessFtuxModalContent
        /* JADX INFO: renamed from: getBodyResId$RabbitAndroidAccessInformation_release, reason: from getter */
        public int getBodyResId() {
            return this.bodyResId;
        }

        @Override // com.amazon.rabbit.android.accessinformation.ftux.SecureAccessFtuxModalContent
        /* JADX INFO: renamed from: getHeaderResId$RabbitAndroidAccessInformation_release, reason: from getter */
        public int getHeaderResId() {
            return this.headerResId;
        }

        @Override // com.amazon.rabbit.android.accessinformation.ftux.SecureAccessFtuxModalContent
        /* JADX INFO: renamed from: getImageResId$RabbitAndroidAccessInformation_release */
        public int getImageResId() {
            return getFtuxIllustrationProvider().getDefaultAccessPointIllustration$RabbitAndroidAccessInformation_release();
        }
    }

    private static final /* synthetic */ SecureAccessFtuxModalContent[] $values() {
        return new SecureAccessFtuxModalContent[]{DEFAULT, R2O};
    }

    static {
        SecureAccessFtuxModalContent[] secureAccessFtuxModalContentArr$values = $values();
        $VALUES = secureAccessFtuxModalContentArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(secureAccessFtuxModalContentArr$values);
    }

    private SecureAccessFtuxModalContent(String str, int i2) {
        super(str, i2);
    }

    public /* synthetic */ SecureAccessFtuxModalContent(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2);
    }

    public static EnumEntries<SecureAccessFtuxModalContent> getEntries() {
        return $ENTRIES;
    }

    public static SecureAccessFtuxModalContent valueOf(String str) {
        return (SecureAccessFtuxModalContent) Enum.valueOf(SecureAccessFtuxModalContent.class, str);
    }

    public static SecureAccessFtuxModalContent[] values() {
        return (SecureAccessFtuxModalContent[]) $VALUES.clone();
    }

    @StringRes
    /* JADX INFO: renamed from: getBodyResId$RabbitAndroidAccessInformation_release */
    public abstract int getBodyResId();

    @StringRes
    /* JADX INFO: renamed from: getHeaderResId$RabbitAndroidAccessInformation_release */
    public abstract int getHeaderResId();

    @DrawableRes
    /* JADX INFO: renamed from: getImageResId$RabbitAndroidAccessInformation_release */
    public abstract int getImageResId();
}
