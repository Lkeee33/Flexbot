package com.amazon.identity.auth.device;

import android.content.Context;
import com.amazon.minerva.client.api.AmazonMinerva;
import com.amazon.minerva.client.api.AmazonMinervaClientBuilder;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AmazonMinerva f2361a;

    public static synchronized AmazonMinerva a() {
        try {
            if (f2361a == null) {
                t7.b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2361a;
    }

    public static synchronized void a(Context context) {
        if (f2361a == null) {
            f2361a = AmazonMinervaClientBuilder.standard(context).withRegion("us-east-1").build();
        }
    }
}
