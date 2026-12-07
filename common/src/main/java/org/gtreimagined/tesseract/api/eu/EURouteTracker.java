package org.gtreimagined.tesseract.api.eu;

import org.gtreimagined.tesseract.graph.RoutedNode;
import org.gtreimagined.tesseract.graph.standard.StandardRouteTracker;

public class EURouteTracker extends StandardRouteTracker<EURoutingInfo, IEUNode, IEUCable, EUNetwork, EUGrid> {
    @Override
    public int sort(RoutedNode<IEUNode, EURoutingInfo> a, RoutedNode<IEUNode, EURoutingInfo> b) {
        int result = Double.compare(a.routeInfo().actualLoss(), b.routeInfo().actualLoss());
        return result == 0 ? Integer.compare(a.routeInfo().path().size(), b.routeInfo().path().size()): result;
    }

    @Override
    public Class<IEUNode> getNotableElementClass() {
        return IEUNode.class;
    }
}
