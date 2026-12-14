package androidx.browser.customtabs;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalPrefetch
public final class PrefetchOptions {
    private static final String KEY_REQUIRES_ANONYMOUS_IP_WHEN_CROSS_ORIGIN = "androidx.browser.customtabs.PrefetchOptions.KEY_REQUIRES_ANONYMOUS_IP_WHEN_CROSS_ORIGIN";
    private static final String KEY_SOURCE_ORIGIN = "androidx.browser.customtabs.PrefetchOptions.KEY_SOURCE_ORIGIN";
    public final boolean requiresAnonymousIpWhenCrossOrigin;
    public final Uri sourceOrigin;

    @ExperimentalPrefetch
    public static final class Builder {
        private boolean mRequiresAnonymousIpWhenCrossOrigin;
        private Uri mSourceOrigin;

        public PrefetchOptions build() {
            return new PrefetchOptions(this.mRequiresAnonymousIpWhenCrossOrigin, this.mSourceOrigin);
        }

        public Builder setRequiresAnonymousIpWhenCrossOrigin(boolean z2) {
            this.mRequiresAnonymousIpWhenCrossOrigin = z2;
            return this;
        }

        public Builder setSourceOrigin(Uri uri) {
            this.mSourceOrigin = uri;
            return this;
        }
    }

    public PrefetchOptions(boolean z2, Uri uri) {
        this.requiresAnonymousIpWhenCrossOrigin = z2;
        this.sourceOrigin = uri;
    }

    public static PrefetchOptions fromBundle(Bundle bundle) {
        return new PrefetchOptions(bundle.getBoolean(KEY_REQUIRES_ANONYMOUS_IP_WHEN_CROSS_ORIGIN), (Uri) Api33Impl.getParcelable(bundle, KEY_SOURCE_ORIGIN, Uri.class));
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(KEY_REQUIRES_ANONYMOUS_IP_WHEN_CROSS_ORIGIN, this.requiresAnonymousIpWhenCrossOrigin);
        Uri uri = this.sourceOrigin;
        if (uri != null) {
            bundle.putParcelable(KEY_SOURCE_ORIGIN, uri);
        }
        return bundle;
    }
}
