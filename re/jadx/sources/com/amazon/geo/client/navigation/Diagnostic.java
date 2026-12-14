package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class Diagnostic {
    final DiagnosticCoraltype mCoralType;
    final ErrorLevel mLevel;
    final String mMessage;
    final DiagnosticType mType;

    public Diagnostic(ErrorLevel errorLevel, String str, DiagnosticType diagnosticType, DiagnosticCoraltype diagnosticCoraltype) {
        this.mLevel = errorLevel;
        this.mMessage = str;
        this.mType = diagnosticType;
        this.mCoralType = diagnosticCoraltype;
    }

    public DiagnosticCoraltype getCoralType() {
        return this.mCoralType;
    }

    public ErrorLevel getLevel() {
        return this.mLevel;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public DiagnosticType getType() {
        return this.mType;
    }

    public String toString() {
        return "Diagnostic{mLevel=" + this.mLevel + ",mMessage=" + this.mMessage + ",mType=" + this.mType + ",mCoralType=" + this.mCoralType + VectorFormat.DEFAULT_SUFFIX;
    }
}
