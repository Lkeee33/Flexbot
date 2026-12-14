package com.scandit.datacapture.core.ui.icon;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/scandit/datacapture/core/ui/icon/ScanditIconBuilder;", "", "<init>", "()V", "Companion", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class ScanditIconBuilder {
    public static final float DEFAULT_STROKE_WIDTH = 2.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ScanditIconType f7545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f7546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f7547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f7548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7549e = 2.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ScanditIconShape f7550f;

    public final ScanditIcon build() {
        return new ScanditIcon(this.f7545a, this.f7546b, this.f7547c, this.f7548d, this.f7549e, this.f7550f);
    }
}
