package com.scandit.datacapture.barcode.spark.ui;

import com.scandit.datacapture.barcode.internal.module.spark.data.g;
import com.scandit.datacapture.core.internal.sdk.analytics.NativePropertyBehaviorSubject;
import com.scandit.datacapture.core.internal.sdk.analytics.NativePropertyPushSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class PropertyPushSource extends NativePropertyPushSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f5749a;

    public PropertyPushSource(g analyticsManager) {
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        this.f5749a = analyticsManager;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.scandit.datacapture.core.internal.sdk.analytics.NativePropertyPushSource
    public final NativePropertyBehaviorSubject getBehaviorSubject(String str) {
        g gVar = this.f5749a;
        gVar.getClass();
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1773044719:
                if (str.equals("sound_enabled")) {
                    return gVar.f5179d;
                }
                return null;
            case -1404158567:
                if (str.equals("haptic_enabled")) {
                    return gVar.f5180e;
                }
                return null;
            case -1137308018:
                if (str.equals("torch_state")) {
                    return gVar.f5178c;
                }
                return null;
            case -77151997:
                if (str.equals("camera_position")) {
                    return gVar.f5183h;
                }
                return null;
            case 1101455473:
                if (str.equals("scanning_mode")) {
                    return gVar.f5182g;
                }
                return null;
            case 1563988216:
                if (str.equals("session_stop_reason")) {
                    return gVar.f5181f;
                }
                return null;
            default:
                return null;
        }
    }
}
