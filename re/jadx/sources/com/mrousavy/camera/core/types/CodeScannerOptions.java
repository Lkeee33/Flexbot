package com.mrousavy.camera.core.types;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CodeScannerOptions.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class CodeScannerOptions {
    public static final Companion Companion = new Companion(0);
    public final List<CodeType> codeTypes;

    /* JADX INFO: compiled from: CodeScannerOptions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mrousavy/camera/core/types/CodeScannerOptions$Companion;", "", "<init>", "()V", "react-native-vision-camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CodeScannerOptions(List<? extends CodeType> codeTypes) {
        Intrinsics.checkNotNullParameter(codeTypes, "codeTypes");
        this.codeTypes = codeTypes;
    }

    public static CodeScannerOptions copy$default(CodeScannerOptions codeScannerOptions, List codeTypes, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            codeTypes = codeScannerOptions.codeTypes;
        }
        codeScannerOptions.getClass();
        Intrinsics.checkNotNullParameter(codeTypes, "codeTypes");
        return new CodeScannerOptions(codeTypes);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CodeScannerOptions) && Intrinsics.areEqual(this.codeTypes, ((CodeScannerOptions) obj).codeTypes);
    }

    public final int hashCode() {
        return this.codeTypes.hashCode();
    }

    public final String toString() {
        return j$a$$ExternalSyntheticOutline1.m("CodeScannerOptions(codeTypes=", CrashDetailKeys.CLOSED_PARENTHESIS, this.codeTypes);
    }
}
