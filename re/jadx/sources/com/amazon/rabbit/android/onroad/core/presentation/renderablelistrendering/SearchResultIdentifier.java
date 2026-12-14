package com.amazon.rabbit.android.onroad.core.presentation.renderablelistrendering;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: SelectableRows.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/presentation/renderablelistrendering/SearchResultIdentifier;", "", "filterMatchStartPosition", "", "filterLength", "<init>", "(II)V", "getFilterMatchStartPosition", "()I", "setFilterMatchStartPosition", "(I)V", "getFilterLength", "setFilterLength", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SearchResultIdentifier {
    private int filterLength;
    private int filterMatchStartPosition;

    public SearchResultIdentifier(int i2, int i3) {
        this.filterMatchStartPosition = i2;
        this.filterLength = i3;
    }

    public static /* synthetic */ SearchResultIdentifier copy$default(SearchResultIdentifier searchResultIdentifier, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = searchResultIdentifier.filterMatchStartPosition;
        }
        if ((i4 & 2) != 0) {
            i3 = searchResultIdentifier.filterLength;
        }
        return searchResultIdentifier.copy(i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFilterMatchStartPosition() {
        return this.filterMatchStartPosition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFilterLength() {
        return this.filterLength;
    }

    public final SearchResultIdentifier copy(int filterMatchStartPosition, int filterLength) {
        return new SearchResultIdentifier(filterMatchStartPosition, filterLength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultIdentifier)) {
            return false;
        }
        SearchResultIdentifier searchResultIdentifier = (SearchResultIdentifier) other;
        return this.filterMatchStartPosition == searchResultIdentifier.filterMatchStartPosition && this.filterLength == searchResultIdentifier.filterLength;
    }

    public final int getFilterLength() {
        return this.filterLength;
    }

    public final int getFilterMatchStartPosition() {
        return this.filterMatchStartPosition;
    }

    public int hashCode() {
        return Integer.hashCode(this.filterLength) + (Integer.hashCode(this.filterMatchStartPosition) * 31);
    }

    public final void setFilterLength(int i2) {
        this.filterLength = i2;
    }

    public final void setFilterMatchStartPosition(int i2) {
        this.filterMatchStartPosition = i2;
    }

    public String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("SearchResultIdentifier(filterMatchStartPosition=", this.filterMatchStartPosition, ", filterLength=", this.filterLength, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
