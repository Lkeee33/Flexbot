package com.amazon.rabbit.android.data.model;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.instructions.GenericAsset;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenericAssets.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\t\u0010\f\u001a\u00020\u0003HÂ\u0003J\t\u0010\r\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/data/model/ImageAsset;", "Lcom/amazon/rabbit/android/data/instructions/GenericAsset;", Constants.URL_ENCODING, "", "image", "", "<init>", "(Ljava/lang/String;[B)V", "uploadUrl", "getUploadUrl", "()Ljava/lang/String;", "getBytes", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ImageAsset implements GenericAsset {
    public static final int $stable = 8;
    private final byte[] image;
    private final String uploadUrl;
    private final String url;

    public ImageAsset(String url, byte[] image) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(image, "image");
        this.url = url;
        this.image = image;
        this.uploadUrl = url;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final byte[] getImage() {
        return this.image;
    }

    public static /* synthetic */ ImageAsset copy$default(ImageAsset imageAsset, String str, byte[] bArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = imageAsset.url;
        }
        if ((i2 & 2) != 0) {
            bArr = imageAsset.image;
        }
        return imageAsset.copy(str, bArr);
    }

    public final ImageAsset copy(String url, byte[] image) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(image, "image");
        return new ImageAsset(url, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageAsset)) {
            return false;
        }
        ImageAsset imageAsset = (ImageAsset) other;
        return Intrinsics.areEqual(this.url, imageAsset.url) && Intrinsics.areEqual(this.image, imageAsset.image);
    }

    @Override // com.amazon.rabbit.android.data.instructions.GenericAsset
    public byte[] getBytes() {
        return this.image;
    }

    @Override // com.amazon.rabbit.android.data.instructions.GenericAsset
    public String getUploadUrl() {
        return this.uploadUrl;
    }

    public int hashCode() {
        return Arrays.hashCode(this.image) + (this.url.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("ImageAsset(url=", this.url, ", image=", Arrays.toString(this.image), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
