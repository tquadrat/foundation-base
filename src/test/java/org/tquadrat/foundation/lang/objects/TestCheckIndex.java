/*
 * ============================================================================
 * Copyright © 2002-2024 by Thomas Thrien.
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
import static org.tquadrat.foundation.lang.Objects.checkIndex;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.helper.IntTupel3;
import org.tquadrat.foundation.testutil.TestBaseClass;

/**
 *  The tests for the method
 *  {@link org.tquadrat.foundation.lang.Objects#checkIndex(int, int)}.
 *
 *  @extauthor Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestCheckIndex.java 1314 2026-12-01 14:29:21Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestCheckIndex.java 1314 2026-12-01 14:29:21Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.lang.objects.TestCheckIndex" )
public class TestCheckIndex extends TestBaseClass
{
       /*---------*\
    ====** Methods **==========================================================
       \*---------*/
    /**
     *  Test method for
     *  {@link org.tquadrat.foundation.lang.Objects#checkIndex(int,int)}.<br>
     */
    @Test
    final void testCheckIndex()
    {
        skipThreadTest();

        final var index = 0;
        final var length = 0;

        assertThrows( IndexOutOfBoundsException.class, () -> java.util.Objects.checkIndex( index, length ) );
        assertThrows( IllegalArgumentException.class, () -> checkIndex( index, length ) );
    }   //  testCheckIndex()

    /**
     *  Test method for
     *  {@link org.tquadrat.foundation.lang.Objects#checkIndex(int,int)}.<br>
     *  <br>The method under test must return the same values as
     *  {@link java.util.Objects#checkIndex(int,int)}
     *
     *  @param  arguments   The test arguments.
     */
    @ParameterizedTest
    @MethodSource( "org.tquadrat.foundation.lang.helper.ValueProviders#indexArgumentProvider" )
    final void testCheckIndex( final IntTupel3 arguments )
    {
        skipThreadTest();

        final var index = arguments.v1();
        final var length = arguments .v3();

        if( (index < 0) || (index >= length) || (length < 0) )
        {
            assertThrows( IllegalArgumentException.class, () -> checkIndex( index, length ) );
        }
        else
        {
            assertEquals( checkIndex( index, length ), java.util.Objects.checkIndex( index, length ) );
        }
    }   //  testCheckIndex()
}
//  class TestCheckIndex

/*
 *  End of File
 */