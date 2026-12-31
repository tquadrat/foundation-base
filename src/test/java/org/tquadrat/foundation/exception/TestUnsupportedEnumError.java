/*
 * ============================================================================
 *  Copyright © 2002-2026 by Thomas Thrien.
 *  All Rights Reserved.
 * ============================================================================
 *  Licensed to the public under the agreements of the GNU Lesser General Public
 *  License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *       http://www.gnu.org/licenses/lgpl.html
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 *  WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 *  License for the specific language governing permissions and limitations
 *  under the License.
 */

package org.tquadrat.foundation.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.testutil.TestBaseClass;

/**
 *  <p>{@summary Some tests related to
 *  {@link UnsupportedEnumError}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestUnsupportedEnumError.java 1366 2026-12-31 10:25:45Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestUnsupportedEnumError.java 1366 2026-12-31 10:25:45Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.exception.testUnsupportedEnumError" )
public class TestUnsupportedEnumError extends TestBaseClass
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary An enum for testing purposes.}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: TestUnsupportedEnumError.java 1366 2026-12-31 10:25:45Z tquadrat $
     */
    @ClassVersion( sourceVersion = "$Id: TestUnsupportedEnumError.java 1366 2026-12-31 10:25:45Z tquadrat $" )
    @SuppressWarnings( "FieldNamingConvention" )
    public enum Direction
    {
        NORTH,EAST,SOUTH,WEST
    }
    //  enum Direction

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary A switch.}</p>
     *
     *  @param  direction   The direction.
     *  @return The opposite direction.
     */
    public final Direction toOpposite( final Direction direction )
    {
        final var retValue = switch( direction )
        {
            case null -> throw new NullArgumentException( "direction" );
            case NORTH -> Direction.SOUTH;
            case SOUTH -> Direction.NORTH;
            case WEST -> Direction.EAST;
            case EAST -> Direction.WEST;
            default -> throw new UnsupportedEnumError( direction );
        };

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toOpposite()

    /**
     *  <p>{@summary An incomplete switch.}</p>
     *
     *  @param  direction   The direction.
     *  @return The opposite direction.
     */
    @SuppressWarnings( "UnusedReturnValue" )
    public final Direction toOppositeIncomplete( final Direction direction )
    {
        final var retValue = switch( direction )
        {
            case null -> throw new NullArgumentException( "direction" );
            case NORTH -> Direction.SOUTH;
            case SOUTH -> Direction.NORTH;
            case WEST -> Direction.EAST;
            default -> throw new UnsupportedEnumError( direction );
        };

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toOppositeIncomplete()

    /**
     *  <p>{@summary Some tests related to
     *  {@link UnsupportedEnumError}.}</p>
     *
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @SuppressWarnings( {"ThrowableNotThrown"} )
    @Test
    final void testUnsupportedEnumError() throws Exception
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> new UnsupportedEnumError( null ) );
        assertThrows( NullArgumentException.class, () -> new UnsupportedEnumError( null, "message" ) );
        assertThrows( NullArgumentException.class, () -> new UnsupportedEnumError( Direction.class, null ) );
        assertThrows( EmptyArgumentException.class, () -> new UnsupportedEnumError( Direction.class, EMPTY_STRING ) );
        assertThrows( BlankArgumentException.class, () -> new UnsupportedEnumError( Direction.class, " " ) );

        assertThrows( NullArgumentException.class, () -> toOpposite( null ) );
        assertEquals( Direction.NORTH, toOpposite( Direction.SOUTH ) );
        assertThrows( UnsupportedEnumError.class, () -> toOppositeIncomplete( Direction.EAST ) );
    }   //  testUnsupportedEnumError()
}
//  class testUnsupportedEnumError

/*
 *  End of File
 */