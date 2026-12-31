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

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.lang.Objects;
import org.tquadrat.foundation.testutil.TestBaseClass;

/**
 *  <p>{@summary The tests for the method
 *  {@link org.tquadrat.foundation.lang.Objects#requireNonNullElse(Object, Object)}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestRequireNonNullElse.java 1366 2026-12-31 10:25:45Z tquadrat $
 */
@SuppressWarnings( "deprecation" )
@ClassVersion( sourceVersion = "$Id: TestRequireNonNullElse.java 1366 2026-12-31 10:25:45Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.lang.objects.TestRequireNonNullElse" )
public class TestRequireNonNullElse extends TestBaseClass
{
       /*---------*\
    ====** Methods **==========================================================
       \*---------*/
    /**
     *  <p>{@summary Test method for
     *  {@link Objects#requireNonNullElse(Object, Object)}.}</p>
     */
    @Test
    final void testRequireNonNullElse()
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> org.tquadrat.foundation.lang.Objects.requireNonNullElse( "value", null ) );

        var expected = "default";
        assertEquals( expected, org.tquadrat.foundation.lang.Objects.requireNonNullElse( null, expected ) );

        expected = "value";
        assertEquals( expected, org.tquadrat.foundation.lang.Objects.requireNonNullElse( expected, "default" ) );
    }   //  testRequireNonNullElse()
}
//  class TestRequireNonNullElse

/*
 *  End of File
 */