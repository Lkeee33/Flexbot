package com.amazon.rabbit.android.updater.profiles;

import android.content.Context;
import android.util.Pair;
import com.amazon.rabbit.android.log.RLog;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes12.dex */
public abstract class UrlDownloadProfile extends DownloadProfile {
    private static final String LOG_TAG = "UrlDownloadProfile";
    protected final Context mContext;
    protected final String mUrl;

    public UrlDownloadProfile(Context context, String str) {
        Preconditions.checkNotNull(context, "Context must be provided");
        Preconditions.checkNotNull(str, "Url must be provided");
        this.mContext = context;
        this.mUrl = str;
    }

    @Override // com.amazon.rabbit.android.updater.profiles.DownloadProfile
    public Pair<InputStream, Long> getInputStream() {
        try {
            try {
                URLConnection uRLConnectionOpenConnection = new URL(this.mUrl).openConnection();
                return new Pair<>(uRLConnectionOpenConnection.getInputStream(), Long.valueOf(Integer.valueOf(uRLConnectionOpenConnection.getContentLength()).longValue()));
            } catch (IOException e2) {
                RLog.e(LOG_TAG, e2.getMessage());
                e2.getMessage();
                return null;
            }
        } catch (MalformedURLException e3) {
            RLog.e(LOG_TAG, e3.getMessage());
            e3.getMessage();
            return null;
        }
    }
}
