package com.amazon.rabbit.android.shared.blockmockgps;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlockMockGPSContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/shared/blockmockgps/BlockMockGPSContract;", "", "title", "", "content", "buttonText", "image", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getContent", "getButtonText", "getImage", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BlockMockGPSContract {
    public static final int $stable = 0;
    private final String buttonText;
    private final String content;
    private final String image;
    private final String title;

    public BlockMockGPSContract(String title, String content, String buttonText, String image) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(image, "image");
        this.title = title;
        this.content = content;
        this.buttonText = buttonText;
        this.image = image;
    }

    public static /* synthetic */ BlockMockGPSContract copy$default(BlockMockGPSContract blockMockGPSContract, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = blockMockGPSContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = blockMockGPSContract.content;
        }
        if ((i2 & 4) != 0) {
            str3 = blockMockGPSContract.buttonText;
        }
        if ((i2 & 8) != 0) {
            str4 = blockMockGPSContract.image;
        }
        return blockMockGPSContract.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    public final BlockMockGPSContract copy(String title, String content, String buttonText, String image) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(image, "image");
        return new BlockMockGPSContract(title, content, buttonText, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlockMockGPSContract)) {
            return false;
        }
        BlockMockGPSContract blockMockGPSContract = (BlockMockGPSContract) other;
        return Intrinsics.areEqual(this.title, blockMockGPSContract.title) && Intrinsics.areEqual(this.content, blockMockGPSContract.content) && Intrinsics.areEqual(this.buttonText, blockMockGPSContract.buttonText) && Intrinsics.areEqual(this.image, blockMockGPSContract.image);
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.image.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.content), 31, this.buttonText);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.content;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("BlockMockGPSContract(title=", str, ", content=", str2, ", buttonText="), this.buttonText, ", image=", this.image, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
