package org.jetbrains.compose.resources.vector.xmldom;

/* JADX INFO: compiled from: Node.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface Node {
    NodeImpl$childNodes$1 getChildNodes();

    String getLocalName();

    String getNamespaceURI();

    String getNodeName();

    String lookupPrefix(String str);
}
