/*
 * ============================================================================
 * Copyright © 2020-2026 by Thomas Thrien.
 * All Rights Reserved.
 * ============================================================================
 *
 * Licensed to the public under the agreements of the GNU Lesser General Public
 * License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *      http://www.gnu.org/licenses/lgpl.html
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */

package org.tquadrat.foundation.lang.objects;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_String_ARRAY;
import static org.tquadrat.foundation.lang.Objects.requireNotEmptyArgument;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.EmptyArgumentException;
import org.tquadrat.foundation.lang.Objects;
import org.tquadrat.foundation.testutil.TestBaseClass;

/**
 *  <p>{@summary It looks like that
 *  {@link Objects#requireNotEmptyArgument(Object, String)}
 *  will not identify an empty array as empty.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: BugHunt_20201230_001.java 1366 2026-12-31 10:25:45Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: BugHunt_20201230_001.java 1366 2026-12-31 10:25:45Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.lang.objects.BugHunt_20201230_001" )
public class BugHunt_20201230_001 extends TestBaseClass
{
       /*---------*\
    ====** Methods **==========================================================
       \*---------*/
    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNotEmptyArgument(Object, String)}.}</p>
     */
    @Test
    public final void testRequireNotEmptyArgumentWithEmptyArgument()
    {
        skipThreadTest();

        assertThrows( EmptyArgumentException.class, () -> requireNotEmptyArgument( EMPTY_String_ARRAY, "arg" ) );
        assertThrows( EmptyArgumentException.class, () -> requireNotEmptyArgument( new Boolean [0], "arg" ) );
        assertThrows( EmptyArgumentException.class, () -> requireNotEmptyArgument( Map.of(), "arg" ) );
        assertThrows( EmptyArgumentException.class, () -> requireNotEmptyArgument( List.of(), "arg" ) );
    }   //  testRequireNotEmptyArgumentWithEmptyArgument()
}
//  class BugHunt_20201230_001

/*
 *  End of File
 */