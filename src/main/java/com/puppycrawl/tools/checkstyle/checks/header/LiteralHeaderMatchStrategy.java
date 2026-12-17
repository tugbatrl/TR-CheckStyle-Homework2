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

import java.util.BitSet;
import java.util.List;

import com.puppycrawl.tools.checkstyle.api.FileText;

/**
 * New Strategy: concrete strategy that compares every file line with the
 * header line exactly. It holds the algorithm that was in {@link HeaderCheck}.
 */
final class LiteralHeaderMatchStrategy implements HeaderMatchStrategy {

    /** Line numbers to ignore when matching lines. */
    private BitSet ignoreLines = new BitSet();

    /**
     * Sets the line numbers to ignore when matching lines.
     *
     * @param ignoreLines line numbers to ignore
     */
    void setIgnoreLines(BitSet ignoreLines) {
        this.ignoreLines = ignoreLines;
    }

    @Override
    public void prepareHeader(List<String> headerLines) {
        // literal matching needs no preparation
    }

    @Override
    public void checkHeader(AbstractHeaderCheck context, FileText fileText,
            List<String> headerLines) {
        if (headerLines.size() > fileText.size()) {
            context.log(1, HeaderCheck.MSG_MISSING);
        }
        else {
            for (int i = 0; i < headerLines.size(); i++) {
                if (!isMatch(headerLines, i, fileText.get(i))) {
                    context.log(i + 1, HeaderCheck.MSG_MISMATCH, headerLines.get(i));
                    break;
                }
            }
        }
    }

    /**
     * Checks if a file line matches the required header line.
     *
     * @param headerLines the header lines
     * @param lineNumber the zero-based line number
     * @param line the file line
     * @return true if the line is ignored or equals the header line
     */
    private boolean isMatch(List<String> headerLines, int lineNumber, String line) {
        return ignoreLines.get(lineNumber + 1) || headerLines.get(lineNumber).equals(line);
    }

}
