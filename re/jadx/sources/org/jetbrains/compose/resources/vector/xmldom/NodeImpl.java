package org.jetbrains.compose.resources.vector.xmldom;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NodeImpl.kt */
/* JADX INFO: loaded from: classes21.dex */
@StabilityInferred(parameters = 0)
public class NodeImpl implements Node {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final org.w3c.dom.Node f9617n;

    public NodeImpl(org.w3c.dom.Node n2) {
        Intrinsics.checkNotNullParameter(n2, "n");
        this.f9617n = n2;
    }

    @Override // org.jetbrains.compose.resources.vector.xmldom.Node
    public final NodeImpl$childNodes$1 getChildNodes() {
        return new NodeImpl$childNodes$1(this);
    }

    @Override // org.jetbrains.compose.resources.vector.xmldom.Node
    public final String getLocalName() {
        String localName = this.f9617n.getLocalName();
        Intrinsics.checkNotNullExpressionValue(localName, "getLocalName(...)");
        return localName;
    }

    @Override // org.jetbrains.compose.resources.vector.xmldom.Node
    public final String getNamespaceURI() {
        String namespaceURI = this.f9617n.getNamespaceURI();
        Intrinsics.checkNotNullExpressionValue(namespaceURI, "getNamespaceURI(...)");
        return namespaceURI;
    }

    @Override // org.jetbrains.compose.resources.vector.xmldom.Node
    public final String getNodeName() {
        String nodeName = this.f9617n.getNodeName();
        Intrinsics.checkNotNullExpressionValue(nodeName, "getNodeName(...)");
        return nodeName;
    }

    @Override // org.jetbrains.compose.resources.vector.xmldom.Node
    public final String lookupPrefix(String namespaceURI) {
        Intrinsics.checkNotNullParameter(namespaceURI, "namespaceURI");
        String strLookupPrefix = this.f9617n.lookupPrefix(namespaceURI);
        Intrinsics.checkNotNullExpressionValue(strLookupPrefix, "lookupPrefix(...)");
        return strLookupPrefix;
    }
}
