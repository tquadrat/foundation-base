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
import static org.tquadrat.foundation.lang.Objects.requireNonNullElseGet;

import java.util.function.Supplier;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.lang.Objects;
import org.tquadrat.foundation.testutil.TestBaseClass;

/**
 *  <p>{@summary The tests for the method
 *  {@link org.tquadrat.foundation.lang.Objects#requireNonNullElseGet(Object, Supplier)}}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestNonNullElseGet.java 1366 2026-12-31 10:25:45Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestNonNullElseGet.java 1366 2026-12-31 10:25:45Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.lang.objects.TestRequireNonNullElseGet" )
public class TestNonNullElseGet extends TestBaseClass
{
       /*---------*\
    ====** Methods **==========================================================
       \*---------*/
    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNullElseGet(Object, Supplier)}.}</p>
     */
    @Test
    final void testRequireNonNullElseGet()
    {
        skipThreadTest();

        final var defaultValue = "default";

        assertThrows( NullArgumentException.class, () -> requireNonNullElseGet( "value", null ) );
        assertThrows( NullPointerException.class, () -> requireNonNullElseGet( null, () -> null ) );

        var expected = defaultValue;
        assertEquals( expected, requireNonNullElseGet( null, () -> defaultValue ) );

        expected = "value";
        assertEquals( expected, requireNonNullElseGet( expected, () -> defaultValue ) );
    }   //  testRequireNonNullElseGet()
}
//  class TestNonNullElseGet

/*
 *  End of File
 */