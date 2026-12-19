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

import static com.google.common.truth.Truth.assertWithMessage;

import org.junit.jupiter.api.Test;

// New Visitor
final class TimedCheckVisitorTest {

    @Test
    void reportShowsCumulativeTimes() {
        final ClassFanOutComplexityCheck fanOut = new ClassFanOutComplexityCheck();
        final CyclomaticComplexityCheck cyclomatic = new CyclomaticComplexityCheck();
        fanOut.addElapsedNanos(1_000_000_000L);
        fanOut.addElapsedNanos(500_000_000L);
        cyclomatic.addElapsedNanos(2_000_000_000L);

        final TimedElementRegistry registry = new TimedElementRegistry();
        registry.add(fanOut);
        registry.add(cyclomatic);
        final TimedCheckVisitor visitor = new TotalTimeVisitor();
        registry.accept(visitor);

        final String expected = "total time in check ClassFanOutComplexity = 1.500000 seconds"
                + System.lineSeparator()
                + "total time in check CyclomaticComplexity = 2.000000 seconds"
                + System.lineSeparator();
        assertWithMessage("Invalid report")
                .that(visitor.getReport())
                .isEqualTo(expected);
        assertWithMessage("Invalid total time")
                .that(visitor.getTotalNanos())
                .isEqualTo(3_500_000_000L);
    }

    @Test
    void emptyRegistry() {
        final TimedElementRegistry registry = new TimedElementRegistry();

        assertWithMessage("Registry should be empty")
                .that(registry.isEmpty())
                .isTrue();
    }

}
