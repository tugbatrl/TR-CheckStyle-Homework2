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

package com.puppycrawl.tools.checkstyle.checks.metrics;

// New Visitor
/**
 * Element of the Visitor pattern: a check whose execution time is measured.
 */
public interface TimedElement {

    /**
     * Adds time spent in this check.
     *
     * @param nanos elapsed time in nanoseconds
     */
    void addElapsedNanos(long nanos);

    /**
     * Returns the total time spent in this check.
     *
     * @return total time in nanoseconds
     */
    long getElapsedNanos();

    /**
     * Accepts a visitor.
     *
     * @param visitor the visitor
     */
    void accept(TimedCheckVisitor visitor);
    /**
     * Lets the visitor in, if the visitor is interested in this element.
     *
     * @param visitor the visitor
     */
    default void reportTo(TimedCheckVisitor visitor) {
        if (visitor.isInterestedIn(getElapsedNanos())) {
            accept(visitor);
        }
    }

}
