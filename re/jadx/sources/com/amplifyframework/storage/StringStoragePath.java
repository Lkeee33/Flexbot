package com.amplifyframework.storage;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.amplifyframework.annotations.InternalAmplifyApi;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StoragePath.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0003H\u0007J\t\u0010\u0007\u001a\u00020\u0003HÂ\u0003J\u0018\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÀ\u0001¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amplifyframework/storage/StringStoragePath;", "Lcom/amplifyframework/storage/StoragePath;", RabbitGeoStudioLaunchContext.PARAM_PATH, "", "<init>", "(Ljava/lang/String;)V", "resolvePath", "component1", "copy", "copy$core_release", "equals", "", "other", "", "hashCode", "", "toString", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class StringStoragePath extends StoragePath {
    private final String path;

    public StringStoragePath(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getPath() {
        return this.path;
    }

    public static /* synthetic */ StringStoragePath copy$core_release$default(StringStoragePath stringStoragePath, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stringStoragePath.path;
        }
        return stringStoragePath.copy$core_release(str);
    }

    public final StringStoragePath copy$core_release(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new StringStoragePath(path);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StringStoragePath) && Intrinsics.areEqual(this.path, ((StringStoragePath) other).path);
    }

    public int hashCode() {
        return this.path.hashCode();
    }

    @InternalAmplifyApi
    public final String resolvePath() {
        return this.path;
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("StringStoragePath(path=", this.path, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
