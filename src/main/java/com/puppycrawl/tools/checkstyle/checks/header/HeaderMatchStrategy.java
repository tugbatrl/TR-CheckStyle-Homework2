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

package com.puppycrawl.tools.checkstyle.checks.header;

import java.util.List;

import com.puppycrawl.tools.checkstyle.api.FileText;

/**
 * New Strategy: strategy interface for header matching algorithms.
 * Each implementation decides how the lines of a file are compared
 * with the required header lines.
 */
public interface HeaderMatchStrategy {

    /**
     * Prepares the strategy after the header lines have been loaded.
     *
     * @param headerLines the loaded header lines
     */
    void prepareHeader(List<String> headerLines);

    /**
     * Checks the file against the header lines and logs violations
     * through the given context.
     *
     * @param context the header check that uses this strategy
     * @param fileText the contents of the file being checked
     * @param headerLines the header lines to check against
     */
    void checkHeader(AbstractHeaderCheck context, FileText fileText, List<String> headerLines);

}
