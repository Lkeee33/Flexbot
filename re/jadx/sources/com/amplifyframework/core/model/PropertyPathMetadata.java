package com.amplifyframework.core.model;

import a.J$$ExternalSyntheticOutline0;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelPropertyPath.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÀ\u0001¢\u0006\u0002\b\u0013J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amplifyframework/core/model/PropertyPathMetadata;", "", "name", "", "isCollection", "", "parent", "Lcom/amplifyframework/core/model/PropertyPath;", "<init>", "(Ljava/lang/String;ZLcom/amplifyframework/core/model/PropertyPath;)V", "getName", "()Ljava/lang/String;", "()Z", "getParent", "()Lcom/amplifyframework/core/model/PropertyPath;", "component1", "component2", "component3", "copy", "copy$core_release", "equals", "other", "hashCode", "", "toString", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PropertyPathMetadata {
    private final boolean isCollection;
    private final String name;
    private final PropertyPath parent;

    public PropertyPathMetadata(String name, boolean z2, PropertyPath propertyPath) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.isCollection = z2;
        this.parent = propertyPath;
    }

    public /* synthetic */ PropertyPathMetadata(String str, boolean z2, PropertyPath propertyPath, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? null : propertyPath);
    }

    public static /* synthetic */ PropertyPathMetadata copy$core_release$default(PropertyPathMetadata propertyPathMetadata, String str, boolean z2, PropertyPath propertyPath, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = propertyPathMetadata.name;
        }
        if ((i2 & 2) != 0) {
            z2 = propertyPathMetadata.isCollection;
        }
        if ((i2 & 4) != 0) {
            propertyPath = propertyPathMetadata.parent;
        }
        return propertyPathMetadata.copy$core_release(str, z2, propertyPath);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsCollection() {
        return this.isCollection;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PropertyPath getParent() {
        return this.parent;
    }

    public final PropertyPathMetadata copy$core_release(String name, boolean isCollection, PropertyPath parent) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new PropertyPathMetadata(name, isCollection, parent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyPathMetadata)) {
            return false;
        }
        PropertyPathMetadata propertyPathMetadata = (PropertyPathMetadata) other;
        return Intrinsics.areEqual(this.name, propertyPathMetadata.name) && this.isCollection == propertyPathMetadata.isCollection && Intrinsics.areEqual(this.parent, propertyPathMetadata.parent);
    }

    public final String getName() {
        return this.name;
    }

    public final PropertyPath getParent() {
        return this.parent;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.isCollection);
        PropertyPath propertyPath = this.parent;
        return iM + (propertyPath == null ? 0 : propertyPath.hashCode());
    }

    public final boolean isCollection() {
        return this.isCollection;
    }

    public String toString() {
        String str = this.name;
        boolean z2 = this.isCollection;
        PropertyPath propertyPath = this.parent;
        StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("PropertyPathMetadata(name=", str, ", isCollection=", ", parent=", z2);
        sbM.append(propertyPath);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
