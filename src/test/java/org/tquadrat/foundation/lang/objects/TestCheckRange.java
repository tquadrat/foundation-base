/*
 * ============================================================================
 * Copyright © 2002-2026 by Thomas Thrien.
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.tquadrat.foundation.lang.Objects.checkRange;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.Objects;
import org.tquadrat.foundation.lang.helper.IntTupel3;
import org.tquadrat.foundation.testutil.TestBaseClass;

/**
 *  <p>{@summary The tests for the method
 *  {@link org.tquadrat.foundation.lang.Objects#checkRange(long, long, long)}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestCheckRange.java 1366 2026-12-31 10:25:45Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestCheckRange.java 1366 2026-12-31 10:25:45Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.lang.objects.TestCheckRange" )
public class TestCheckRange extends TestBaseClass
{
       /*---------*\
    ====** Methods **==========================================================
       \*---------*/
    /**
     *  <p>{@summary Test method for
     *  {@link org.tquadrat.foundation.lang.Objects#checkRange(long, long, long)}.}</p>
     */
    @Test
    final void testCheckRange()
    {
        skipThreadTest();

        final var index = 0;
        final var from = 0;
        final var to = 0;

        assertThrows( IllegalArgumentException.class, () -> checkRange( index, from, to ) );
    }   //  testCheckRange()

    /**
     *  <p>{@summary Test method for
     *  {@link Objects#checkRange(long,long,long)}.}</p>
     *
     *  @param  arguments   The test arguments.
     */
    @ParameterizedTest
    @MethodSource( "org.tquadrat.foundation.lang.helper.ValueProviders#indexArgumentProvider2" )
    final void testCheckRange( final IntTupel3 arguments )
    {
        skipThreadTest();

        final var index = arguments.v1();
        final var from = arguments.v2();
        final var to = arguments.v3();

        if( (index < from) || (index >= to) || (from > to ) )
        {
            assertThrows( IllegalArgumentException.class, () -> checkRange( index, from, to ) );
        }
        else
        {
            assertEquals( index, checkRange( index, from, to ) );
        }
    }   //  testCheckRange()
}
//  class TestCheckRange

/*
 *  End of File
 */