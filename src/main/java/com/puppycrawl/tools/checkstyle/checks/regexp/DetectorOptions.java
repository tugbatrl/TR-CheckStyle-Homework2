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

import java.util.regex.Pattern;

import com.puppycrawl.tools.checkstyle.api.AbstractViolationReporter;

// New Factory
/**
 * Options for a detector. This is the product of the
 * {@link DetectorOptionsFactory} factory method.
 */
public interface DetectorOptions {

    /**
     * Format of the regular expression.
     *
     * @return format of the regular expression.
     */
    String getFormat();

    /**
     * The violation reporter to use.
     *
     * @return the violation reporter to use.
     */
    AbstractViolationReporter getReporter();

    /**
     * The message to report violations with.
     *
     * @return the message to report violations with.
     */
    String getMessage();

    /**
     * The minimum number of allowed detections.
     *
     * @return the minimum number of allowed detections.
     */
    int getMinimum();

    /**
     * The maximum number of allowed detections.
     *
     * @return the maximum number of allowed detections.
     */
    int getMaximum();

    /**
     * The suppressor to use.
     *
     * @return the suppressor to use.
     */
    MatchSuppressor getSuppressor();

    /**
     * The pattern to use when matching.
     *
     * @return the pattern to use when matching.
     */
    Pattern getPattern();

}
