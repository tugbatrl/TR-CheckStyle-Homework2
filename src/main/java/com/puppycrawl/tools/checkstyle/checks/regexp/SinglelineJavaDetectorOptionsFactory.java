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

package com.puppycrawl.tools.checkstyle.checks.regexp;

import com.puppycrawl.tools.checkstyle.api.AbstractViolationReporter;

// New Factory
/**
 * Creates the options of a single-line detector for Java files, detected matches
 * can be suppressed, for example when they are in comments.
 */
public final class SinglelineJavaDetectorOptionsFactory extends DetectorOptionsFactory {

    /** Used to determine whether to suppress a detected match, may be {@code null}. */
    private final MatchSuppressor suppressor;

    /**
     * Creates a new {@code SinglelineJavaDetectorOptionsFactory} instance.
     *
     * @param suppressor used to suppress a detected match, {@code null} means never suppress
     */
    public SinglelineJavaDetectorOptionsFactory(MatchSuppressor suppressor) {
        this.suppressor = suppressor;
    }

    @Override
    public DetectorOptions createOptions(AbstractViolationReporter reporter,
            String format, String message, int minimum, int maximum, boolean ignoreCase) {
        return new DefaultDetectorOptions(reporter, format, message, minimum, maximum,
                suppressor, createPattern(format, 0, ignoreCase));
    }

}
