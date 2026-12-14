package com.amazon.nebulasdk.gateways.image;

import android.content.Context;
import com.amazon.nebulasdk.utils.UrlDownloadProfile;
import com.amazonaws.services.s3.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageUrlDownloadProfile.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\r"}, d2 = {"Lcom/amazon/nebulasdk/gateways/image/ImageUrlDownloadProfile;", "Lcom/amazon/nebulasdk/utils/UrlDownloadProfile;", "context", "Landroid/content/Context;", Constants.URL_ENCODING, "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "isNewVersionAvailable", "", "getLatestVersionName", "isDownloadInterruptible", "Factory", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ImageUrlDownloadProfile extends UrlDownloadProfile {

    /* JADX INFO: compiled from: ImageUrlDownloadProfile.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/gateways/image/ImageUrlDownloadProfile$Factory;", "", "getImageUrlDownloadProfile", "Lcom/amazon/nebulasdk/gateways/image/ImageUrlDownloadProfile;", Constants.URL_ENCODING, "", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Factory {
        ImageUrlDownloadProfile getImageUrlDownloadProfile(String url);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageUrlDownloadProfile(Context context, String url) {
        super(context, url);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.amazon.nebulasdk.utils.DownloadProfile
    public String getLatestVersionName() {
        return "";
    }

    @Override // com.amazon.nebulasdk.utils.DownloadProfile
    public boolean isDownloadInterruptible() {
        return false;
    }

    @Override // com.amazon.nebulasdk.utils.DownloadProfile
    public boolean isNewVersionAvailable() {
        return false;
    }
}
