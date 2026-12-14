package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class DiagnosticChildren {
    final Diagnostic mDiagnostic;
    final LocationSnapFailureDiag mLocationSnapFailureDiag;
    final LowClearancePathDiag mLowClearancePathDiag;
    final PathFindingFailureDiag mPathFindingFailureDiag;
    final RequestedDataSetNotFoundDiag mRequestedDataSetNotFoundDiag;

    public DiagnosticChildren(LocationSnapFailureDiag locationSnapFailureDiag, PathFindingFailureDiag pathFindingFailureDiag, LowClearancePathDiag lowClearancePathDiag, RequestedDataSetNotFoundDiag requestedDataSetNotFoundDiag, Diagnostic diagnostic) {
        this.mLocationSnapFailureDiag = locationSnapFailureDiag;
        this.mPathFindingFailureDiag = pathFindingFailureDiag;
        this.mLowClearancePathDiag = lowClearancePathDiag;
        this.mRequestedDataSetNotFoundDiag = requestedDataSetNotFoundDiag;
        this.mDiagnostic = diagnostic;
    }

    public Diagnostic getDiagnostic() {
        return this.mDiagnostic;
    }

    public LocationSnapFailureDiag getLocationSnapFailureDiag() {
        return this.mLocationSnapFailureDiag;
    }

    public LowClearancePathDiag getLowClearancePathDiag() {
        return this.mLowClearancePathDiag;
    }

    public PathFindingFailureDiag getPathFindingFailureDiag() {
        return this.mPathFindingFailureDiag;
    }

    public RequestedDataSetNotFoundDiag getRequestedDataSetNotFoundDiag() {
        return this.mRequestedDataSetNotFoundDiag;
    }

    public String toString() {
        return "DiagnosticChildren{mLocationSnapFailureDiag=" + this.mLocationSnapFailureDiag + ",mPathFindingFailureDiag=" + this.mPathFindingFailureDiag + ",mLowClearancePathDiag=" + this.mLowClearancePathDiag + ",mRequestedDataSetNotFoundDiag=" + this.mRequestedDataSetNotFoundDiag + ",mDiagnostic=" + this.mDiagnostic + VectorFormat.DEFAULT_SUFFIX;
    }
}
