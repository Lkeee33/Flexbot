package com.mrousavy.camera.core.types;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.mrousavy.camera.core.utils.OutputFile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakePhotoOptions.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class TakePhotoOptions {
    public static final Companion Companion = new Companion(0);
    public final boolean enableShutterSound;
    public final OutputFile file;
    public final Flash flash;

    /* JADX INFO: compiled from: TakePhotoOptions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mrousavy/camera/core/types/TakePhotoOptions$Companion;", "", "<init>", "()V", "react-native-vision-camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public TakePhotoOptions(OutputFile file, Flash flash, boolean z2) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(flash, "flash");
        this.file = file;
        this.flash = flash;
        this.enableShutterSound = z2;
    }

    public static TakePhotoOptions copy$default(TakePhotoOptions takePhotoOptions, OutputFile file, Flash flash, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            file = takePhotoOptions.file;
        }
        if ((i2 & 2) != 0) {
            flash = takePhotoOptions.flash;
        }
        if ((i2 & 4) != 0) {
            z2 = takePhotoOptions.enableShutterSound;
        }
        takePhotoOptions.getClass();
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(flash, "flash");
        return new TakePhotoOptions(file, flash, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TakePhotoOptions)) {
            return false;
        }
        TakePhotoOptions takePhotoOptions = (TakePhotoOptions) obj;
        return Intrinsics.areEqual(this.file, takePhotoOptions.file) && this.flash == takePhotoOptions.flash && this.enableShutterSound == takePhotoOptions.enableShutterSound;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.enableShutterSound) + ((this.flash.hashCode() + (this.file.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TakePhotoOptions(file=");
        sb.append(this.file);
        sb.append(", flash=");
        sb.append(this.flash);
        sb.append(", enableShutterSound=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.enableShutterSound, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
