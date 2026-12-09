///////////////////////////////////////////////////////////////////////////////////////////////
// checkstyle: Checks Java source code and other text files for adherence to a set of rules.
// Copyright (C) 2001-2026 the original author or authors.
//
// This library is free software; you can redistribute it and/or
// modify it under the terms of the GNU Lesser General Public
// License as published by the Free Software Foundation; either
// version 2.1 of the License, or (at your option) any later version.
//
// This library is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
// Lesser General Public License for more details.
//
// You should have received a copy of the GNU Lesser General Public
// License along with this library; if not, write to the Free Software
// Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA  02111-1307  USA
///////////////////////////////////////////////////////////////////////////////////////////////

package com.puppycrawl.tools.checkstyle.xpath;

import com.puppycrawl.tools.checkstyle.xpath.iterators.DescendantIterator;

import net.sf.saxon.tree.iter.ArrayIterator;
import net.sf.saxon.tree.iter.AxisIterator;
import net.sf.saxon.tree.iter.EmptyIterator;

// New Factory
/**
 * Factory that creates axis iterators for XPath nodes.
 * Node classes ask this factory for an iterator instead of
 * creating the iterator objects themselves.
 */
public final class AxisIteratorFactory {

    /** Constant for optimization. */
    private static final AbstractNode[] EMPTY_ABSTRACT_NODE_ARRAY = new AbstractNode[0];

    /**
     * Prevents instantiation, all methods are static.
     */
    private AxisIteratorFactory() {
        // no code
    }

    /**
     * Creates the iterator for the child axis.
     *
     * @param node the node whose children are iterated
     * @return iterator over the children, empty if there are none
     */
    public static AxisIterator createChildIterator(AbstractNode node) {
        final AxisIterator result;
        if (node.hasChildNodes()) {
            result = new ArrayIterator.OfNodes<>(
                    node.getChildren().toArray(EMPTY_ABSTRACT_NODE_ARRAY));
        }
        else {
            result = EmptyIterator.ofNodes();
        }
        return result;
    }

    /**
     * Creates the iterator for the descendant axis.
     *
     * @param node the node whose descendants are iterated
     * @return iterator over the descendants, empty if there are none
     */
    public static AxisIterator createDescendantIterator(AbstractNode node) {
        final AxisIterator result;
        if (node.hasChildNodes()) {
            result = new DescendantIterator(node, DescendantIterator.StartWith.CHILDREN);
        }
        else {
            result = EmptyIterator.ofNodes();
        }
        return result;
    }

    /**
     * Creates the iterator for the descendant-or-self axis.
     *
     * @param node the node to start from, it is included in the iteration
     * @return iterator over the node itself and its descendants
     */
    public static AxisIterator createDescendantOrSelfIterator(AbstractNode node) {
        return new DescendantIterator(node, DescendantIterator.StartWith.CURRENT_NODE);
    }

}
