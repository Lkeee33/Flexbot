package com.amazon.geo.mapsv2.util;

import kotlin.Metadata;

/* JADX INFO: compiled from: BuildingOutlineReason.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/geo/mapsv2/util/BuildingOutlineReason;", "", "<init>", "()V", BuildingOutlineReason.NO_OUTLINES_RECEIVED, "", BuildingOutlineReason.REQUESTED_RECEIVED_OUTLINES_UNEQUAL, BuildingOutlineReason.EMPTY_INPUT_LIST, BuildingOutlineReason.OUTLINE_RENDERED, "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BuildingOutlineReason {
    public static final String EMPTY_INPUT_LIST = "EMPTY_INPUT_LIST";
    public static final BuildingOutlineReason INSTANCE = new BuildingOutlineReason();
    public static final String NO_OUTLINES_RECEIVED = "NO_OUTLINES_RECEIVED";
    public static final String OUTLINE_RENDERED = "OUTLINE_RENDERED";
    public static final String REQUESTED_RECEIVED_OUTLINES_UNEQUAL = "REQUESTED_RECEIVED_OUTLINES_UNEQUAL";

    private BuildingOutlineReason() {
    }
}
