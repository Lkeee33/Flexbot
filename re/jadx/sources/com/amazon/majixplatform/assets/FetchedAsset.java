package com.amazon.majixplatform.assets;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchedAsset.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/amazon/majixplatform/assets/FetchedAsset;", "", "name", "", "majorVersion", "", "minorVersion", "data", "", "<init>", "(Ljava/lang/String;II[B)V", "getName", "()Ljava/lang/String;", "getMajorVersion", "()I", "getMinorVersion", "getData", "()[B", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchedAsset {
    private final byte[] data;
    private final int majorVersion;
    private final int minorVersion;
    private final String name;

    public FetchedAsset(String name, int i2, int i3, byte[] data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        this.name = name;
        this.majorVersion = i2;
        this.minorVersion = i3;
        this.data = data;
    }

    public static /* synthetic */ FetchedAsset copy$default(FetchedAsset fetchedAsset, String str, int i2, int i3, byte[] bArr, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = fetchedAsset.name;
        }
        if ((i4 & 2) != 0) {
            i2 = fetchedAsset.majorVersion;
        }
        if ((i4 & 4) != 0) {
            i3 = fetchedAsset.minorVersion;
        }
        if ((i4 & 8) != 0) {
            bArr = fetchedAsset.data;
        }
        return fetchedAsset.copy(str, i2, i3, bArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMajorVersion() {
        return this.majorVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMinorVersion() {
        return this.minorVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    public final FetchedAsset copy(String name, int majorVersion, int minorVersion, byte[] data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        return new FetchedAsset(name, majorVersion, minorVersion, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchedAsset)) {
            return false;
        }
        FetchedAsset fetchedAsset = (FetchedAsset) other;
        return Intrinsics.areEqual(this.name, fetchedAsset.name) && this.majorVersion == fetchedAsset.majorVersion && this.minorVersion == fetchedAsset.minorVersion && Intrinsics.areEqual(this.data, fetchedAsset.data);
    }

    public final byte[] getData() {
        return this.data;
    }

    public final int getMajorVersion() {
        return this.majorVersion;
    }

    public final int getMinorVersion() {
        return this.minorVersion;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return Arrays.hashCode(this.data) + F$$ExternalSyntheticOutline0.m(this.minorVersion, F$$ExternalSyntheticOutline0.m(this.majorVersion, this.name.hashCode() * 31, 31), 31);
    }

    public String toString() {
        String str = this.name;
        int i2 = this.majorVersion;
        int i3 = this.minorVersion;
        String string = Arrays.toString(this.data);
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "FetchedAsset(name=", str, ", majorVersion=", ", minorVersion=");
        sbM.append(i3);
        sbM.append(", data=");
        sbM.append(string);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
