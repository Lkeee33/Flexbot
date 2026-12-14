package com.bugsnag.android.internal;

import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes27.dex */
public final class StackTreeNode {
    private static final int MAX_PROBING_DISTANCE = 16;
    public Object childNodes;

    @NonNull
    public final String className;

    @Nullable
    public final String fileName;
    public final int hashCode;
    public final int lineNumber;

    @NonNull
    public final String methodName;
    public int sampleCount;

    public StackTreeNode() {
        this(null, "", "", -1);
    }

    public StackTreeNode(@NonNull StackTraceElement stackTraceElement) {
        this(stackTraceElement.getFileName(), stackTraceElement.getMethodName(), stackTraceElement.getClassName(), stackTraceElement.getLineNumber());
    }

    public StackTreeNode(@Nullable String str, @NonNull String str2, @NonNull String str3, int i2) {
        this.sampleCount = 0;
        this.childNodes = null;
        this.fileName = str;
        this.methodName = str2;
        this.className = str3;
        this.lineNumber = i2;
        this.hashCode = hashCodeFor(str, str2, str3, i2);
    }

    private static int hashCodeFor(@NonNull StackTraceElement stackTraceElement) {
        return hashCodeFor(stackTraceElement.getFileName(), stackTraceElement.getMethodName(), stackTraceElement.getClassName(), stackTraceElement.getLineNumber());
    }

    private static int hashCodeFor(@Nullable String str, @NonNull String str2, @NonNull String str3, int i2) {
        return ((str3.hashCode() + c$$ExternalSyntheticOutline0.m((ErrorCode.SYNC_EES + (str != null ? str.hashCode() : 0)) * 31, 31, str2)) * 31) + i2;
    }

    private static int hashtableLookup(StackTreeNode[] stackTreeNodeArr, int i2, @Nullable StackTreeNode stackTreeNode, @Nullable StackTraceElement stackTraceElement) {
        int length = stackTreeNodeArr.length - 1;
        int i3 = i2 & length;
        int iMin = Math.min(length, 16);
        for (int i4 = 0; i4 < iMin; i4++) {
            StackTreeNode stackTreeNode2 = stackTreeNodeArr[i3];
            if (stackTreeNode2 != null) {
                if (i2 == stackTreeNode2.hashCode) {
                    if (stackTreeNode != null ? stackTreeNode2.equals(stackTreeNode) : stackTreeNode2.matches(stackTraceElement)) {
                    }
                }
                i3 = (i3 + 1) & length;
            }
            return i3;
        }
        return -1;
    }

    private static int hashtableLookup(StackTreeNode[] stackTreeNodeArr, StackTreeNode stackTreeNode) {
        return hashtableLookup(stackTreeNodeArr, stackTreeNode.hashCode, stackTreeNode, null);
    }

    private static int hashtableLookup(StackTreeNode[] stackTreeNodeArr, StackTraceElement stackTraceElement) {
        return hashtableLookup(stackTreeNodeArr, hashCodeFor(stackTraceElement), null, stackTraceElement);
    }

    public final StackTreeNode childNodeFor(@NonNull StackTraceElement stackTraceElement) {
        Object obj = this.childNodes;
        if (obj == null) {
            StackTreeNode stackTreeNode = new StackTreeNode(stackTraceElement);
            this.childNodes = stackTreeNode;
            return stackTreeNode;
        }
        if ((obj instanceof StackTreeNode) && ((StackTreeNode) obj).matches(stackTraceElement)) {
            return (StackTreeNode) this.childNodes;
        }
        Object obj2 = this.childNodes;
        if (!(obj2 instanceof StackTreeNode[])) {
            StackTreeNode stackTreeNode2 = (StackTreeNode) obj2;
            StackTreeNode[] stackTreeNodeArr = new StackTreeNode[8];
            stackTreeNodeArr[hashtableLookup(stackTreeNodeArr, stackTreeNode2)] = stackTreeNode2;
            StackTreeNode stackTreeNode3 = new StackTreeNode(stackTraceElement);
            stackTreeNodeArr[hashtableLookup(stackTreeNodeArr, stackTraceElement)] = stackTreeNode3;
            this.childNodes = stackTreeNodeArr;
            return stackTreeNode3;
        }
        StackTreeNode[] stackTreeNodeArr2 = (StackTreeNode[]) obj2;
        int iHashtableLookup = hashtableLookup(stackTreeNodeArr2, stackTraceElement);
        if (iHashtableLookup >= 0) {
            StackTreeNode stackTreeNode4 = stackTreeNodeArr2[iHashtableLookup];
            if (stackTreeNode4 != null) {
                return stackTreeNode4;
            }
            StackTreeNode stackTreeNode5 = new StackTreeNode(stackTraceElement);
            stackTreeNodeArr2[iHashtableLookup] = stackTreeNode5;
            return stackTreeNode5;
        }
        StackTreeNode[] stackTreeNodeArr3 = new StackTreeNode[stackTreeNodeArr2.length * 2];
        for (StackTreeNode stackTreeNode6 : stackTreeNodeArr2) {
            if (stackTreeNode6 != null) {
                stackTreeNodeArr3[hashtableLookup(stackTreeNodeArr3, stackTreeNode6)] = stackTreeNode6;
            }
        }
        this.childNodes = stackTreeNodeArr3;
        int iHashtableLookup2 = hashtableLookup(stackTreeNodeArr3, stackTraceElement);
        StackTreeNode stackTreeNode7 = new StackTreeNode(stackTraceElement);
        stackTreeNodeArr3[iHashtableLookup2] = stackTreeNode7;
        return stackTreeNode7;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof StackTreeNode)) {
            return false;
        }
        StackTreeNode stackTreeNode = (StackTreeNode) obj;
        if (stackTreeNode.hashCode != this.hashCode || !stackTreeNode.methodName.equals(this.methodName) || !stackTreeNode.className.equals(this.className)) {
            return false;
        }
        String str = stackTreeNode.fileName;
        String str2 = this.fileName;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return stackTreeNode.lineNumber == this.lineNumber;
    }

    public final int hashCode() {
        return this.hashCode;
    }

    public final boolean matches(StackTraceElement stackTraceElement) {
        if (!stackTraceElement.getMethodName().equals(this.methodName) || !stackTraceElement.getClassName().equals(this.className) || stackTraceElement.getLineNumber() != this.lineNumber) {
            return false;
        }
        String fileName = stackTraceElement.getFileName();
        String str = this.fileName;
        if (fileName == null) {
            return str == null;
        }
        return fileName.equals(str);
    }

    @Nullable
    public final StackTreeNode mostSampledChildNode() {
        Object obj = this.childNodes;
        if (obj == null) {
            return null;
        }
        if (obj instanceof StackTreeNode) {
            return (StackTreeNode) obj;
        }
        StackTreeNode[] stackTreeNodeArr = (StackTreeNode[]) obj;
        StackTreeNode stackTreeNode = stackTreeNodeArr[0];
        for (int i2 = 1; i2 < stackTreeNodeArr.length; i2++) {
            StackTreeNode stackTreeNode2 = stackTreeNodeArr[i2];
            if (stackTreeNode == null || (stackTreeNode2 != null && stackTreeNode2.sampleCount > stackTreeNode.sampleCount)) {
                stackTreeNode = stackTreeNode2;
            }
        }
        return stackTreeNode;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("StackTreeNode{fileName='");
        sb.append(this.fileName);
        sb.append("', methodName='");
        sb.append(this.methodName);
        sb.append("', className='");
        sb.append(this.className);
        sb.append("', lineNumber=");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.lineNumber, AbstractJsonLexerKt.END_OBJ);
    }
}
